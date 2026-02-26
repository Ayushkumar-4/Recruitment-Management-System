import java.util.*;

// Linked List implementation for candidate storage
public class CandidateLinkedList {
    private Candidate head;
    private int size;

    public CandidateLinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Add candidate at the beginning
    public void add(Candidate candidate) {
        candidate.next = head;
        head = candidate;
        size++;
    }

    // Get all candidates in order
    public List<Candidate> getAll() {
        List<Candidate> list = new ArrayList<>();
        Candidate current = head;
        while (current != null) {
            list.add(current);
            current = current.next;
        }
        return list;
    }

    // Search by candidate ID (sequential search)
    public Candidate searchById(int id) {
        Candidate current = head;
        while (current != null) {
            if (current.id == id) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // Get candidate by ID
    public Candidate getById(int id) {
        return searchById(id);
    }

    public int getSize() {
        return size;
    }

    public void display() {
        Candidate current = head;
        while (current != null) {
            System.out.println(current.id + " - " + current.name + " - Score: " + current.score);
            current = current.next;
        }
    }
}
