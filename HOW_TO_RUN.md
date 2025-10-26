# 🚀 How to Run AI + Blockchain Genetic Health Twin

## Quick Start (Easiest)

**Option 1: Demo Version (No Setup Required)**
1. Double-click `run.bat`
2. Choose option `1` for Demo Version
3. The demo will open in your browser with full functionality

## Full Application Setup

### Prerequisites Installation

**Method 1: Automatic Installation**
1. Double-click `run.bat`
2. Choose option `3` to install prerequisites automatically

**Method 2: Manual Installation**
1. **Java 17+**: Download from [adoptium.net](https://adoptium.net/)
2. **Python 3.8+**: Download from [python.org](https://www.python.org/downloads/)
3. **Maven**: Download from [maven.apache.org](https://maven.apache.org/download.cgi)

### Running the Full Application

**Method 1: Automatic Start**
1. Double-click `start_application.bat`
2. All services will start automatically

**Method 2: Manual Start**
1. **Start Backend** (Terminal 1):
   ```bash
   cd backend
   mvn spring-boot:run
   ```

2. **Start AI API** (Terminal 2):
   ```bash
   cd ai_model
   python app.py
   ```

3. **Start Frontend** (Terminal 3):
   ```bash
   cd frontend
   python -m http.server 8000
   ```

## Access Points

- **Frontend**: http://localhost:8000
- **Backend API**: http://localhost:8080/api
- **AI API**: http://localhost:5000
- **Database Console**: http://localhost:8080/api/h2-console

## Troubleshooting

### Common Issues

1. **"Java not found"**
   - Install Java 17+ from adoptium.net
   - Restart command prompt after installation

2. **"Python not found"**
   - Install Python 3.8+ from python.org
   - Make sure to check "Add to PATH" during installation

3. **"Maven not found"**
   - Install Maven from maven.apache.org
   - Add Maven to your system PATH

4. **Port already in use**
   - Close other applications using ports 8080, 5000, or 8000
   - Or change ports in configuration files

### Getting Help

If you encounter issues:
1. Check that all prerequisites are installed
2. Ensure ports 8080, 5000, and 8000 are available
3. Restart your command prompt after installing prerequisites
4. Run the demo version first to test the frontend

## Features Available

### Demo Version
- ✅ Complete frontend interface
- ✅ File upload simulation
- ✅ AI prediction demo
- ✅ Analytics charts
- ✅ Blockchain verification demo
- ✅ Responsive design

### Full Version
- ✅ All demo features
- ✅ Real backend API
- ✅ AI model integration
- ✅ Database persistence
- ✅ Blockchain integration
- ✅ Admin panel

## Next Steps

1. **Try the demo** to see all features
2. **Install prerequisites** for full functionality
3. **Run the full application** for complete experience
4. **Explore the code** to understand the architecture

Enjoy exploring the AI + Blockchain Genetic Health Twin application! 🧬
