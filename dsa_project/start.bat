@echo off
REM Quick Start Script for Recruitment Management System (Windows)

echo.
echo =========================================
echo Recruitment Management System - Quick Start
echo =========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 8 or higher from https://www.java.com
    pause
    exit /b 1
)

echo [OK] Java is installed
java -version
echo.

REM Navigate to backend
cd backend
echo Compiling Java backend...
echo.

REM Compile Java files
javac *.java
if %errorlevel% neq 0 (
    echo ERROR: Compilation failed!
    echo Please check the error messages above.
    pause
    exit /b 1
)

echo [OK] Backend compiled successfully
echo.

REM Display instructions
echo.
echo =========================================
echo STARTING RECRUITMENT API SERVER
echo =========================================
echo.
echo Server will run on: http://localhost:8080
echo Press Ctrl+C to stop the server
echo.
echo =========================================
echo NEXT STEPS - Open Frontend
echo =========================================
echo.
echo Option 1: Use Python (Recommended)
echo   - Open a new Command Prompt
echo   - cd frontend
echo   - python -m http.server 8000
echo   - Visit: http://localhost:8000
echo.
echo Option 2: Open directly in browser
echo   - Navigate to: frontend/index.html
echo.
echo Option 3: Use Node.js (if installed)
echo   - Open a new Command Prompt
echo   - npx http-server frontend -p 8000
echo   - Visit: http://localhost:8000
echo.
echo =========================================
echo.

REM Start the server
echo Starting API Server...
java RecruitmentAPIServer

pause
