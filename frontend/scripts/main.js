// AI + Blockchain Genetic Health Twin - Main JavaScript

// Global variables
let currentUser = null;
const API_BASE_URL = 'http://localhost:8080/api';

// Utility functions
function showAlert(message, type = 'info') {
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type}`;
    alertDiv.textContent = message;
    
    const container = document.querySelector('.container');
    container.insertBefore(alertDiv, container.firstChild);
    
    setTimeout(() => {
        alertDiv.remove();
    }, 5000);
}

function showLoading(element) {
    element.innerHTML = '<span class="loading"></span> Loading...';
    element.disabled = true;
}

function hideLoading(element, originalText) {
    element.innerHTML = originalText;
    element.disabled = false;
}

// API functions
async function apiCall(endpoint, options = {}) {
    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, {
            headers: {
                'Content-Type': 'application/json',
                ...options.headers
            },
            ...options
        });
        
        const data = await response.json();
        
        if (!response.ok) {
            throw new Error(data.error || 'API request failed');
        }
        
        return data;
    } catch (error) {
        console.error('API Error:', error);
        showAlert(error.message, 'error');
        throw error;
    }
}

// Authentication functions
async function register(name, email, password) {
    try {
        const response = await apiCall('/auth/register', {
            method: 'POST',
            body: JSON.stringify({ name, email, password })
        });
        
        showAlert('Registration successful! Please login.', 'success');
        return response;
    } catch (error) {
        throw error;
    }
}

async function login(email, password) {
    try {
        const response = await apiCall('/auth/login', {
            method: 'POST',
            body: JSON.stringify({ email, password })
        });
        
        currentUser = response.user;
        localStorage.setItem('currentUser', JSON.stringify(currentUser));
        showAlert('Login successful!', 'success');
        return response;
    } catch (error) {
        throw error;
    }
}

function logout() {
    currentUser = null;
    localStorage.removeItem('currentUser');
    window.location.href = 'index.html';
}

// File upload functions
async function uploadFile(file, userId) {
    try {
        const formData = new FormData();
        formData.append('file', file);
        formData.append('userId', userId);
        
        const response = await fetch(`${API_BASE_URL}/uploads/upload`, {
            method: 'POST',
            body: formData
        });
        
        const data = await response.json();
        
        if (!response.ok) {
            throw new Error(data.error || 'Upload failed');
        }
        
        return data;
    } catch (error) {
        console.error('Upload Error:', error);
        showAlert(error.message, 'error');
        throw error;
    }
}

// Prediction functions
async function analyzeFile(userId, fileId) {
    try {
        const response = await apiCall('/predictions/analyze', {
            method: 'POST',
            body: JSON.stringify({ userId, fileId })
        });
        
        return response;
    } catch (error) {
        throw error;
    }
}

async function getUserPredictions(userId) {
    try {
        const response = await apiCall(`/predictions/user/${userId}`);
        return response.predictions;
    } catch (error) {
        throw error;
    }
}

// Blockchain functions
async function storeOnBlockchain(userId, fileId, predictionId, fileHash, aiResult) {
    try {
        const response = await apiCall('/blockchain/store', {
            method: 'POST',
            body: JSON.stringify({
                userId,
                fileId,
                predictionId,
                fileHash,
                aiResult
            })
        });
        
        return response;
    } catch (error) {
        throw error;
    }
}

async function getUserBlockchainRecords(userId) {
    try {
        const response = await apiCall(`/blockchain/user/${userId}`);
        return response.records;
    } catch (error) {
        throw error;
    }
}

async function verifyTransaction(txHash) {
    try {
        const response = await apiCall(`/blockchain/verify/${txHash}`);
        return response;
    } catch (error) {
        throw error;
    }
}

// Upload functions
async function getUserUploads(userId) {
    try {
        const response = await apiCall(`/uploads/user/${userId}`);
        return response.uploads;
    } catch (error) {
        throw error;
    }
}

// Chart.js functions
function createHealthChart(predictions) {
    const ctx = document.getElementById('healthChart');
    if (!ctx) return;
    
    const labels = predictions.map(p => new Date(p.predictionDate).toLocaleDateString());
    const data = predictions.map(p => p.confidence * 100);
    
    new Chart(ctx, {
        type: 'line',
        data: {
            labels: labels,
            datasets: [{
                label: 'Prediction Confidence (%)',
                data: data,
                borderColor: '#667eea',
                backgroundColor: 'rgba(102, 126, 234, 0.1)',
                tension: 0.4,
                fill: true
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Health Prediction Trends'
                }
            },
            scales: {
                y: {
                    beginAtZero: true,
                    max: 100
                }
            }
        }
    });
}

function createPredictionDistributionChart(predictions) {
    const ctx = document.getElementById('distributionChart');
    if (!ctx) return;
    
    const predictionCounts = {};
    predictions.forEach(p => {
        predictionCounts[p.prediction] = (predictionCounts[p.prediction] || 0) + 1;
    });
    
    new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: Object.keys(predictionCounts),
            datasets: [{
                data: Object.values(predictionCounts),
                backgroundColor: [
                    '#667eea',
                    '#764ba2',
                    '#f093fb',
                    '#f5576c',
                    '#4facfe'
                ]
            }]
        },
        options: {
            responsive: true,
            plugins: {
                title: {
                    display: true,
                    text: 'Prediction Distribution'
                }
            }
        }
    });
}

// Web3 integration (MetaMask)
async function connectMetaMask() {
    if (typeof window.ethereum !== 'undefined') {
        try {
            const accounts = await window.ethereum.request({ method: 'eth_requestAccounts' });
            return accounts[0];
        } catch (error) {
            console.error('MetaMask connection failed:', error);
            showAlert('MetaMask connection failed', 'error');
            return null;
        }
    } else {
        showAlert('MetaMask is not installed', 'error');
        return null;
    }
}

// File handling
function handleFileUpload(input, callback) {
    const file = input.files[0];
    if (!file) return;
    
    // Validate file type
    const allowedTypes = ['image/jpeg', 'image/png', 'image/jpg', 'text/csv', 'application/json'];
    if (!allowedTypes.includes(file.type)) {
        showAlert('Please upload a valid file (JPEG, PNG, CSV, or JSON)', 'error');
        return;
    }
    
    // Validate file size (10MB limit)
    if (file.size > 10 * 1024 * 1024) {
        showAlert('File size must be less than 10MB', 'error');
        return;
    }
    
    callback(file);
}

// Drag and drop functionality
function setupDragAndDrop(element, callback) {
    element.addEventListener('dragover', (e) => {
        e.preventDefault();
        element.classList.add('dragover');
    });
    
    element.addEventListener('dragleave', () => {
        element.classList.remove('dragover');
    });
    
    element.addEventListener('drop', (e) => {
        e.preventDefault();
        element.classList.remove('dragover');
        
        const files = e.dataTransfer.files;
        if (files.length > 0) {
            callback(files[0]);
        }
    });
}

// Initialize page
function initializePage() {
    // Check if user is logged in
    const savedUser = localStorage.getItem('currentUser');
    if (savedUser) {
        currentUser = JSON.parse(savedUser);
    }
    
    // Update navigation based on login status
    updateNavigation();
    
    // Initialize page-specific functionality
    if (typeof initPage === 'function') {
        initPage();
    }
}

function updateNavigation() {
    const navLinks = document.querySelector('.nav-links');
    if (!navLinks) return;
    
    if (currentUser) {
        navLinks.innerHTML = `
            <li><a href="dashboard.html">Dashboard</a></li>
            <li><a href="upload.html">Upload</a></li>
            <li><a href="analytics.html">Analytics</a></li>
            <li><a href="blockchain.html">Blockchain</a></li>
            <li><a href="#" onclick="logout()">Logout</a></li>
        `;
        
        const userInfo = document.querySelector('.user-info');
        if (userInfo) {
            userInfo.innerHTML = `<span>Welcome, ${currentUser.name}</span>`;
        }
    } else {
        navLinks.innerHTML = `
            <li><a href="index.html">Login</a></li>
        `;
    }
}

// Initialize when DOM is loaded
document.addEventListener('DOMContentLoaded', initializePage);
