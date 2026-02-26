# System Architecture & Design Document

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     WEB BROWSER                              │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  Frontend (HTML/CSS/JavaScript)                        │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  Pages:                                          │ │ │
│  │  │  • Dashboard        • Shortlist                  │ │ │
│  │  │  • Candidates       • Interview Schedule         │ │ │
│  │  │  • Jobs             • Reports                    │ │ │
│  │  │  • Applications                                  │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  └────────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────────┘
                          ↓ ↑
                   JSON over HTTP
                    (CORS Enabled)
                          ↓ ↑
┌──────────────────────────────────────────────────────────────┐
│              REST API SERVER (localhost:8080)                │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  RecruitmentAPIServer (Java HttpServer)               │ │
│  │  ┌──────────────────────────────────────────────────┐ │ │
│  │  │  REST Endpoints:                                 │ │ │
│  │  │  GET    /api/candidates                          │ │ │
│  │  │  POST   /api/candidates                          │ │ │
│  │  │  GET    /api/candidates/{id}                     │ │ │
│  │  │  GET    /api/search?skill=...                    │ │ │
│  │  │  GET    /api/jobs                                │ │ │
│  │  │  POST   /api/jobs                                │ │ │
│  │  │  GET    /api/applications                        │ │ │
│  │  │  POST   /api/applications                        │ │ │
│  │  │  GET    /api/shortlist                           │ │ │
│  │  │  POST   /api/shortlist                           │ │ │
│  │  │  POST   /api/interview/undo                      │ │ │
│  │  │  GET    /api/statistics                          │ │ │
│  │  │  GET    /api/recruiter-hierarchy                 │ │ │
│  │  └──────────────────────────────────────────────────┘ │ │
│  └────────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────────┘
                          ↓ ↑
                    Method Calls
                          ↓ ↑
┌──────────────────────────────────────────────────────────────┐
│           CORE RECRUITMENT SYSTEM (Java Logic)              │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  RecruitmentSystem Class                              │ │
│  │                                                        │ │
│  │  Candidate Management                                 │ │
│  │  ├─ CandidateLinkedList (Linked List)                │ │
│  │  ├─ HashMap<Id, Candidate>                           │ │
│  │  └─ HashMap<Skill, Set<Id>>                          │ │
│  │                                                        │ │
│  │  Job Management                                       │ │
│  │  └─ HashMap<Id, Job>                                 │ │
│  │                                                        │ │
│  │  Application Processing                               │ │
│  │  └─ Queue<Application>                               │ │
│  │                                                        │ │
│  │  Shortlisting                                         │ │
│  │  └─ PriorityQueue<Candidate> (Max Heap)              │ │
│  │                                                        │ │
│  │  Interview Undo                                       │ │
│  │  └─ Stack<Application>                               │ │
│  │                                                        │ │
│  │  Hierarchy & Dependencies                             │ │
│  │  ├─ TreeNode (Recruiter Hierarchy)                   │ │
│  │  └─ HashMap<JobId, List<JobId>> (Graph)              │ │
│  │                                                        │ │
│  │  Sorting & Algorithms                                 │ │
│  │  ├─ Merge Sort (candidates by score)                 │ │
│  │  └─ DFS (cycle detection)                            │ │
│  └────────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────────┘
                          ↓ ↑
                    Data Operations
                          ↓ ↑
┌──────────────────────────────────────────────────────────────┐
│             IN-MEMORY DATA STORAGE (No Database)             │
│  ┌────────────────────────────────────────────────────────┐ │
│  │  All Data Structures:                                 │ │
│  │  • Linked List of Candidates                          │ │
│  │  • Hash Maps for fast lookups                         │ │
│  │  • Queues for application flow                        │ │
│  │  • Heap for shortlisting                              │ │
│  │  • Stack for undo history                             │ │
│  │  • Tree for hierarchy                                 │ │
│  │  • Graph adjacency list for dependencies              │ │
│  │                                                        │ │
│  │  Data persists during server runtime                 │ │
│  │  Resets on server restart                            │ │
│  └────────────────────────────────────────────────────────┘ │
└──────────────────────────────────────────────────────────────┘
```

---

## Data Flow Diagrams

### 1. Adding a Candidate

```
Frontend Form
    ↓
