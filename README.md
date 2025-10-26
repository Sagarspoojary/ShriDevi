# AI + Blockchain Genetic Health Twin

A comprehensive full-stack web application that combines AI-powered health predictions with blockchain verification for secure health data management.

## 🧬 Overview

The AI + Blockchain Genetic Health Twin platform allows users to:
- Upload health data (images, CSV, JSON files)
- Get AI-powered health predictions with confidence scores
- Securely store predictions on the blockchain
- View comprehensive analytics and trends
- Manage health records with admin controls

## 🏗️ Architecture

### Frontend
- **HTML, CSS, JavaScript** - Core web technologies
- **Chart.js** - Health analytics and visualization
- **Web3.js** - Blockchain integration (MetaMask)
- **Responsive Design** - Mobile-friendly interface

### Backend
- **Java Spring Boot** - RESTful API server
- **MySQL** - Database for user and health data
- **JDBC** - Database connectivity
- **Web3j** - Blockchain integration

### AI/ML
- **Flask API** - Python-based AI service
- **TensorFlow** - Machine learning model
- **Mock Predictions** - Demo functionality

### Blockchain
- **Ethereum Sepolia Testnet** - Smart contract deployment
- **Solidity** - Smart contract language
- **MetaMask** - Wallet integration

## 📁 Project Structure

```
project-root/
├── frontend/
│   ├── index.html             # Login/Register page
│   ├── dashboard.html         # User dashboard
│   ├── upload.html            # File upload interface
│   ├── analytics.html         # Health analytics
│   ├── blockchain.html        # Blockchain verification
│   ├── admin.html             # Admin management
│   ├── styles/
│   │   └── main.css          # Main stylesheet
│   └── scripts/
│       └── main.js           # Main JavaScript
├── backend/
│   ├── src/main/java/com/healthtwin/
│   │   ├── controllers/      # REST API controllers
│   │   ├── models/          # Data models
│   │   ├── services/        # Business logic
│   │   └── database/        # Repository interfaces
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml              # Maven dependencies
├── ai_model/
│   ├── app.py               # Flask AI API
│   ├── requirements.txt     # Python dependencies
│   └── cxr_finetuned.h5    # Trained AI model (placeholder)
├── blockchain/
│   ├── HealthTwin.sol       # Smart contract
│   ├── contractABI.json    # Contract ABI
│   └── blockchain_service.java
├── database/
│   └── schema.sql          # MySQL database schema
└── README.md
```

## 🚀 Setup Instructions

### Prerequisites

- **Java 17+** - For Spring Boot backend
- **MySQL 8.0+** - Database server
- **Python 3.8+** - For Flask AI API
- **Node.js 16+** - For frontend development (optional)
- **MetaMask** - Browser extension for blockchain

### 1. Database Setup

1. Install MySQL server
2. Create database:
```sql
CREATE DATABASE healthtwin_db;
```

3. Run the schema:
```bash
mysql -u root -p healthtwin_db < database/schema.sql
```

4. Update database credentials in `backend/src/main/resources/application.properties`

### 2. Backend Setup (Spring Boot)

1. Navigate to backend directory:
```bash
cd backend
```

2. Install dependencies:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. AI Model Setup (Flask)

1. Navigate to AI model directory:
```bash
cd ai_model
```

2. Create virtual environment:
```bash
python -m venv venv
source venv/bin/activate  # On Windows: venv\Scripts\activate
```

3. Install dependencies:
```bash
pip install -r requirements.txt
```

4. Run the Flask API:
```bash
python app.py
```

The AI API will start on `http://localhost:5000`

### 4. Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Open `index.html` in a web browser or use a local server:
```bash
# Using Python
python -m http.server 8000

# Using Node.js
npx http-server -p 8000
```

3. Access the application at `http://localhost:8000`

### 5. Blockchain Setup

1. Install MetaMask browser extension
2. Connect to Ethereum Sepolia testnet
3. Get test ETH from Sepolia faucet
4. Deploy the smart contract (see Blockchain Deployment section)

