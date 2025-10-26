package com.healthtwin.controllers;

import com.healthtwin.models.BlockchainRecord;
import com.healthtwin.services.BlockchainService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/blockchain")
@CrossOrigin(origins = "*")
public class BlockchainController {
    
    @Autowired
    private BlockchainService blockchainService;
    
    @PostMapping("/store")
    public ResponseEntity<?> storeRecord(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Long fileId = Long.valueOf(request.get("fileId").toString());
            Long predictionId = Long.valueOf(request.get("predictionId").toString());
            String fileHash = request.get("fileHash").toString();
            String aiResult = request.get("aiResult").toString();
            
            BlockchainRecord record = blockchainService.storeRecord(userId, fileId, predictionId, fileHash, aiResult);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Record stored on blockchain successfully");
            response.put("record", Map.of(
                "id", record.getId(),
                "txHash", record.getTxHash(),
                "blockNumber", record.getBlockNumber(),
                "gasUsed", record.getGasUsed(),
                "timestamp", record.getTimestamp(),
                "status", record.getStatus()
            ));
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserRecords(@PathVariable Long userId) {
        try {
            List<BlockchainRecord> records = blockchainService.getUserRecords(userId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("records", records.stream().map(record -> Map.of(
                "id", record.getId(),
                "txHash", record.getTxHash(),
                "blockNumber", record.getBlockNumber(),
                "gasUsed", record.getGasUsed(),
                "timestamp", record.getTimestamp(),
                "status", record.getStatus(),
                "fileId", record.getFileId(),
                "predictionId", record.getPredictionId()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/file/{fileId}")
    public ResponseEntity<?> getFileRecords(@PathVariable Long fileId) {
        try {
            List<BlockchainRecord> records = blockchainService.getFileRecords(fileId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("records", records.stream().map(record -> Map.of(
                "id", record.getId(),
                "txHash", record.getTxHash(),
                "blockNumber", record.getBlockNumber(),
                "gasUsed", record.getGasUsed(),
                "timestamp", record.getTimestamp(),
                "status", record.getStatus()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/verify/{txHash}")
    public ResponseEntity<?> verifyTransaction(@PathVariable String txHash) {
        try {
            return blockchainService.findByTxHash(txHash)
                    .map(record -> ResponseEntity.ok(Map.of(
                        "verified", true,
                        "record", Map.of(
                            "id", record.getId(),
                            "txHash", record.getTxHash(),
                            "blockNumber", record.getBlockNumber(),
                            "timestamp", record.getTimestamp(),
                            "status", record.getStatus()
                        )
                    )))
                    .orElse(ResponseEntity.ok(Map.of("verified", false)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/pending")
    public ResponseEntity<?> getPendingRecords() {
        try {
            List<BlockchainRecord> records = blockchainService.getPendingRecords();
            
            Map<String, Object> response = new HashMap<>();
            response.put("records", records.stream().map(record -> Map.of(
                "id", record.getId(),
                "txHash", record.getTxHash(),
                "timestamp", record.getTimestamp(),
                "status", record.getStatus()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