JSON Payload:
{
  "name": "John Doe",
  "skills": ["Java", "Python"],
  "experience": 5,
  "score": 92
}
    ↓
POST /api/candidates
    ↓
RecruitmentAPIServer.handleAddCandidate()
    ↓
RecruitmentSystem.addCandidate()
    ├─ Create Candidate object
    ├─ candidateList.add() [Linked List O(1)]
    ├─ candidateMap.put() [HashMap O(1)]
    └─ skillToCandidatesMap.update() [Set O(1)]
    ↓
Return JSON:
{
  "success": true,
  "candidateId": 1,
  "message": "Candidate added successfully"
}
    ↓
Frontend displays feedback
```

### 2. Searching Candidate by ID

```
Frontend: Enter ID "5"
    ↓
GET /api/candidates/5
    ↓
RecruitmentAPIServer.handleGetCandidate(5)
    ↓
RecruitmentSystem.getCandidateById(5)
    ├─ candidateMap.get(5)  [O(1) HashMap lookup]
    └─ Return candidate or null
    ↓
Return JSON with candidate data
    ↓
Frontend displays candidate details
```

### 3. Searching Candidates by Skill

```
Frontend: Enter skill "Java"
    ↓
GET /api/search?skill=Java
    ↓
RecruitmentAPIServer.handleSearch()
    ↓
RecruitmentSystem.searchCandidatesBySkill("Java")
    ├─ skillToCandidatesMap.get("Java") [O(1)]
    │  Returns: {1, 3, 5} (IDs)
    ├─ For each ID:
    │  └─ candidateMap.get(id) [O(1)]
    └─ Return list of candidates
    ↓
Return JSON array of candidates with skill "Java"
    ↓
Frontend displays results
```

### 4. Shortlisting Candidate

```
Frontend: Click "Add to Shortlist" for candidate 5
    ↓
POST /api/shortlist { candidateId: 5 }
    ↓
RecruitmentSystem.addToShortlist(5)
    ├─ candidateMap.get(5) [O(1)]
    └─ shortlistHeap.add(candidate) [O(log n) Heap insertion]
    ↓
Return success response
    ↓
Frontend calls GET /api/shortlist?count=10
    ↓
RecruitmentSystem.getTopCandidates(10)
    ├─ Extract top 10 from heap [O(k log n)]
    └─ Return sorted by score
    ↓
Frontend displays ranked candidate cards
```

### 5. Generating Sorted Report

```
Frontend: Click "Generate Sorted Report"
    ↓
JavaScript calls loadCandidates() then sorts locally
Alternative: Backend can sort using:
    ↓
RecruitmentSystem.sortCandidatesByScore()
    ├─ candidateList.getAll() [O(n)]
    ├─ mergeSort() [O(n log n)]
    └─ Return sorted list
    ↓
Frontend displays candidates ranked by score
```

---

## Component Interaction Diagram

```
┌────────────────────────────────────────────────────────────┐
│                  RecruitmentSystem                         │
├────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │  Add Candidate  │───────→│ Candidate Models │          │
│  └─────────────────┘        │ (id, name, etc)  │          │
│                             └──────────────────┘          │
│                                      ↓                    │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Search by ID    │───────→│ HashMap<Id>      │   O(1)   │
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Search by Skill │───────→│ HashMap<Skill>   │   O(1)   │
│  └─────────────────┘        └──────────────────┘          │
│                                      ↓                    │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │   Shortlist     │───────→│ PriorityQueue    │  O(log n)│
│  └─────────────────┘        │ (Max Heap)       │          │
│                             └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Process App     │───────→│ Queue<Applic>    │   O(1)   │
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Undo Interview  │───────→│ Stack<Applic>    │   O(1)   │
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Sort by Score   │───────→│ Merge Sort       │ O(n log n)│
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ Check Dependency│───────→│ Graph + DFS      │  O(V+E)  │
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
│  ┌─────────────────┐        ┌──────────────────┐          │
│  │ View Hierarchy  │───────→│ TreeNode         │   O(n)   │
│  └─────────────────┘        └──────────────────┘          │
│                                                             │
└────────────────────────────────────────────────────────────┘
```

---

## Request-Response Pipeline

```
HTTP Request Lifecycle
========================

