// SPDX-License-Identifier: MIT
pragma solidity ^0.8.19;

contract HealthTwin {
    struct HealthRecord {
        uint256 id;
        string userId;
        string fileHash;
        string aiResult;
        uint256 timestamp;
        address owner;
        bool verified;
    }
    
    mapping(uint256 => HealthRecord) public records;
    mapping(string => uint256[]) public userRecords;
    mapping(string => bool) public fileHashes;
    
    uint256 public recordCount;
    address public owner;
    
    event RecordStored(
        uint256 indexed id,
        string indexed userId,
        string fileHash,
        string aiResult,
        uint256 timestamp
    );
    
    event RecordVerified(uint256 indexed id, bool verified);
    
    modifier onlyOwner() {
        require(msg.sender == owner, "Only owner can call this function");
        _;
    }
    
    constructor() {
        owner = msg.sender;
    }
    
    function storeRecord(
        string memory _userId,
        string memory _fileHash,
        string memory _aiResult
    ) public returns (uint256) {
        require(bytes(_userId).length > 0, "User ID cannot be empty");
        require(bytes(_fileHash).length > 0, "File hash cannot be empty");
        require(bytes(_aiResult).length > 0, "AI result cannot be empty");
        require(!fileHashes[_fileHash], "File hash already exists");
        
        recordCount++;
        
        HealthRecord memory newRecord = HealthRecord({
            id: recordCount,
            userId: _userId,
            fileHash: _fileHash,
            aiResult: _aiResult,
            timestamp: block.timestamp,
            owner: msg.sender,
            verified: false
        });
        
        records[recordCount] = newRecord;
        userRecords[_userId].push(recordCount);
        fileHashes[_fileHash] = true;
        
        emit RecordStored(
            recordCount,
            _userId,
            _fileHash,
            _aiResult,
            block.timestamp
        );
        
        return recordCount;
    }
    
    function getRecord(uint256 _id) public view returns (
        uint256 id,
        string memory userId,
        string memory fileHash,
        string memory aiResult,
        uint256 timestamp,
        address owner,
        bool verified
    ) {
        require(_id > 0 && _id <= recordCount, "Record does not exist");
        
        HealthRecord memory record = records[_id];
        return (
            record.id,
            record.userId,
            record.fileHash,
            record.aiResult,
            record.timestamp,
            record.owner,
            record.verified
        );
    }
    
    function getUserRecords(string memory _userId) public view returns (uint256[] memory) {
        return userRecords[_userId];
    }
    
    function verifyRecord(uint256 _id) public onlyOwner {
        require(_id > 0 && _id <= recordCount, "Record does not exist");
        
        records[_id].verified = true;
        
        emit RecordVerified(_id, true);
    }
    
    function getRecordCount() public view returns (uint256) {
        return recordCount;
    }
    
    function isFileHashExists(string memory _fileHash) public view returns (bool) {
        return fileHashes[_fileHash];
    }
    
    function getRecordByFileHash(string memory _fileHash) public view returns (
        uint256 id,
        string memory userId,
        string memory aiResult,
        uint256 timestamp,
        bool verified
    ) {
        for (uint256 i = 1; i <= recordCount; i++) {
            if (keccak256(bytes(records[i].fileHash)) == keccak256(bytes(_fileHash))) {
                HealthRecord memory record = records[i];
                return (
                    record.id,
                    record.userId,
                    record.aiResult,
                    record.timestamp,
                    record.verified
                );
            }
        }
        revert("Record not found");
    }
}
