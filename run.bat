@echo off
echo ========================================
echo AI + Blockchain Genetic Health Twin
echo Quick Start Options
echo ========================================
echo.
echo Choose an option:
echo.
echo 1. Run Demo Version (Browser Only - No Setup Required)
echo 2. Run Full Application (Requires Java, Python, Maven)
echo 3. Install Prerequisites
echo 4. Exit
echo.
set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" goto demo
if "%choice%"=="2" goto full
if "%choice%"=="3" goto install
if "%choice%"=="4" goto exit
goto invalid

:demo
echo.
echo Starting Demo Version...
echo Opening demo.html in your default browser...
start demo.html
echo.
echo Demo is now running! You can interact with all features.
echo No backend setup required - everything runs in your browser.
echo.
pause
goto end

:full
echo.
echo Starting Full Application...
echo This requires Java, Python, and Maven to be installed.
echo.
call start_application.bat
goto end

:install
echo.
echo Installing Prerequisites...
echo.
echo Installing Java 17...
winget install EclipseAdoptium.Temurin.17.JDK
echo.
echo Installing Python 3.11...
winget install Python.Python.3.11
echo.
echo Installing Maven...
winget install Apache.Maven
echo.
echo Prerequisites installation completed!
echo Please restart your command prompt and run this script again.
pause
goto end

:invalid
echo.
echo Invalid choice! Please enter 1, 2, 3, or 4.
pause
goto end

:exit
echo.
echo Goodbye!
goto end

:end