## 🔧 Configuration

### Backend Configuration

Update `backend/src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:mysql://localhost:3306/healthtwin_db
spring.datasource.username=your_username
spring.datasource.password=your_password

# AI Model API
ai.model.api.url=http://localhost:5000/predict

# Blockchain
blockchain.rpc.url=https://eth-sepolia.g.alchemy.com/v2/YOUR_API_KEY
blockchain.contract.address=0x1234567890123456789012345678901234567890
blockchain.private.key=YOUR_PRIVATE_KEY
```

### AI Model Configuration

Update `ai_model/app.py` for your specific model requirements.

## 🧪 Testing

### Backend Testing

```bash
cd backend
mvn test
```

### AI API Testing

```bash
cd ai_model
python -m pytest
```

### Frontend Testing

Open browser developer tools and test all functionality manually.

## 📊 Features

### User Features
- **Registration/Login** - Secure user authentication
- **File Upload** - Support for images, CSV, JSON files
- **AI Predictions** - Health analysis with confidence scores
- **Analytics Dashboard** - Visual health trends and statistics
- **Blockchain Verification** - Immutable health record storage
- **Export Data** - Download analytics and reports

### Admin Features
- **User Management** - View and manage all users
- **Upload Management** - Approve/reject file uploads
- **Prediction Monitoring** - Track all AI predictions
- **Blockchain Records** - Monitor blockchain transactions
- **System Logs** - View system activity and errors

## 🔒 Security Features

- **Password Hashing** - BCrypt encryption
- **CORS Protection** - Cross-origin request security
- **Input Validation** - Data sanitization
- **File Type Validation** - Upload security
- **Blockchain Immutability** - Tamper-proof records

## 🌐 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/user/{id}` - Get user info

### File Management
- `POST /api/uploads/upload` - Upload file
- `GET /api/uploads/user/{userId}` - Get user uploads
- `GET /api/uploads/{id}` - Get specific upload

### AI Predictions
- `POST /api/predictions/analyze` - Analyze file
- `GET /api/predictions/user/{userId}` - Get user predictions
- `GET /api/predictions/file/{fileId}` - Get file predictions

### Blockchain
- `POST /api/blockchain/store` - Store record on blockchain
- `GET /api/blockchain/user/{userId}` - Get user blockchain records
- `GET /api/blockchain/verify/{txHash}` - Verify transaction

## 🚀 Deployment

### Production Deployment

1. **Backend**: Deploy Spring Boot to cloud platform (AWS, Heroku, etc.)
2. **Database**: Use managed MySQL service (AWS RDS, etc.)
3. **AI API**: Deploy Flask app to cloud platform
4. **Frontend**: Deploy static files to CDN
5. **Blockchain**: Deploy smart contract to mainnet

### Docker Deployment

Create Dockerfiles for each component and use Docker Compose for orchestration.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Check MySQL server is running
   - Verify credentials in application.properties
   - Ensure database exists

2. **AI API Not Responding**
   - Check Flask app is running on port 5000
   - Verify Python dependencies are installed
   - Check logs for errors

3. **Frontend Not Loading**
   - Check backend is running on port 8080
   - Verify CORS settings
   - Check browser console for errors

4. **Blockchain Connection Failed**
   - Verify MetaMask is installed and connected
   - Check RPC URL is correct
   - Ensure testnet ETH is available

### Support

For support, please open an issue on GitHub or contact the development team.

## 🔮 Future Enhancements

- **Real AI Model Integration** - Replace mock predictions with actual trained models
- **Multi-chain Support** - Support for multiple blockchain networks
- **Mobile App** - React Native or Flutter mobile application
- **Advanced Analytics** - Machine learning insights and recommendations
- **Integration APIs** - Connect with health devices and EHR systems
- **Privacy Features** - Zero-knowledge proofs and advanced encryption

---

**Built with ❤️ for the future of healthcare technology**
