package com.healthtwin.database;

import com.healthtwin.models.BlockchainRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BlockchainRecordRepository extends JpaRepository<BlockchainRecord, Long> {
    List<BlockchainRecord> findByUserId(Long userId);
    List<BlockchainRecord> findByFileId(Long fileId);
    Optional<BlockchainRecord> findByTxHash(String txHash);
    List<BlockchainRecord> findByStatus(BlockchainRecord.BlockchainStatus status);
}
