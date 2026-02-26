import java.util.*;

public class Application {
    public int id;
    public int candidateId;
    public int jobId;
    public String status;
    public Date appliedDate;
    public Date scheduledInterviewDate;

    public Application(int id, int candidateId, int jobId) {
        this.id = id;
        this.candidateId = candidateId;
        this.jobId = jobId;
        this.status = "Applied";
        this.appliedDate = new Date();
        this.scheduledInterviewDate = null;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("id", id);
        map.put("candidateId", candidateId);
        map.put("jobId", jobId);
        map.put("status", status);
        map.put("appliedDate", appliedDate.toString());
        if (scheduledInterviewDate != null) {
            map.put("scheduledInterviewDate", scheduledInterviewDate.toString());
        }
        return map;
    }
}
