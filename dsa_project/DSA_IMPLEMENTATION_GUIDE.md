# DSA Implementation Mapping Document

## Complete Data Structure & Algorithm Implementation

This document maps each feature to its corresponding DSA implementation.

---

## 1. LINKED LIST - Candidate Storage

**File:** `backend/CandidateLinkedList.java`

**Purpose:** Primary storage for all candidates

**Implementation:**
```
Node Structure:
┌─────────────┬──────────┬────────┐
│   Data      │  Pointer │ Skills │
├─────────────┼──────────┼────────┤
│ Candidate   │ next --> │ Array  │
└─────────────┴──────────┴────────┘
                  ↓
        ┌─────────────────┐
        │  Next Candidate │
        │   (next node)   │
        └─────────────────┘
```

**Time Complexity:**
- Add: O(1) - Insert at head
- Search by ID: O(n) - Linear search
- Get All: O(n) - Traverse list
- Display: O(n) - Print all nodes

**Key Methods:**
```java
public void add(Candidate candidate)              // O(1)
public Candidate searchById(int id)               // O(n)
public List<Candidate> getAll()                   // O(n)
public Candidate getById(int id)                  // O(n)
```

**Usage in System:**
- Maintain insertion order
- Sequential traversal of candidates
- Integration with merge sort for reports

---

## 2. HASHMAP - Fast Candidate Lookup

**File:** `backend/RecruitmentSystem.java`

**Purpose:** O(1) lookup of candidates by ID

**Structure:**
```
┌──────────────────────────┐
│ HashMap<Integer, Candidate>│
├──────────────────────────┤
│ Key (Candidate ID) → Value│
├──────────────────────────┤
│ 1 → Candidate Object     │
│ 2 → Candidate Object     │
│ 3 → Candidate Object     │
└──────────────────────────┘
```

**Dual Storage:**
```
Linked List        HashMap          Benefit
─────────────      ─────────────    ──────────────
Sequential Data    Indexed Data     Order + Speed
(Traversal)        (Lookup)
```

**Time Complexity:**
- Insert: O(1) average
- Search by ID: O(1) average
- Delete: O(1) average

**Implementation:**
```java
private HashMap<Integer, Candidate> candidateMap;

public void addCandidate(...) {
    candidateList.add(candidate);      // O(1)
    candidateMap.put(id, candidate);   // O(1)
}

public Candidate getCandidateById(int id) {
    return candidateMap.get(id);       // O(1)
}
```

---

## 3. HASHMAP with HashSet - Skill-Based Search

**File:** `backend/RecruitmentSystem.java`

**Purpose:** Index candidates by skills for quick search

**Structure:**
```
┌─────────────────────────────────────┐
│ HashMap<Skill, Set<CandidateIDs>>  │
├─────────────────────────────────────┤
│ "Java" → {1, 3, 5}                  │
│ "Python" → {2, 3, 4}                │
│ "JavaScript" → {4, 6}               │
│ "React" → {4, 6}                    │
└─────────────────────────────────────┘
```

**Time Complexity:**
- Add skill: O(1)
- Search by skill: O(k) where k = candidates with skill
- Total: O(n) to process results

**Implementation:**
```java
private HashMap<String, Set<Integer>> skillToCandidatesMap;

// Index creation when adding candidate
for (String skill : skills) {
    skillToCandidatesMap.putIfAbsent(skill, new HashSet<>());
    skillToCandidatesMap.get(skill).add(id);
}

// Search by skill - O(1) map lookup + O(k) result processing
public List<Candidate> searchCandidatesBySkill(String skill) {
    List<Candidate> result = new ArrayList<>();
    Set<Integer> candidateIds = skillToCandidatesMap.get(skill);
    for (int id : candidateIds) {
        result.add(candidateMap.get(id));
    }
    return result;
}
```

---

## 4. QUEUE - Application Flow Processing

**File:** `backend/RecruitmentSystem.java`

**Purpose:** FIFO processing of job applications

**Structure:**
```
Queue Workflow:
FRONT                                    REAR
  ┌──────────────────────────────────────┐
  │ App1 │ App2 │ App3 │ App4 │ App5 │ App6 │
  │(FIFO Processing order)               │
  └──────────────────────────────────────┘
   ↑
   │ poll() - Process
   │ (First come, first served)
```

**Time Complexity:**
- Add: O(1) - enqueue
- Process: O(1) - dequeue
- Peek: O(1) - view next

