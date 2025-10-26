package com.healthtwin.services;

import com.healthtwin.database.UploadRepository;
import com.healthtwin.models.Upload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UploadService {
    
    @Autowired
    private UploadRepository uploadRepository;
    
    private static final String UPLOAD_DIR = "uploads/";
    
    public Upload saveUpload(Long userId, MultipartFile file) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
        
        // Save file to disk
        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.copy(file.getInputStream(), filePath);
        
        // Create upload record
        Upload upload = new Upload(
            userId,
            originalFilename,
            filePath.toString(),
            file.getContentType(),
            file.getSize()
        );
        
        return uploadRepository.save(upload);
    }
    
    public List<Upload> getUserUploads(Long userId) {
        return uploadRepository.findByUserId(userId);
    }
    
    public Optional<Upload> findById(Long id) {
        return uploadRepository.findById(id);
    }
    
    public Upload updateStatus(Long uploadId, Upload.UploadStatus status) {
        Upload upload = uploadRepository.findById(uploadId)
                .orElseThrow(() -> new RuntimeException("Upload not found"));
        upload.setStatus(status);
        return uploadRepository.save(upload);
    }
    
    public void deleteUpload(Long uploadId) {
        uploadRepository.deleteById(uploadId);
    }
}
