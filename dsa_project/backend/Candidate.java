import java.util.*;

// Candidate node for Linked List
public class Candidate {
    public int id;
    public String name;
    public String[] skills;
    public int experience;
    public int score;
    public String status;
    public Candidate next;

    public Candidate(int id, String name, String[] skills, int experience, int score) {
        this.id = id;
        this.name = name;
        this.skills = skills;
        this.experience = experience;
        this.score = score;
        this.status = "Profile";
        this.next = null;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("name", name);
        map.put("skills", Arrays.toString(skills));
        map.put("experience", experience);
        map.put("score", score);
        map.put("status", status);
        return map;
    }
}