**Implementation:**
```java
private Queue<Application> applicationQueue;

public int createApplication(int candidateId, int jobId) {
    Application app = new Application(id, candidateId, jobId);
    applicationQueue.add(app);                  // O(1)
    return id;
}

public Application getNextApplication() {
    return applicationQueue.peek();             // O(1)
}

public Application processNextApplication() {
    return applicationQueue.poll();             // O(1)
}
```

**Application Status Flow:**
```
Created → Queued → Peek → Processed → Interview → Decision
(in Queue)      (FIFO order)
```

---

## 5. PRIORITY QUEUE (MAX HEAP) - Shortlisting

**File:** `backend/RecruitmentSystem.java`

**Purpose:** Maintain candidates sorted by score in descending order

**Heap Structure (Max Heap):**
```
                    [92 - John]
                   /            \
            [88 - Bob]        [85 - Jane]
           /        \        /
       [80]      [75]    [70]

Sorted Output (Top N):
92 > 88 > 85 > 80 > 75 > 70
```

**Time Complexity:**
- Insert: O(log n)
- Extract Max: O(log n)
- Peek Max: O(1)
- Get Top K: O(k log n)

**Implementation:**
```java
private PriorityQueue<Candidate> shortlistHeap;

// Comparator for max heap (descending order)
this.shortlistHeap = new PriorityQueue<>((a, b) -> 
    Integer.compare(b.score, a.score)          // Max heap
);

public void addToShortlist(int candidateId) {
    Candidate candidate = candidateMap.get(candidateId);
    shortlistHeap.add(candidate);               // O(log n)
}

public List<Candidate> getTopCandidates(int count) {
    List<Candidate> topCandidates = new ArrayList<>();
    PriorityQueue<Candidate> tempHeap = new PriorityQueue<>(shortlistHeap);
    
    while (!tempHeap.isEmpty() && count > 0) {
        topCandidates.add(tempHeap.poll());    // O(log n)
        count--;
    }
    return topCandidates;                       // Total: O(k log n)
}
```

**Heap Operations Visualization:**
```
Add Operation:
heap.add(score=85)                O(log n)
                 [92]
                /    \
           [88]      [85] ← New
          /   \
       [80]  [75]

Extract Operation:
candidate = heap.poll()           O(log n)
Returns: [92]
Remaining heap re-balances
```

---

## 6. STACK - Interview Undo Functionality

**File:** `backend/RecruitmentSystem.java`

**Purpose:** Track interview history and support undo operations

**LIFO Structure:**
```
Stack (LIFO - Last In, First Out)
     ┌─────────────────┐
     │  Interview 5    │  ← Top (Most Recent)
     ├─────────────────┤
     │  Interview 4    │
     ├─────────────────┤
     │  Interview 3    │
     ├─────────────────┤
     │  Interview 2    │
     ├─────────────────┤
     │  Interview 1    │
     └─────────────────┘
```

**Time Complexity:**
- Push: O(1)
- Pop: O(1)
- Peek: O(1)

**Implementation:**
```java
private Stack<Application> interviewStack;

public void scheduleInterview(int applicationId, Date interviewDate) {
    // Find application and update
    Application app = findApplication(applicationId);
    app.status = "Interview Scheduled";
    app.scheduledInterviewDate = interviewDate;
    interviewStack.push(app);                   // O(1)
}

public Application undoInterview() {
    if (!interviewStack.isEmpty()) {
        Application app = interviewStack.pop(); // O(1)
        app.status = "Applied";
        app.scheduledInterviewDate = null;
        return app;
    }
    return null;
}
```

**Undo History:**
```
Scheduled Interview 5
    ↑
    │ undo()
    ↓
Scheduled Interview 4
    ↑
    │ undo()
    ↓
Scheduled Interview 3
    ...
```

---

## 7. TREE - Recruiter Hierarchy

**File:** `backend/RecruitmentSystem.java`, `TreeNode` class

**Purpose:** Represent organizational structure

**Tree Structure:**
```
                    [CEO]
                   /      \
          [Hiring Manager] [Team Lead]
          /        |  \            |
     [Junior] [Manager] [HR]    [Tech Lead]
```

**Time Complexity:**
- Insert: O(1) - direct child addition
- Traverse: O(n) - visit all nodes
- Search: O(n) - linear search through tree
- Height: O(h) - where h is height

