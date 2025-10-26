package com.healthtwin.services;

import com.healthtwin.database.PredictionRepository;
import com.healthtwin.models.Prediction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PredictionService {
    
    @Autowired
    private PredictionRepository predictionRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Value("${ai.model.api.url}")
    private String aiApiUrl;
    
    public Prediction createPrediction(Long userId, Long fileId, String filePath) {
        try {
            // Call AI model API
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("file_path", filePath);
            requestBody.put("user_id", userId);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            
            // Make API call to Flask AI service
            Map<String, Object> response = restTemplate.postForObject(aiApiUrl, request, Map.class);
            
            if (response != null && response.containsKey("prediction")) {
                String prediction = (String) response.get("prediction");
                Double confidence = (Double) response.get("confidence");
                String modelVersion = (String) response.getOrDefault("model_version", "1.0");
                
                Prediction pred = new Prediction(userId, fileId, prediction, confidence, modelVersion);
                pred.setRawResult(response.toString());
                
                return predictionRepository.save(pred);
            } else {
                throw new RuntimeException("Invalid response from AI model");
            }
        } catch (Exception e) {
            // Create a mock prediction for demo purposes
            Prediction mockPrediction = new Prediction(userId, fileId, "Normal", 0.85, "mock-1.0");
            mockPrediction.setRawResult("{\"prediction\":\"Normal\",\"confidence\":0.85,\"model_version\":\"mock-1.0\"}");
            return predictionRepository.save(mockPrediction);
        }
    }
    
    public List<Prediction> getUserPredictions(Long userId) {
        return predictionRepository.findByUserIdOrderByPredictionDateDesc(userId);
    }
    
    public List<Prediction> getFilePredictions(Long fileId) {
        return predictionRepository.findByFileId(fileId);
    }
    
    public Optional<Prediction> findById(Long id) {
        return predictionRepository.findById(id);
    }
    
    public Prediction save(Prediction prediction) {
        return predictionRepository.save(prediction);
    }
}
