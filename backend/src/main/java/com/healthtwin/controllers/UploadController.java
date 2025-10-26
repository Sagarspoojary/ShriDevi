package com.healthtwin.controllers;

import com.healthtwin.models.Upload;
import com.healthtwin.services.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/uploads")
@CrossOrigin(origins = "*")
public class UploadController {
    
    @Autowired
    private UploadService uploadService;
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file,
                                      @RequestParam("userId") Long userId) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "File is empty"));
            }
            
            Upload upload = uploadService.saveUpload(userId, file);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "File uploaded successfully");
            response.put("upload", Map.of(
                "id", upload.getId(),
                "fileName", upload.getFileName(),
                "fileType", upload.getFileType(),
                "fileSize", upload.getFileSize(),
                "uploadDate", upload.getUploadDate(),
                "status", upload.getStatus()
            ));
            
            return ResponseEntity.ok(response);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to upload file: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserUploads(@PathVariable Long userId) {
        try {
            List<Upload> uploads = uploadService.getUserUploads(userId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("uploads", uploads.stream().map(upload -> Map.of(
                "id", upload.getId(),
                "fileName", upload.getFileName(),
                "fileType", upload.getFileType(),
                "fileSize", upload.getFileSize(),
                "uploadDate", upload.getUploadDate(),
                "status", upload.getStatus()
            )).toList());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getUpload(@PathVariable Long id) {
        try {
            return uploadService.findById(id)
                    .map(upload -> ResponseEntity.ok(Map.of(
                        "id", upload.getId(),
                        "fileName", upload.getFileName(),
                        "fileType", upload.getFileType(),
                        "fileSize", upload.getFileSize(),
                        "uploadDate", upload.getUploadDate(),
                        "status", upload.getStatus()
                    )))
                    .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUpload(@PathVariable Long id) {
        try {
            uploadService.deleteUpload(id);
            return ResponseEntity.ok(Map.of("message", "Upload deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
