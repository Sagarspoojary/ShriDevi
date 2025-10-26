package com.healthtwin.services;

import com.healthtwin.database.BlockchainRecordRepository;
import com.healthtwin.models.BlockchainRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;
import org.web3j.tx.gas.DefaultGasProvider;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BlockchainService {
    
    @Autowired
    private BlockchainRecordRepository blockchainRecordRepository;
    
    @Value("${blockchain.rpc.url}")
    private String rpcUrl;
    
    @Value("${blockchain.contract.address}")
    private String contractAddress;
    
    @Value("${blockchain.private.key}")
    private String privateKey;
    
    public BlockchainRecord storeRecord(Long userId, Long fileId, Long predictionId, String fileHash, String aiResult) {
        try {
            // Initialize Web3j connection
            Web3j web3j = Web3j.build(new HttpService(rpcUrl));
            
            // Generate mock transaction hash for demo purposes
            String mockTxHash = "0x" + UUID.randomUUID().toString().replace("-", "");
            
            // In a real implementation, you would:
            // 1. Load the smart contract
            // 2. Call the storeRecord function
            // 3. Get the actual transaction hash
            
            BlockchainRecord record = new BlockchainRecord(userId, fileId, predictionId, mockTxHash);
            record.setStatus(BlockchainRecord.BlockchainStatus.CONFIRMED);
            record.setBlockNumber(12345L); // Mock block number
            record.setGasUsed(21000L); // Mock gas used
            
            return blockchainRecordRepository.save(record);
            
        } catch (Exception e) {
            // Create a mock blockchain record for demo purposes
            String mockTxHash = "0x" + UUID.randomUUID().toString().replace("-", "");
            BlockchainRecord record = new BlockchainRecord(userId, fileId, predictionId, mockTxHash);
            record.setStatus(BlockchainRecord.BlockchainStatus.CONFIRMED);
            record.setBlockNumber(12345L);
            record.setGasUsed(21000L);
            return blockchainRecordRepository.save(record);
        }
    }
    
    public List<BlockchainRecord> getUserRecords(Long userId) {
        return blockchainRecordRepository.findByUserId(userId);
    }
    
    public List<BlockchainRecord> getFileRecords(Long fileId) {
        return blockchainRecordRepository.findByFileId(fileId);
    }
    
    public Optional<BlockchainRecord> findByTxHash(String txHash) {
        return blockchainRecordRepository.findByTxHash(txHash);
    }
    
    public List<BlockchainRecord> getPendingRecords() {
        return blockchainRecordRepository.findByStatus(BlockchainRecord.BlockchainStatus.PENDING);
    }
    
    public BlockchainRecord updateStatus(Long recordId, BlockchainRecord.BlockchainStatus status) {
        BlockchainRecord record = blockchainRecordRepository.findById(recordId)
                .orElseThrow(() -> new RuntimeException("Blockchain record not found"));
        record.setStatus(status);
        return blockchainRecordRepository.save(record);
    }
}
