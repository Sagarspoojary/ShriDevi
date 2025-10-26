# PowerShell-compatible run script
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "AI + Blockchain Genetic Health Twin" -ForegroundColor Green
Write-Host "Quick Start Options" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""
Write-Host "Choose an option:" -ForegroundColor White
Write-Host ""
Write-Host "1. Run Demo Version (Browser Only - No Setup Required)" -ForegroundColor Green
Write-Host "2. Run Full Application (Requires Java, Python, Maven)" -ForegroundColor Yellow
Write-Host "3. Install Prerequisites" -ForegroundColor Blue
Write-Host "4. Exit" -ForegroundColor Red
Write-Host ""

$choice = Read-Host "Enter your choice (1-4)"

switch ($choice) {
    "1" {
        Write-Host ""
        Write-Host "Starting Demo Version..." -ForegroundColor Green
        Write-Host "Opening demo.html in your default browser..." -ForegroundColor Cyan
        Start-Process "demo.html"
        Write-Host ""
        Write-Host "Demo is now running! You can interact with all features." -ForegroundColor Green
        Write-Host "No backend setup required - everything runs in your browser." -ForegroundColor Cyan
        Write-Host ""
        Read-Host "Press Enter to continue"
    }
    "2" {
        Write-Host ""
        Write-Host "Starting Full Application..." -ForegroundColor Yellow
        Write-Host "This requires Java, Python, and Maven to be installed." -ForegroundColor Cyan
        Write-Host ""
        & ".\start_application.ps1"
    }
    "3" {
        Write-Host ""
        Write-Host "Installing Prerequisites..." -ForegroundColor Blue
        Write-Host ""
        Write-Host "Installing Java 17..." -ForegroundColor Yellow
        winget install EclipseAdoptium.Temurin.17.JDK
        Write-Host ""
        Write-Host "Installing Python 3.11..." -ForegroundColor Yellow
        winget install Python.Python.3.11
        Write-Host ""
        Write-Host "Installing Maven..." -ForegroundColor Yellow
        winget install Apache.Maven
        Write-Host ""
        Write-Host "Prerequisites installation completed!" -ForegroundColor Green
        Write-Host "Please restart your PowerShell and run this script again." -ForegroundColor Cyan
        Read-Host "Press Enter to continue"
    }
    "4" {
        Write-Host ""
        Write-Host "Goodbye!" -ForegroundColor Red
    }
    default {
        Write-Host ""
        Write-Host "Invalid choice! Please enter 1, 2, 3, or 4." -ForegroundColor Red
        Read-Host "Press Enter to continue"
    }
}