**Implementation:**
```java
class TreeNode {
    int id;
    String name;
    List<TreeNode> children;
    
    TreeNode(int id, String name) {
        this.children = new ArrayList<>();
    }
    
    void addChild(TreeNode child) {
        this.children.add(child);              // O(1)
    }
}

private void displayTree(TreeNode node, int level, List<String> hierarchy) {
    hierarchy.add("  ".repeat(level) + node.name);
    for (TreeNode child : node.children) {
        displayTree(child, level + 1, hierarchy);  // O(n)
    }
}
```

**In-order Traversal for Reports:**
```
Pre-order: CEO → Hiring Manager → Junior → Manager → HR → Team Lead → Tech Lead
(Parent before children)
```

---

## 8. GRAPH + DFS - Dependency Detection

**File:** `backend/RecruitmentSystem.java`

**Purpose:** Detect cyclic dependencies between job requirements

**Graph Representation (Adjacency List):**
```
Job Dependencies:
┌──────────────────────────┐
│ HashMap<JobId, List>     │
├──────────────────────────┤
│ Job 1 → [Job 2, Job 3]   │
│ Job 2 → [Job 3]          │
│ Job 3 → []               │
│ Job 4 → [Job 1]          │
└──────────────────────────┘

Visual Graph:
Job 1 ──→ Job 2 ──→ Job 3
 ↑                      ↓
 └──────── Job 4 ──────┘
```

**Time Complexity:**
- Build graph: O(V + E) where V=jobs, E=dependencies
- DFS cycle detection: O(V + E)
- Space: O(V + E)

**Implementation:**
```java
private HashMap<Integer, List<Integer>> dependencyGraph;

// DFS-based cycle detection
private boolean hasCycle(int node, Set<Integer> visited, 
                        Set<Integer> recStack) {
    visited.add(node);                         // Mark visited
    recStack.add(node);                        // Add to recursion stack
    
    // Check all neighbors
    for (int neighbor : dependencyGraph.get(node)) {
        if (!visited.contains(neighbor)) {
            if (hasCycle(neighbor, visited, recStack)) {
                return true;                   // Cycle found
            }
        } else if (recStack.contains(neighbor)) {
            return true;                       // Back edge found → Cycle
        }
    }
    
    recStack.remove(node);                     // Backtrack
    return false;
}

public boolean hasCyclicDependency() {
    for (int jobId : dependencyGraph.keySet()) {
        if (hasCycle(jobId, new HashSet<>(), new HashSet<>())) {
            return true;
        }
    }
    return false;                              // No cycle
}
```

**Cycle Detection Example:**
```
Cyclic:         Job 1 → Job 2
                 ↑         ↓
                 ←────────┘
Returns: true (Cycle detected)

Acyclic:        Job 1 → Job 2 → Job 3
Returns: false (No cycle)
```

---

## 9. MERGE SORT - Candidate Sorting by Score

**File:** `backend/RecruitmentSystem.java`

**Purpose:** Sort candidates by score for reports (descending order)

**Merge Sort Process:**
```
Unsorted: [John-92, Jane-85, Bob-88, Alice-80]

Divide:   [John-92, Jane-85] | [Bob-88, Alice-80]
               ↓              |           ↓
          [John-92]|[Jane-85] | [Bob-88]|[Alice-80]

Merge:    [Jane-85, John-92] | [Alice-80, Bob-88]

Final:    [John-92, Bob-88, Jane-85, Alice-80]
          (Sorted: 92 > 88 > 85 > 80)
```

**Time Complexity:**
- Best: O(n log n)
- Average: O(n log n)
- Worst: O(n log n)
- Space: O(n)

**Implementation:**
```java
public List<Candidate> sortCandidatesByScore() {
    List<Candidate> candidates = candidateList.getAll();
    mergeSort(candidates, 0, candidates.size() - 1);  // O(n log n)
    return candidates;
}

private void mergeSort(List<Candidate> arr, int left, int right) {
    if (left < right) {
        int mid = (left + right) / 2;
        
        // Divide
        mergeSort(arr, left, mid);           // Sort left half
        mergeSort(arr, mid + 1, right);      // Sort right half
        
        // Conquer
        merge(arr, left, mid, right);        // Merge sorted halves
    }
}

private void merge(List<Candidate> arr, int left, int mid, int right) {
    List<Candidate> temp = new ArrayList<>();
    int i = left, j = mid + 1;
    
    // Compare and merge (descending order)
    while (i <= mid && j <= right) {
        if (arr.get(i).score >= arr.get(j).score) {
            temp.add(arr.get(i++));
        } else {
            temp.add(arr.get(j++));
        }
    }
    
    // Add remaining elements
    while (i <= mid) temp.add(arr.get(i++));
    while (j <= right) temp.add(arr.get(j++));
    
    // Copy back to original array
    for (int k = 0; k < temp.size(); k++) {
        arr.set(left + k, temp.get(k));
    }
}
```

