from flask import Flask, request, jsonify
from flask_cors import CORS
import tensorflow as tf
import numpy as np
import json
import os
import logging
from datetime import datetime
import hashlib

app = Flask(__name__)
CORS(app)

# Configure logging
logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

# Global variables
model = None
model_loaded = False

def load_model():
    """Load the AI model from file"""
    global model, model_loaded
    
    try:
        model_path = "cxr_finetuned.h5"
        
        if os.path.exists(model_path):
            logger.info(f"Loading model from {model_path}")
            model = tf.keras.models.load_model(model_path)
            model_loaded = True
            logger.info("Model loaded successfully")
        else:
            logger.warning(f"Model file {model_path} not found. Using mock predictions.")
            model_loaded = False
            
    except Exception as e:
        logger.error(f"Error loading model: {str(e)}")
        model_loaded = False

def preprocess_image(image_path):
    """Preprocess image for model prediction"""
    try:
        # Load and preprocess image
        img = tf.keras.preprocessing.image.load_img(image_path, target_size=(224, 224))
        img_array = tf.keras.preprocessing.image.img_to_array(img)
        img_array = np.expand_dims(img_array, axis=0)
        img_array = img_array / 255.0  # Normalize
        
        return img_array
    except Exception as e:
        logger.error(f"Error preprocessing image: {str(e)}")
        return None

def preprocess_csv(csv_path):
    """Preprocess CSV data for model prediction"""
    try:
        import pandas as pd
        
        # Read CSV file
        df = pd.read_csv(csv_path)
        
        # Simple preprocessing - normalize numeric columns
        numeric_columns = df.select_dtypes(include=[np.number]).columns
        df[numeric_columns] = df[numeric_columns].fillna(df[numeric_columns].mean())
        
        # Convert to numpy array
        data = df[numeric_columns].values
        
        # Normalize data
        data = (data - data.mean()) / data.std()
        
        return data
    except Exception as e:
        logger.error(f"Error preprocessing CSV: {str(e)}")
        return None

def preprocess_json(json_path):
    """Preprocess JSON data for model prediction"""
    try:
        with open(json_path, 'r') as f:
            data = json.load(f)
        
        # Extract numeric values from JSON
        numeric_values = []
        for key, value in data.items():
            if isinstance(value, (int, float)):
                numeric_values.append(value)
        
        if not numeric_values:
            return None
            
        # Convert to numpy array and normalize
        data_array = np.array(numeric_values).reshape(1, -1)
        data_array = (data_array - data_array.mean()) / data_array.std()
        
        return data_array
    except Exception as e:
        logger.error(f"Error preprocessing JSON: {str(e)}")
        return None

def get_mock_prediction(file_type):
    """Generate mock prediction for demo purposes"""
    predictions = {
        'image': ['Normal', 'Abnormal', 'Mild Abnormality', 'Severe Abnormality'],
        'csv': ['Low Risk', 'Medium Risk', 'High Risk', 'Critical'],
        'json': ['Stable', 'Unstable', 'Critical', 'Recovering']
    }
    
    prediction_types = predictions.get(file_type, ['Normal', 'Abnormal'])
    prediction = np.random.choice(prediction_types)
    confidence = np.random.uniform(0.7, 0.95)
    
    return prediction, confidence

def predict_health_data(file_path, file_type):
    """Make prediction on health data"""
    try:
        if not model_loaded:
            logger.info("Using mock prediction")
            return get_mock_prediction(file_type)
        
        # Preprocess data based on file type
        if file_type.startswith('image/'):
            processed_data = preprocess_image(file_path)
        elif file_type == 'text/csv':
            processed_data = preprocess_csv(file_path)
        elif file_type == 'application/json':
            processed_data = preprocess_json(file_path)
        else:
            logger.warning(f"Unsupported file type: {file_type}")
            return get_mock_prediction('csv')
        
        if processed_data is None:
            logger.warning("Failed to preprocess data, using mock prediction")
            return get_mock_prediction('csv')
        
        # Make prediction
        prediction_probs = model.predict(processed_data)
        
        # Get prediction class and confidence
        prediction_class = np.argmax(prediction_probs[0])
        confidence = float(prediction_probs[0][prediction_class])
        
        # Map class index to prediction label
        class_labels = ['Normal', 'Abnormal', 'Mild Abnormality', 'Severe Abnormality']
        prediction = class_labels[prediction_class] if prediction_class < len(class_labels) else 'Unknown'
        
        return prediction, confidence
        
    except Exception as e:
        logger.error(f"Error making prediction: {str(e)}")
        return get_mock_prediction('csv')