1. Request Received
   ─────────────────
   GET /api/candidates/5
   Headers: Content-Type: application/json
   
2. Server Processing
   ──────────────────
   a) Identify endpoint → /api/candidates/{id}
   b) Parse ID → 5
   c) Route to handler → handleGetCandidate(exchange, 5)
   
3. Business Logic
   ──────────────
   a) Call system → getCandidateById(5)
   b) HashMap lookup → O(1)
   c) Return Candidate object
   
4. Response Formatting
   ───────────────────
   a) Convert to JSON
   b) Wrap in response object
   c) Add headers (CORS, Content-Type)
   
5. Response Sent
   ────────────
   {
     "success": true,
     "data": {
       "id": 5,
       "name": "John Doe",
       "score": 92,
       ...
     }
   }
   Status: 200 OK
```

---

## Memory Layout

### Candidate Storage During Runtime

```
LinkedList (Sequential Access):
[Candidate1] → [Candidate2] → [Candidate3] → [Candidate4] → null

HashMap (Fast Access):
┌─────────────────────────┐
│ Key │ Value             │
├─────┼───────────────────┤
│ 1   │ Candidate1 ◄──────┼─── Same objects
│ 2   │ Candidate2 ◄──────┼── (no duplication)
│ 3   │ Candidate3 ◄──────┼── (memory efficient)
│ 4   │ Candidate4 ◄──────┼──┐
└─────────────────────────┘  │
                             Same object
                             referenced from
                             both structures
```

### Heap Structure (Priority Queue)

```
Max Heap (Sorted by Score):
         [Score: 92]
        /           \
   [Score: 88]    [Score: 85]
   /        \        /
[80]    [75]    [70]

Extract Order: 92 → 88 → 85 → 80 → 75 → 70
```

---

## Performance Characteristics

### Operation Complexity Table

| Operation | Best Case | Avg Case | Worst Case | Used For |
|-----------|-----------|----------|-----------|----------|
| Add Candidate | O(1) | O(1) | O(1) | Onboarding |
| Get by ID | O(1) | O(1) | O(n) | Search |
| Get by Skill | O(1) | O(k) | O(n) | Filter |
| Add to Queue | O(1) | O(1) | O(1) | Apply |
| Process Queue | O(1) | O(1) | O(1) | Review |
| Add to Heap | O(1) | O(log n) | O(log n) | Shortlist |
| Get Top K | O(k log n) | O(k log n) | O(k log n) | Ranking |
| Push to Stack | O(1) | O(1) | O(1) | Interview |
| Pop from Stack | O(1) | O(1) | O(1) | Undo |
| Traverse Tree | O(h) | O(n) | O(n) | Hierarchy |
| DFS Graph | O(V+E) | O(V+E) | O(V+E) | Dependency |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | Report |

---

## Scalability Analysis

### Current System (In-Memory)
- Time Complexity: Excellent for lookups and operations
- Space Complexity: O(n) where n = total candidates + jobs
- Limitations: 
  - Data lost on server restart
  - Single server (single point of failure)
  - Memory-bound to available RAM

### Recommended for Production
1. **Replace HashMap with Database Indexes**
   - Trade: Slightly slower lookups
   - Gain: Persistent storage, larger datasets

2. **Add Caching Layer**
   - Cache frequently accessed candidates
   - Reduce database queries

3. **Implement Connection Pooling**
   - Multiple backend servers
   - Load balancing

4. **Add Message Queue**
   - Asynchronous processing
   - Better scalability for large batches

---

## Error Handling Strategy

```
Request
   ↓
┌─ Valid? ─────────────→ NO ─→ Return 400 Bad Request
│  Yes
│
├─ Endpoint exists? ────→ NO ─→ Return 404 Not Found
│  Yes
│
├─ Process ─────────────→ Error ─→ Return 500 Server Error
│  Success
│
└─→ Return 200 + Data ✓
```

---

This architecture enables:
- **Fast Operations**: O(1) and O(log n) for most operations
- **Clean Separation**: Frontend/Backend boundary
- **Extensibility**: Easy to add new DSA features
- **Educational Value**: Learn real-world system design

---
