# Recruitment Management System - Full Stack DSA Project

A complete recruitment management system built with pure Data Structures and Algorithms (DSA), featuring a modern web frontend and a Java backend REST API.

## 📋 Project Overview

This system implements all core logic using DSA concepts:
- **Linked List** - Candidate storage
- **HashMap** - Fast search and lookups
- **Priority Queue (Heap)** - Shortlisting candidates
- **Queue** - Application flow tracking
- **Stack** - Interview undo operations
- **Tree** - Recruiter hierarchy
- **Graph + DFS** - Dependency detection
- **Merge Sort** - Candidate sorting by score

## 🏗️ Architecture

### Frontend
- **HTML/CSS/JavaScript** (Vanilla - no frameworks)
- **Features**: Dashboard, Candidate Management, Job Management, Application Tracking, Shortlisting, Interview Scheduler, Reports

### Backend
- **Java** with REST API using `HttpServer`
- **In-memory data structures** (no database required)
- **JSON communication** between frontend and backend

## 📂 Project Structure

```
DSA_proj/
├── frontend/
│   ├── index.html          # Main dashboard
│   ├── css/
│   │   └── style.css       # All styling
│   └── js/
│       ├── api.js          # API communication layer
│       └── app.js          # Frontend logic
└── backend/
    ├── Candidate.java              # Candidate model
    ├── Job.java                    # Job model
    ├── Application.java            # Application model
    ├── CandidateLinkedList.java    # Linked list implementation
    ├── RecruitmentSystem.java      # Core DSA logic
    └── RecruitmentAPIServer.java   # REST API server
```

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Any modern web browser
- Port 8080 available for the backend

### Installation & Running

#### Step 1: Compile the Java Backend

```bash
cd backend
javac *.java
```

#### Step 2: Run the API Server

```bash
java RecruitmentAPIServer
```

Expected output:
```
Recruitment API Server started on http://localhost:8080
```

#### Step 3: Open Frontend in Browser

Simply open `frontend/index.html` in your web browser, or use a local server:

```bash
# Using Python 3
cd frontend
python -m http.server 8000

# Using Python 2
python -m SimpleHTTPServer 8000

# Using Node.js (if installed)
npx http-server frontend -p 8000
```

Then visit: `http://localhost:8000`

## 💻 Features

### Candidate Management
- Add candidates with skills, experience, and scores
- View all candidates in a linked list
- Search candidates by ID (HashMap lookup)
- Search candidates by skill (Set-based lookup)
- Display candidate details

### Job Management
- Create job openings with requirements
- View all open positions
- Track job requirements and positions

### Application Tracking
- Create applications (Queue-based)
- Track application status (Applied → Interview → Selected/Rejected)
- View all applications with dates

### Shortlisting Panel
- Add candidates to shortlist (Priority Queue/Max Heap)
- View top 10 candidates ranked by score
- Visual card-based display

### Interview Scheduler
- Schedule interviews for applications
- Undo interview operations (Stack-based)
- View interview history

### Reports & Analytics
- **Sorted Candidates Report** - Candidates sorted by score (Merge Sort)
- **Recruiter Hierarchy** - Organizational tree structure
- **System Statistics** - Total counts and metrics

## 🔧 API Endpoints

### Candidates
- `GET /api/candidates` - Get all candidates
- `POST /api/candidates` - Add new candidate
- `GET /api/candidates/{id}` - Get candidate by ID
- `GET /api/search?skill={skill}` - Search by skill

### Jobs
- `GET /api/jobs` - Get all jobs
- `POST /api/jobs` - Add new job
- `GET /api/jobs/{id}` - Get job by ID

### Applications
- `GET /api/applications` - Get all applications
- `POST /api/applications` - Create new application

### Shortlist
- `GET /api/shortlist?count=10` - Get top candidates
- `POST /api/shortlist` - Add to shortlist

