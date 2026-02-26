#!/bin/bash
# Quick Start Script for Recruitment Management System

echo "========================================="
echo "Recruitment Management System - Quick Start"
echo "========================================="
echo ""

# Colors
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo -e "${YELLOW}Java is not installed. Please install Java 8 or higher.${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Java is installed${NC}"
java -version
echo ""

# Navigate to backend directory
cd backend
echo "Compiling Java backend..."

# Compile all Java files
if javac *.java 2>&1 | grep -E "error|Error"; then
    echo -e "${YELLOW}Compilation errors found. Please check:${NC}"
    echo "1. Make sure all required libraries are available"
    echo "2. Java version is 8 or higher"
    exit 1
fi

echo -e "${GREEN}✓ Backend compiled successfully${NC}"
echo ""

# Start the server
echo "Starting Recruitment API Server..."
echo -e "${GREEN}Starting on http://localhost:8080${NC}"
echo "Press Ctrl+C to stop the server"
echo ""

java RecruitmentAPIServer &
SERVER_PID=$!

# Give server time to start
sleep 2

# Check if server is running
if ! kill -0 $SERVER_PID 2>/dev/null; then
    echo -e "${YELLOW}Failed to start server${NC}"
    exit 1
fi

echo -e "${GREEN}✓ Server is running (PID: $SERVER_PID)${NC}"
echo ""
echo "========================================="
echo "Frontend Setup"
echo "========================================="
echo ""
echo -e "${YELLOW}Choose an option to serve the frontend:${NC}"
echo "1. Python 3 (python -m http.server 8000)"
echo "2. Python 2 (python -m SimpleHTTPServer 8000)"
echo "3. Node.js (npx http-server frontend -p 8000)"
echo "4. Manual (open frontend/index.html directly)"
echo ""
echo "For Option 1 (Python 3):"
echo "  cd frontend && python -m http.server 8000"
echo ""
echo "Then visit: http://localhost:8000"
echo ""
echo "========================================="
echo "Sample Data You Can Add:"
echo "========================================="
echo ""
echo "CANDIDATES:"
echo "1. John Doe - Skills: Java, Python, DSA - Exp: 5 yrs - Score: 92"
echo "2. Jane Smith - Skills: JavaScript, React, CSS - Exp: 3 yrs - Score: 85"
echo "3. Bob Wilson - Skills: Java, SQL, Spring - Exp: 7 yrs - Score: 88"
echo ""
echo "JOBS:"
echo "1. Senior Developer - Skills: Java, DSA, SQL - Min Exp: 5 yrs - Positions: 2"
echo "2. Frontend Developer - Skills: JavaScript, React, CSS - Min Exp: 2 yrs - Positions: 3"
echo ""
echo "========================================="
echo "Server Running! Press Ctrl+C to stop."
echo "========================================="
echo ""

# Wait for server
wait $SERVER_PID
