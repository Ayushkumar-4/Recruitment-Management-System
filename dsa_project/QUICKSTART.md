# Recruitment Management System - Quick Start Guide

## 🎯 Quick Setup

### Windows Users:
```bash
cd backend
javac *.java
java RecruitmentAPIServer
```

Then in another terminal:
```bash
cd frontend
python -m http.server 8000
```

Visit: `http://localhost:8000`

### Mac/Linux Users:
```bash
./start.sh
```

## 🧪 Sample Test Data

### Add These Candidates:

1. **Candidate 1:**
   - Name: John Doe
   - Skills: Java, Python, DSA
   - Experience: 5 years
   - Score: 92

2. **Candidate 2:**
   - Name: Jane Smith
   - Skills: JavaScript, React, CSS
   - Experience: 3 years
   - Score: 85

3. **Candidate 3:**
   - Name: Bob Wilson
   - Skills: Java, SQL, Spring
   - Experience: 7 years
   - Score: 88

### Add These Jobs:

1. **Job 1:**
   - Title: Senior Java Developer
   - Skills: Java, DSA, SQL
   - Min Experience: 5 years
   - Positions: 2

2. **Job 2:**
   - Title: Frontend Developer
   - Skills: JavaScript, React, CSS
   - Min Experience: 2 years
   - Positions: 3

## 🧭 Using the System

### 1. Dashboard
- View summary statistics
- See overall recruitment metrics

### 2. Candidates
- Add new candidates with skills and scores
- Search by candidate ID
- Search by specific skill
- View all candidates

### 3. Jobs
- Create job openings
- Specify required skills and experience
- Track number of positions

### 4. Applications
- Create applications linking candidates to jobs
- Track application status
- View application dates

### 5. Shortlist
- Add promising candidates to shortlist
- View top 10 candidates ranked by score
- See ranked candidate cards

### 6. Interview Schedule
- Schedule interviews (stub functionality)
- Undo interview operations (Stack-based)

### 7. Reports
- **Sorted Report**: Candidates sorted by score (Merge Sort)
- **Hierarchy**: View recruiter organization (Tree)
- **Statistics**: System-wide metrics

## 🔴 Troubleshooting

### Server won't start?
- Check if port 8080 is already in use
- Make sure Java is installed (`java -version`)
- Try a different port by modifying line in RecruitmentAPIServer.java

### Frontend won't load?
- Make sure backend server is running
- Check browser console for errors (F12)
- Ensure port 8000 (or your chosen port) is available

### Compilation errors?
- Make sure you're in the `backend` directory
- Check Java version: `java -version` (should be 8+)
- Delete any `.class` files and recompile

## 📊 Data Flow (DSA Concepts in Action)

1. **Add Candidate**
   - Linked List: New candidate added to list
   - HashMap: Fast lookup map updated
   - HashSet: Skill index updated

2. **Search Candidate**
   - By ID: HashMap lookup O(1)
   - By Skill: HashSet lookup O(1)

3. **Shortlist**
   - Priority Queue: Maintains max-heap sorted by score
   - Top candidates retrieved in O(log n)

4. **View Reports**
   - Merge Sort: O(n log n) sorting of candidates

## 🎓 Learning Outcomes

This project demonstrates:
- ✓ Linked List operations
- ✓ HashMap for efficient lookup
- ✓ HashSet for set operations
- ✓ Priority Queue (Heap) for ranking
- ✓ Queue for application flow
- ✓ Stack for undo operations
- ✓ Tree structures for hierarchy
- ✓ Graph algorithms
- ✓ Sorting algorithms (Merge Sort)
- ✓ REST API design
- ✓ Full-stack development
- ✓ Frontend-Backend communication

## 📞 API Testing

You can test the API using curl or Postman:

```bash
# Get all candidates
curl http://localhost:8080/api/candidates

# Get all jobs
curl http://localhost:8080/api/jobs

# Add candidate (POST)
curl -X POST http://localhost:8080/api/candidates \
  -H "Content-Type: application/json" \
  -d '{"name":"John","skills":["Java","Python"],"experience":5,"score":90}'
```

## ✨ Features Implemented

- [x] Candidate Management (Linked List + HashMap)
- [x] Fast Search (HashMap + HashSet)
- [x] Job Management
- [x] Application Tracking (Queue)
- [x] Shortlisting (Priority Queue)
- [x] Interview Undo (Stack)
- [x] Recruiter Hierarchy (Tree)
- [x] Sorting Report (Merge Sort)
- [x] REST API Server
- [x] Complete Frontend UI
- [x] CORS Support
- [x] In-memory Storage

Enjoy exploring the system! 🚀