**Comparison with Other Sorts:**
```
Algorithm    | Best      | Average   | Worst     | Space
─────────────┼───────────┼───────────┼───────────┼─────────
Quick Sort   | O(n log n)| O(n log n)| O(n²)     | O(log n)
Merge Sort   | O(n log n)| O(n log n)| O(n log n)| O(n)
Heap Sort    | O(n log n)| O(n log n)| O(n log n)| O(1)
Bubble Sort  | O(n)      | O(n²)     | O(n²)     | O(1)
```

---

## 10. REST API - Backend Server Communication

**File:** `backend/RecruitmentAPIServer.java`

**Purpose:** HTTP endpoint for frontend-backend communication

**API Architecture:**
```
Frontend (HTML/CSS/JS)
        ↓↑
   [JSON Data]
        ↓↑
REST API Server (Port 8080)
        ↓↑
RecruitmentSystem (DSA Logic)
        ↓↑
In-Memory Data Structures
```

**Request-Response Flow:**
```
Frontend:
fetch('/api/candidates/5')
        ↓
GET /api/candidates/5
        ↓
Backend:
HashMap lookup: candidateMap.get(5)  O(1)
        ↓
JSON Response:
{
  "success": true,
  "data": {
    "id": 5,
    "name": "John Doe",
    "score": 92,
    ...
  }
}
```

**CORS Enabled:**
```java
exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
exchange.getResponseHeaders().set("Access-Control-Allow-Methods", 
    "GET, POST, PUT, DELETE, OPTIONS");
```

---

## Summary Table: DSA Usage in Features

| Feature | Data Structure | Algorithm | Time | Space |
|---------|---|---|---|---|
| Store Candidates | Linked List | Linear insertion | O(1) | O(n) |
| Fast Lookup | HashMap | Hash function | O(1)* | O(n) |
| Search by Skill | HashMap + Set | Hash + Set lookup | O(k) | O(n) |
| Process Applications | Queue | FIFO | O(1) | O(n) |
| Shortlist Top N | Priority Queue | Heapify | O(log n) | O(n) |
| Undo Interview | Stack | LIFO | O(1) | O(n) |
| Recruiter Hierarchy | Tree | DFS Traversal | O(n) | O(h) |
| Dependency Check | Graph | DFS | O(V+E) | O(V+E) |
| Sort by Score | Merge Sort | Divide & Conquer | O(n log n) | O(n) |

*O(1) average case, can be O(n) worst case with hash collisions

---

## Learning Outcomes

By implementing this system, you've learned:

✓ **Data Structures:**
- Linked List for ordered storage
- HashMap for hash-based indexing
- Queue for FIFO processing
- Stack for LIFO undo functionality
- Tree for hierarchical data
- Graph for dependency modeling
- Priority Queue for ranked access

✓ **Algorithms:**
- Linear search through linked list
- Merge sort for efficient sorting
- DFS for cycle detection
- Hash functions for fast lookup
- Heapify for priority queue operations

✓ **System Design:**
- Client-server architecture
- REST API design
- In-memory data management
- JSON communication protocol
- CORS handling for web APIs

---

## Complexity Analysis Summary

**Space Complexity:** O(n) - All candidates, applications, jobs
**Overall Time for Common Operations:**
- Add candidate: O(1)
- Search by ID: O(1)
- Search by skill: O(k)
- Shortlist top K: O(k log n)
- Sort all: O(n log n)
- Undo interview: O(1)
- Generate report: O(n log n)

**Optimizations:**
1. Dual storage (Linked List + HashMap) for flexibility
2. Skill index (HashMap + Set) for fast skill searches
3. Priority Queue for ranked access without sorting
4. Stack for O(1) undo operations

---

This comprehensive mapping shows how real-world systems use DSA concepts for efficient and scalable solutions!
