package com.healthtwin.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "predictions")
public class Prediction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @Column(name = "user_id")
    private Long userId;
    
    @NotNull
    @Column(name = "file_id")
    private Long fileId;
    
    @NotBlank
    @Column(name = "prediction")
    private String prediction;
    
    @NotNull
    @Column(name = "confidence")
    private Double confidence;
    
    @Column(name = "model_version")
    private String modelVersion;
    
    @Column(name = "prediction_date")
    private LocalDateTime predictionDate;
    
    @Column(name = "raw_result", columnDefinition = "JSON")
    private String rawResult;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "file_id", insertable = false, updatable = false)
    private Upload upload;
    
    @OneToMany(mappedBy = "prediction", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<BlockchainRecord> blockchainRecords;
    
    // Constructors
    public Prediction() {}
    
    public Prediction(Long userId, Long fileId, String prediction, Double confidence, String modelVersion) {
        this.userId = userId;
        this.fileId = fileId;
        this.prediction = prediction;
        this.confidence = confidence;
        this.modelVersion = modelVersion;
        this.predictionDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public Long getFileId() { return fileId; }
    public void setFileId(Long fileId) { this.fileId = fileId; }
    
    public String getPrediction() { return prediction; }
    public void setPrediction(String prediction) { this.prediction = prediction; }
    
    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
    
    public String getModelVersion() { return modelVersion; }
    public void setModelVersion(String modelVersion) { this.modelVersion = modelVersion; }
    
    public LocalDateTime getPredictionDate() { return predictionDate; }
    public void setPredictionDate(LocalDateTime predictionDate) { this.predictionDate = predictionDate; }
    
    public String getRawResult() { return rawResult; }
    public void setRawResult(String rawResult) { this.rawResult = rawResult; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public Upload getUpload() { return upload; }
    public void setUpload(Upload upload) { this.upload = upload; }
    
    public java.util.List<BlockchainRecord> getBlockchainRecords() { return blockchainRecords; }
    public void setBlockchainRecords(java.util.List<BlockchainRecord> blockchainRecords) { this.blockchainRecords = blockchainRecords; }
}
