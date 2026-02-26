import java.util.*;

public class Job {
    public int id;
    public String title;
    public String[] requiredSkills;
    public int minExperience;
    public int numberOfPositions;
    public String status;
    public Date createdDate;

    public Job(int id, String title, String[] requiredSkills, int minExperience, int numberOfPositions) {
        this.id = id;
        this.title = title;
        this.requiredSkills = requiredSkills;
        this.minExperience = minExperience;
        this.numberOfPositions = numberOfPositions;
        this.status = "Open";
        this.createdDate = new Date();
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("title", title);
        map.put("requiredSkills", Arrays.toString(requiredSkills));
        map.put("minExperience", minExperience);
        map.put("numberOfPositions", numberOfPositions);
        map.put("status", status);
        return map;
    }
}
