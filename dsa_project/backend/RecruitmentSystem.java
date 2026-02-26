import java.util.*;

public class RecruitmentSystem {
    // LINKED LIST: Candidate storage
    private CandidateLinkedList candidateList;
    
    // HASHMAP: Fast search by candidate ID
    private HashMap<Integer, Candidate> candidateMap;
    
    // HASHMAP: Job storage with fast lookup
    private HashMap<Integer, Job> jobMap;
    
    // QUEUE: Application flow tracking
    private Queue<Application> applicationQueue;
    
    // PRIORITY QUEUE: Shortlisting by score (max heap)
    private PriorityQueue<Candidate> shortlistHeap;
    
    // STACK: Interview undo operations
    private Stack<Application> interviewStack;
    
    // SET: Skills matching
    private HashMap<String, Set<Integer>> skillToCandidatesMap;
    
    // TREE: Recruiter hierarchy
    private TreeNode recruiterRoot;
    
    // GRAPH: Dependency detection using adjacency list
    private HashMap<Integer, List<Integer>> dependencyGraph;
    
    // Counter for IDs
    private int candidateIdCounter = 1;
    private int jobIdCounter = 1;
    private int applicationIdCounter = 1;

    public RecruitmentSystem() {
        this.candidateList = new CandidateLinkedList();
        this.candidateMap = new HashMap<>();
        this.jobMap = new HashMap<>();
        this.applicationQueue = new LinkedList<>();
        this.shortlistHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.score, a.score));
        this.interviewStack = new Stack<>();
        this.skillToCandidatesMap = new HashMap<>();
        this.dependencyGraph = new HashMap<>();
        initializeRecruiterTree();
    }

    // ===== CANDIDATE MANAGEMENT (Linked List + HashMap) =====
    public int addCandidate(String name, String[] skills, int experience, int score) {
        int id = candidateIdCounter++;
        Candidate candidate = new Candidate(id, name, skills, experience, score);
        
        // Add to linked list
        candidateList.add(candidate);
        
        // Add to HashMap for fast search
        candidateMap.put(id, candidate);
        
        // Add to skill map for skill-based search
        for (String skill : skills) {
            skillToCandidatesMap.putIfAbsent(skill, new HashSet<>());
            skillToCandidatesMap.get(skill).add(id);
        }
        
        return id;
    }

    public Candidate getCandidateById(int id) {
        return candidateMap.get(id);
    }

    public List<Candidate> getAllCandidates() {
        return candidateList.getAll();
    }

    public List<Candidate> searchCandidatesBySkill(String skill) {
        List<Candidate> result = new ArrayList<>();
        Set<Integer> candidateIds = skillToCandidatesMap.getOrDefault(skill, new HashSet<>());
        for (int id : candidateIds) {
            result.add(candidateMap.get(id));
        }
        return result;
    }

    // ===== JOB MANAGEMENT (HashMap) =====
    public int addJob(String title, String[] requiredSkills, int minExperience, int numberOfPositions) {
        int id = jobIdCounter++;
        Job job = new Job(id, title, requiredSkills, minExperience, numberOfPositions);
        jobMap.put(id, job);
        dependencyGraph.putIfAbsent(id, new ArrayList<>());
        return id;
    }

    public Job getJobById(int id) {
        return jobMap.get(id);
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobMap.values());
    }

    // ===== APPLICATION MANAGEMENT (Queue) =====
    public int createApplication(int candidateId, int jobId) {
        int id = applicationIdCounter++;
        Application app = new Application(id, candidateId, jobId);
        applicationQueue.add(app);
        return id;
    }

    public Application getNextApplication() {
        return applicationQueue.peek();
    }

    public Application processNextApplication() {
        return applicationQueue.poll();
    }

    public List<Application> getAllApplications() {
        return new ArrayList<>(applicationQueue);
    }

    // ===== SHORTLISTING (Priority Queue / Max Heap) =====
    public void addToShortlist(int candidateId) {
        Candidate candidate = candidateMap.get(candidateId);
        if (candidate != null) {
            shortlistHeap.add(candidate);
        }
    }

    public List<Candidate> getTopCandidates(int count) {
        List<Candidate> topCandidates = new ArrayList<>();
        PriorityQueue<Candidate> tempHeap = new PriorityQueue<>(shortlistHeap);
        
        int counter = 0;
        while (!tempHeap.isEmpty() && counter < count) {
            topCandidates.add(tempHeap.poll());
            counter++;
        }
        return topCandidates;
    }

    // ===== INTERVIEW SCHEDULER (Stack for Undo) =====
    public void scheduleInterview(int applicationId, Date interviewDate) {
        for (Application app : applicationQueue) {
            if (app.id == applicationId) {
                app.status = "Interview Scheduled";
                app.scheduledInterviewDate = interviewDate;
                interviewStack.push(app);
                break;
            }
        }
    }

    public Application undoInterview() {
        if (!interviewStack.isEmpty()) {
            Application app = interviewStack.pop();
            app.status = "Applied";
            app.scheduledInterviewDate = null;
            return app;
        }
        return null;
    }

    // ===== SORTING (Merge Sort for candidates by score) =====
    public List<Candidate> sortCandidatesByScore() {
        List<Candidate> candidates = candidateList.getAll();
        mergeSort(candidates, 0, candidates.size() - 1);
        return candidates;
    }

    private void mergeSort(List<Candidate> arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private void merge(List<Candidate> arr, int left, int mid, int right) {
        List<Candidate> temp = new ArrayList<>();
        int i = left, j = mid + 1;
        
        while (i <= mid && j <= right) {
            if (arr.get(i).score >= arr.get(j).score) {
                temp.add(arr.get(i++));
            } else {
                temp.add(arr.get(j++));
            }
        }
        
        while (i <= mid) temp.add(arr.get(i++));
        while (j <= right) temp.add(arr.get(j++));
        
        for (int k = 0; k < temp.size(); k++) {
            arr.set(left + k, temp.get(k));
        }
    }

    // ===== RECRUITER HIERARCHY (Tree) =====
    private void initializeRecruiterTree() {
        recruiterRoot = new TreeNode(0, "CEO");
        recruiterRoot.addChild(new TreeNode(1, "Hiring Manager"));
        recruiterRoot.addChild(new TreeNode(2, "Team Lead"));
    }

    public List<String> getRecruiterHierarchy() {
        List<String> hierarchy = new ArrayList<>();
        displayTree(recruiterRoot, 0, hierarchy);
        return hierarchy;
    }

    private void displayTree(TreeNode node, int level, List<String> hierarchy) {
        hierarchy.add("  ".repeat(level) + node.name);
        for (TreeNode child : node.children) {
            displayTree(child, level + 1, hierarchy);
        }
    }

    // ===== DEPENDENCY DETECTION (Graph + DFS) =====
    public void addJobDependency(int jobId1, int jobId2) {
        dependencyGraph.get(jobId1).add(jobId2);
    }

    public boolean hasCyclicDependency() {
        for (int jobId : dependencyGraph.keySet()) {
            if (hasCycle(jobId, new HashSet<>(), new HashSet<>())) {
                return true;
            }
        }
        return false;
    }

    private boolean hasCycle(int node, Set<Integer> visited, Set<Integer> recStack) {
        visited.add(node);
        recStack.add(node);
        
        for (int neighbor : dependencyGraph.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                if (hasCycle(neighbor, visited, recStack)) {
                    return true;
                }
            } else if (recStack.contains(neighbor)) {
                return true;
            }
        }
        
        recStack.remove(node);
        return false;
    }

    // ===== STATISTICS =====
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCandidates", candidateList.getSize());
        stats.put("totalJobs", jobMap.size());
        stats.put("totalApplications", applicationQueue.size());
        stats.put("shortlistedCandidates", shortlistHeap.size());
        return stats;
    }

    public void displaySystem() {
        System.out.println("=== Recruitment System ===");
        System.out.println("Candidates:");
        candidateList.display();
    }
}

// TreeNode for recruiter hierarchy
class TreeNode {
    int id;
    String name;
    List<TreeNode> children;

    TreeNode(int id, String name) {
        this.id = id;
        this.name = name;
        this.children = new ArrayList<>();
    }

    void addChild(TreeNode child) {
        this.children.add(child);
    }
}