### Interview
- `POST /api/interview/undo` - Undo last interview

### Other
- `GET /api/statistics` - Get system statistics
- `GET /api/recruiter-hierarchy` - Get recruiter tree

## 📊 Data Structures Used

| Feature | Data Structure | Purpose |
|---------|---|---|
| Candidate Storage | Linked List | Sequential storage and iteration |
| Fast Search | HashMap | O(1) candidate lookup by ID |
| Skill Search | HashMap<String, Set<Integer>> | Group candidates by skills |
| Job Storage | HashMap | O(1) job lookup |
| Applications | Queue | FIFO processing of applications |
| Shortlisting | Priority Queue (Max Heap) | Get top N candidates by score |
| Undo Operations | Stack | Reverse interview scheduling |
| Recruiter Structure | Tree | Organizational hierarchy |
| Sorting | Merge Sort | Sort candidates by score |
| Dependencies | Graph + DFS | Detect cyclic job dependencies |

## 🧪 Test Scenarios

### Scenario 1: Add Candidates
1. Navigate to "Candidates" page
2. Click "Add Candidate"
3. Fill in details: Name, Skills (comma-separated), Experience, Score
4. Click "Add Candidate"

### Scenario 2: Search Candidates
- Search by ID: Enter candidate ID and click Search
- Search by Skill: Enter skill name and click Search

### Scenario 3: Create Job & Apply
1. Go to "Jobs" page, add a job
2. Go to "Applications" page
3. Create application with candidate ID and job ID

### Scenario 4: Shortlist Candidates
1. Go to "Shortlist" page
2. Add candidates to shortlist
3. View ranked candidates

### Scenario 5: Generate Reports
1. Go to "Reports" page
2. Generate sorted report (Merge Sort)
3. View recruiter hierarchy (Tree)
4. Check system statistics

## 🔍 Code Highlights

### Linked List Implementation (Candidate Storage)
```java
public class CandidateLinkedList {
    private Candidate head;
    
    public void add(Candidate candidate) {
        candidate.next = head;
        head = candidate;
    }
    
    public Candidate searchById(int id) {
        Candidate current = head;
        while (current != null) {
            if (current.id == id) return current;
            current = current.next;
        }
        return null;
    }
}
```

### Priority Queue for Shortlisting
```java
private PriorityQueue<Candidate> shortlistHeap;

public List<Candidate> getTopCandidates(int count) {
    List<Candidate> topCandidates = new ArrayList<>();
    PriorityQueue<Candidate> tempHeap = new PriorityQueue<>(shortlistHeap);
    
    while (!tempHeap.isEmpty() && count > 0) {
        topCandidates.add(tempHeap.poll());
        count--;
    }
    return topCandidates;
}
```

### Merge Sort Implementation
```java
private void mergeSort(List<Candidate> arr, int left, int right) {
    if (left < right) {
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
}
```

## 🌐 Browser Compatibility

- Chrome (Latest)
- Firefox (Latest)
- Safari (Latest)
- Edge (Latest)

## 📝 Notes

- The system stores all data in memory. Refreshing the frontend page won't clear data, but restarting the backend will.
- CORS is enabled on the backend to allow frontend requests from different origins.
- API requests use JSON format for communication.
- The backend uses Java's built-in `HttpServer` for simplicity (no external frameworks).

## 🚧 Future Enhancements

- Database integration (MySQL/PostgreSQL)
- User authentication and authorization
- Advanced filtering and analytics
- Email notifications
- Interview video integration
- Resume upload and parsing

## 📄 License

This is an educational project for learning DSA concepts through practical application.

## 👨‍💻 Author

Created as a comprehensive Full-Stack DSA project demonstrating:
- Data Structures and Algorithms in practice
- Frontend-Backend integration
- REST API design
- System architecture

---

**Happy Recruiting! 🎉**
#   R e c r u i t m e n t - M a n a g e m e n t - S y s t e m  
 