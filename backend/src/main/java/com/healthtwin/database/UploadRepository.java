package com.healthtwin.database;

import com.healthtwin.models.Upload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UploadRepository extends JpaRepository<Upload, Long> {
    List<Upload> findByUserId(Long userId);
    List<Upload> findByUserIdAndStatus(Long userId, Upload.UploadStatus status);
}
