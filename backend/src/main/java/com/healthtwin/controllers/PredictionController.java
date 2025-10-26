package com.healthtwin.controllers;

import com.healthtwin.models.Prediction;
import com.healthtwin.services.PredictionService;
import com.healthtwin.services.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/predictions")
@CrossOrigin(origins = "*")
public class PredictionController {
    
    @Autowired
    private PredictionService predictionService;
    
    @Autowired
    private UploadService uploadService;
    
    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeFile(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Long fileId = Long.valueOf(request.get("fileId").toString());
            
            // Get file path from upload
            String filePath = uploadService.findById(fileId)
                    .map(upload -> upload.getFilePath())
                    .orElseThrow(() -> new RuntimeException("File not found"));
            
            // Create prediction
            Prediction prediction = predictionService.createPrediction(userId, fileId, filePath);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Analysis completed successfully");
            response.put("prediction", Map.of(
                "id", prediction.getId(),
                "prediction", prediction.getPrediction(),
                "confidence", prediction.getConfidence(),
                "modelVersion", prediction.getModelVersion(),
                "predictionDate", prediction.getPredictionDate(),
                "rawResult", prediction.getRawResult()
            ));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserPredictions(@PathVariable Long userId) {
        try {
            List<Prediction> predictions = predictionService.getUserPredictions(userId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("predictions", predictions.stream().map(prediction -> Map.of(
                "id", prediction.getId(),
                "prediction", prediction.getPrediction(),
                "confidence", prediction.getConfidence(),
                "modelVersion", prediction.getModelVersion(),
                "predictionDate", prediction.getPredictionDate(),
                "fileId", prediction.getFileId()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/file/{fileId}")
    public ResponseEntity<?> getFilePredictions(@PathVariable Long fileId) {
        try {
            List<Prediction> predictions = predictionService.getFilePredictions(fileId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("predictions", predictions.stream().map(prediction -> Map.of(
                "id", prediction.getId(),
                "prediction", prediction.getPrediction(),
                "confidence", prediction.getConfidence(),
                "modelVersion", prediction.getModelVersion(),
                "predictionDate", prediction.getPredictionDate()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getPrediction(@PathVariable Long id) {
        try {
            return predictionService.findById(id)
                    .map(prediction -> ResponseEntity.ok(Map.of(
                        "id", prediction.getId(),
                        "prediction", prediction.getPrediction(),
                        "confidence", prediction.getConfidence(),
                        "modelVersion", prediction.getModelVersion(),
                        "predictionDate", prediction.getPredictionDate(),
                        "rawResult", prediction.getRawResult()
                    )))
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