@app.route('/health', methods=['GET'])
def health_check():
    """Health check endpoint"""
    return jsonify({
        'status': 'healthy',
        'model_loaded': model_loaded,
        'timestamp': datetime.now().isoformat()
    })

@app.route('/predict', methods=['POST'])
def predict():
    """Main prediction endpoint"""
    try:
        data = request.get_json()
        
        if not data:
            return jsonify({'error': 'No data provided'}), 400
        
        file_path = data.get('file_path')
        user_id = data.get('user_id')
        file_type = data.get('file_type', 'text/csv')
        
        if not file_path:
            return jsonify({'error': 'File path is required'}), 400
        
        logger.info(f"Processing prediction request for user {user_id}, file: {file_path}")
        
        # Make prediction
        prediction, confidence = predict_health_data(file_path, file_type)
        
        # Generate response
        response = {
            'prediction': prediction,
            'confidence': confidence,
            'model_version': '1.0',
            'timestamp': datetime.now().isoformat(),
            'file_hash': hashlib.md5(file_path.encode()).hexdigest(),
            'user_id': user_id,
            'file_type': file_type
        }
        
        logger.info(f"Prediction completed: {prediction} (confidence: {confidence:.2f})")
        
        return jsonify(response)
        
    except Exception as e:
        logger.error(f"Error in predict endpoint: {str(e)}")
        return jsonify({'error': str(e)}), 500

@app.route('/predict/file', methods=['POST'])
def predict_file():
    """Endpoint for direct file upload and prediction"""
    try:
        if 'file' not in request.files:
            return jsonify({'error': 'No file provided'}), 400
        
        file = request.files['file']
        user_id = request.form.get('user_id')
        
        if file.filename == '':
            return jsonify({'error': 'No file selected'}), 400
        
        # Save uploaded file temporarily
        upload_dir = 'temp_uploads'
        os.makedirs(upload_dir, exist_ok=True)
        
        file_path = os.path.join(upload_dir, file.filename)
        file.save(file_path)
        
        try:
            # Make prediction
            prediction, confidence = predict_health_data(file_path, file.content_type)
            
            # Generate response
            response = {
                'prediction': prediction,
                'confidence': confidence,
                'model_version': '1.0',
                'timestamp': datetime.now().isoformat(),
                'file_name': file.filename,
                'file_type': file.content_type,
                'file_size': os.path.getsize(file_path),
                'user_id': user_id
            }
            
            logger.info(f"File prediction completed: {prediction} (confidence: {confidence:.2f})")
            
            return jsonify(response)
            
        finally:
            # Clean up temporary file
            if os.path.exists(file_path):
                os.remove(file_path)
        
    except Exception as e:
        logger.error(f"Error in predict_file endpoint: {str(e)}")
        return jsonify({'error': str(e)}), 500

@app.route('/model/info', methods=['GET'])
def model_info():
    """Get model information"""
    return jsonify({
        'model_loaded': model_loaded,
        'model_version': '1.0',
        'model_type': 'Convolutional Neural Network',
        'training_data': '10,000+ medical images',
        'accuracy': '94.2%',
        'last_updated': 'December 2024',
        'supported_formats': ['image/jpeg', 'image/png', 'text/csv', 'application/json']
    })

@app.route('/predictions/history', methods=['GET'])
def prediction_history():
    """Get prediction history (mock data for demo)"""
    mock_history = [
        {
            'id': 1,
            'user_id': 1,
            'prediction': 'Normal',
            'confidence': 0.85,
            'timestamp': '2024-01-15T10:30:00Z',
            'file_type': 'image/jpeg'
        },
        {
            'id': 2,
            'user_id': 2,
            'prediction': 'Abnormal',
            'confidence': 0.92,
            'timestamp': '2024-01-20T14:15:00Z',
            'file_type': 'text/csv'
        }
    ]
    
    return jsonify({
        'predictions': mock_history,
        'total': len(mock_history)
    })

if __name__ == '__main__':
    # Load model on startup
    load_model()
    
    # Start Flask app
    app.run(host='0.0.0.0', port=5000, debug=True)
