# PowerShell-compatible startup script
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "AI + Blockchain Genetic Health Twin" -ForegroundColor Green
Write-Host "PowerShell Startup Script" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
try {
    $javaVersion = java -version 2>&1
    Write-Host "[OK] Java is installed" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Java is not installed!" -ForegroundColor Red
    Write-Host "Please install Java 17+ from: https://adoptium.net/" -ForegroundColor Yellow
    Write-Host "Or run: winget install EclipseAdoptium.Temurin.17.JDK" -ForegroundColor Yellow
    Read-Host "Press Enter to continue"
    exit 1
}

# Check if Python is installed
try {
    $pythonVersion = python --version 2>&1
    Write-Host "[OK] Python is installed" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Python is not installed!" -ForegroundColor Red
    Write-Host "Please install Python 3.8+ from: https://www.python.org/downloads/" -ForegroundColor Yellow
    Write-Host "Or run: winget install Python.Python.3.11" -ForegroundColor Yellow
    Read-Host "Press Enter to continue"
    exit 1
}

# Check if Maven is installed
try {
    $mavenVersion = mvn --version 2>&1
    Write-Host "[OK] Maven is installed" -ForegroundColor Green
} catch {
    Write-Host "[ERROR] Maven is not installed!" -ForegroundColor Red
    Write-Host "Please install Maven from: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    Write-Host "Or run: winget install Apache.Maven" -ForegroundColor Yellow
    Read-Host "Press Enter to continue"
    exit 1
}

Write-Host ""
Write-Host "All prerequisites are installed!" -ForegroundColor Green
Write-Host "Starting the application..." -ForegroundColor Cyan
Write-Host ""

# Start Backend
Write-Host "[1/3] Starting Spring Boot Backend..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PWD\backend'; mvn spring-boot:run"

# Wait for backend to start
Start-Sleep -Seconds 10

# Start AI API
Write-Host "[2/3] Starting Flask AI API..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PWD\ai_model'; python app.py"

# Wait for AI API to start
Start-Sleep -Seconds 5

# Start Frontend
Write-Host "[3/3] Starting Frontend..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PWD\frontend'; python -m http.server 8000"

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Application Started Successfully!" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Frontend: http://localhost:8000" -ForegroundColor White
Write-Host "Backend API: http://localhost:8080/api" -ForegroundColor White
Write-Host "AI API: http://localhost:5000" -ForegroundColor White
Write-Host "H2 Database Console: http://localhost:8080/api/h2-console" -ForegroundColor White
Write-Host ""
Read-Host "Press Enter to exit"
