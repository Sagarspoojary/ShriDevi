@echo off
echo ========================================
echo AI + Blockchain Genetic Health Twin
echo Setup Script
echo ========================================

echo.
echo Checking prerequisites...

:: Check Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Java is not installed!
    echo Please install Java 17+ from: https://adoptium.net/
    echo Or run: winget install EclipseAdoptium.Temurin.17.JDK
    pause
    exit /b 1
) else (
    echo [OK] Java is installed
)

:: Check Python
python --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Python is not installed!
    echo Please install Python 3.8+ from: https://www.python.org/downloads/
    echo Or run: winget install Python.Python.3.11
    pause
    exit /b 1
) else (
    echo [OK] Python is installed
)

:: Check Maven
mvn --version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERROR] Maven is not installed!
    echo Please install Maven from: https://maven.apache.org/download.cgi
    echo Or run: winget install Apache.Maven
    pause
    exit /b 1
) else (
    echo [OK] Maven is installed
)

echo.
echo All prerequisites are installed!
echo.
echo Starting the application...
echo.

:: Start Backend
echo [1/3] Starting Spring Boot Backend...
start "Backend" cmd /k "cd backend && mvn spring-boot:run"

:: Wait a bit for backend to start
timeout /t 10 /nobreak >nul

:: Start AI API
echo [2/3] Starting Flask AI API...
start "AI API" cmd /k "cd ai_model && python app.py"

:: Wait a bit for AI API to start
timeout /t 5 /nobreak >nul

:: Start Frontend
echo [3/3] Starting Frontend...
start "Frontend" cmd /k "cd frontend && python -m http.server 8000"

echo.
echo ========================================
echo Application Started Successfully!
echo ========================================
echo.
echo Frontend: http://localhost:8000
echo Backend API: http://localhost:8080/api
echo AI API: http://localhost:5000
echo H2 Database Console: http://localhost:8080/api/h2-console
echo.
echo Press any key to exit...
pause >nul
