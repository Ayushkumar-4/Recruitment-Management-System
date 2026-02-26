import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class RecruitmentAPIServer {
    private RecruitmentSystem system;
    private HttpServer server;

    public RecruitmentAPIServer(int port) throws IOException {
        this.system = new RecruitmentSystem();
        this.server = HttpServer.create(new InetSocketAddress(port), 0);
        setupRoutes();
    }

    private void setupRoutes() {
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                addCORSHeaders(exchange);
                
                if (exchange.getRequestMethod().equals("OPTIONS")) {
                    exchange.sendResponseHeaders(200, 0);
                    exchange.close();
                    return;
                }
                
                String path = exchange.getRequestURI().getPath();
                String method = exchange.getRequestMethod();
                
                try {
                    // API Routes
                    if (path.equals("/api/candidates") && method.equals("GET")) {
                        handleGetAllCandidates(exchange);
                    } else if (path.equals("/api/candidates") && method.equals("POST")) {
                        handleAddCandidate(exchange);
                    } else if (path.startsWith("/api/candidates/") && method.equals("GET")) {
                        int id = Integer.parseInt(path.substring(15));
                        handleGetCandidate(exchange, id);
                    } else if (path.equals("/api/jobs") && method.equals("GET")) {
                        handleGetAllJobs(exchange);
                    } else if (path.equals("/api/jobs") && method.equals("POST")) {
                        handleAddJob(exchange);
                    } else if (path.startsWith("/api/jobs/") && method.equals("GET")) {
                        int id = Integer.parseInt(path.substring(10));
                        handleGetJob(exchange, id);
                    } else if (path.equals("/api/applications") && method.equals("GET")) {
                        handleGetAllApplications(exchange);
                    } else if (path.equals("/api/applications") && method.equals("POST")) {
                        handleCreateApplication(exchange);
                    } else if (path.equals("/api/shortlist") && method.equals("GET")) {
                        handleGetShortlist(exchange);
                    } else if (path.equals("/api/shortlist") && method.equals("POST")) {
                        handleAddToShortlist(exchange);
                    } else if (path.equals("/api/interview/undo") && method.equals("POST")) {
                        handleUndoInterview(exchange);
                    } else if (path.equals("/api/search") && method.equals("GET")) {
                        handleSearch(exchange);
                    } else if (path.equals("/api/statistics") && method.equals("GET")) {
                        handleGetStatistics(exchange);
                    } else if (path.equals("/api/recruiter-hierarchy") && method.equals("GET")) {
                        handleGetRecruiterHierarchy(exchange);
                    } else {
                        // Static File Serving (Frontend)
                        handleStaticFile(exchange, path);
                    }
                } catch (Exception e) {
                    sendError(exchange, 500, e.getMessage());
                }
            }
        });
    }

    private void handleStaticFile(HttpExchange exchange, String path) throws IOException {
        // Default to index.html for root
        if (path.equals("/")) {
            path = "/index.html";
        }
        
        // Build file path relative to frontend directory
        String filePath = "..\\frontend" + path.replace("/", "\\");
        File file = new File(filePath);
        
        if (file.exists() && file.isFile()) {
            // Determine content type
            String contentType = "text/html";
            if (path.endsWith(".css")) contentType = "text/css";
            else if (path.endsWith(".js")) contentType = "application/javascript";
            else if (path.endsWith(".json")) contentType = "application/json";
            else if (path.endsWith(".png")) contentType = "image/png";
            else if (path.endsWith(".jpg") || path.endsWith(".jpeg")) contentType = "image/jpeg";
            else if (path.endsWith(".gif")) contentType = "image/gif";
            
            byte[] content = readFile(file);
            exchange.getResponseHeaders().set("Content-Type", contentType);
            exchange.sendResponseHeaders(200, content.length);
            exchange.getResponseBody().write(content);
            exchange.close();
        } else {
            sendError(exchange, 404, "File not found: " + path);
        }
    }

    private byte[] readFile(File file) throws IOException {
        byte[] data = new byte[(int) file.length()];
        try (FileInputStream fis = new FileInputStream(file)) {
            fis.read(data);
        }
        return data;
    }

    private void addCORSHeaders(HttpExchange exchange) {
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
        exchange.getResponseHeaders().set("Content-Type", "application/json");
    }

    private void handleGetAllCandidates(HttpExchange exchange) throws IOException {
        List<Candidate> candidates = system.getAllCandidates();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < candidates.size(); i++) {
            json.append(mapToJson(candidates.get(i).toMap()));
            if (i < candidates.size() - 1) json.append(",");
        }
        json.append("]");
        String response = "{\"success\":true,\"data\":" + json.toString() + "}";
        sendResponse(exchange, 200, response);
    }

    private void handleAddCandidate(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        Map<String, String> json = simpleJsonParse(body);
        
        String name = json.get("name");
        String[] skills = parseArrayFromJson(body, "skills");
        int experience = Integer.parseInt(json.get("experience"));
        int score = Integer.parseInt(json.get("score"));
        
        int id = system.addCandidate(name, skills, experience, score);
        
        String response = "{\"success\":true,\"candidateId\":" + id + ",\"message\":\"Candidate added successfully\"}";
        sendResponse(exchange, 201, response);
    }

    private void handleGetCandidate(HttpExchange exchange, int id) throws IOException {
        Candidate candidate = system.getCandidateById(id);
        if (candidate == null) {
            sendError(exchange, 404, "Candidate not found");
        } else {
            String response = "{\"success\":true,\"data\":" + mapToJson(candidate.toMap()) + "}";
            sendResponse(exchange, 200, response);
        }
    }

    private void handleGetAllJobs(HttpExchange exchange) throws IOException {
        List<Job> jobs = system.getAllJobs();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < jobs.size(); i++) {
            json.append(mapToJson(jobs.get(i).toMap()));
            if (i < jobs.size() - 1) json.append(",");
        }
        json.append("]");
        String response = "{\"success\":true,\"data\":" + json.toString() + "}";
        sendResponse(exchange, 200, response);
    }

    private void handleAddJob(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        Map<String, String> json = simpleJsonParse(body);
        
        String title = json.get("title");
        String[] skills = parseArrayFromJson(body, "requiredSkills");
        int minExperience = Integer.parseInt(json.get("minExperience"));
        int numberOfPositions = Integer.parseInt(json.get("numberOfPositions"));
        
        int id = system.addJob(title, skills, minExperience, numberOfPositions);
        
        String response = "{\"success\":true,\"jobId\":" + id + ",\"message\":\"Job added successfully\"}";
        sendResponse(exchange, 201, response);
    }

    private void handleGetJob(HttpExchange exchange, int id) throws IOException {
        Job job = system.getJobById(id);
        if (job == null) {
            sendError(exchange, 404, "Job not found");
        } else {
            String response = "{\"success\":true,\"data\":" + mapToJson(job.toMap()) + "}";
            sendResponse(exchange, 200, response);
        }
    }

    private void handleGetAllApplications(HttpExchange exchange) throws IOException {
        List<Application> applications = system.getAllApplications();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < applications.size(); i++) {
            json.append(mapToJson(applications.get(i).toMap()));
            if (i < applications.size() - 1) json.append(",");
        }
        json.append("]");
        String response = "{\"success\":true,\"data\":" + json.toString() + "}";
        sendResponse(exchange, 200, response);
    }

    private void handleCreateApplication(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        Map<String, String> json = simpleJsonParse(body);
        
        int candidateId = Integer.parseInt(json.get("candidateId"));
        int jobId = Integer.parseInt(json.get("jobId"));
        
        int id = system.createApplication(candidateId, jobId);
        
        String response = "{\"success\":true,\"applicationId\":" + id + ",\"message\":\"Application created successfully\"}";
        sendResponse(exchange, 201, response);
    }

    private void handleGetShortlist(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        int count = 10;
        if (query != null && query.startsWith("count=")) {
            count = Integer.parseInt(query.substring(6));
        }
        
        List<Candidate> topCandidates = system.getTopCandidates(count);
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < topCandidates.size(); i++) {
            json.append(mapToJson(topCandidates.get(i).toMap()));
            if (i < topCandidates.size() - 1) json.append(",");
        }
        json.append("]");
        String response = "{\"success\":true,\"data\":" + json.toString() + "}";
        sendResponse(exchange, 200, response);
    }

    private void handleAddToShortlist(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        Map<String, String> json = simpleJsonParse(body);
        
        int candidateId = Integer.parseInt(json.get("candidateId"));
        system.addToShortlist(candidateId);
        
        String response = "{\"success\":true,\"message\":\"Added to shortlist\"}";
        sendResponse(exchange, 200, response);
    }

    private void handleUndoInterview(HttpExchange exchange) throws IOException {
        Application app = system.undoInterview();
        String response;
        if (app != null) {
            response = "{\"success\":true,\"message\":\"Interview undone\",\"data\":" + mapToJson(app.toMap()) + "}";
        } else {
            response = "{\"success\":false,\"message\":\"No interview to undo\"}";
        }
        sendResponse(exchange, 200, response);
    }

    private void handleSearch(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        String response;
        
        if (query != null && query.startsWith("skill=")) {
            String skill = java.net.URLDecoder.decode(query.substring(6), StandardCharsets.UTF_8);
            List<Candidate> results = system.searchCandidatesBySkill(skill);
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < results.size(); i++) {
                json.append(mapToJson(results.get(i).toMap()));
                if (i < results.size() - 1) json.append(",");
            }
            json.append("]");
            response = "{\"success\":true,\"data\":" + json.toString() + "}";
        } else {
            response = "{\"success\":false,\"message\":\"Invalid search parameters\"}";
        }
        sendResponse(exchange, 200, response);
    }

    private void handleGetStatistics(HttpExchange exchange) throws IOException {
        Map<String, Object> stats = system.getStatistics();
        String response = "{\"success\":true,\"data\":" + mapToJson(stats) + "}";
        sendResponse(exchange, 200, response);
    }

    private void handleGetRecruiterHierarchy(HttpExchange exchange) throws IOException {
        List<String> hierarchy = system.getRecruiterHierarchy();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < hierarchy.size(); i++) {
            json.append("\"").append(hierarchy.get(i).replace("\"", "\\\"")).append("\"");
            if (i < hierarchy.size() - 1) json.append(",");
        }
        json.append("]");
        String response = "{\"success\":true,\"data\":" + json.toString() + "}";
        sendResponse(exchange, 200, response);
    }

    private String readBody(HttpExchange exchange) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8));
        StringBuilder body = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            body.append(line);
        }
        return body.toString();
    }

    private void sendResponse(HttpExchange exchange, int status, String response) throws IOException {
        addCORSHeaders(exchange);
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private void sendError(HttpExchange exchange, int status, String message) throws IOException {
        String response = "{\"success\":false,\"error\":\"" + message.replace("\"", "\\\"") + "\"}";
        sendResponse(exchange, status, response);
    }

    private String mapToJson(Map<String, Object> map) {
        StringBuilder json = new StringBuilder("{");
        Object[] keys = map.keySet().toArray();
        for (int i = 0; i < keys.length; i++) {
            String key = (String) keys[i];
            Object value = map.get(key);
            json.append("\"").append(key).append("\":");
            if (value instanceof String) {
                json.append("\"").append(((String)value).replace("\"", "\\\"")).append("\"");
            } else if (value instanceof Number) {
                json.append(value);
            } else {
                json.append("\"").append(value.toString().replace("\"", "\\\"")).append("\"");
            }
            if (i < keys.length - 1) json.append(",");
        }
        json.append("}");
        return json.toString();
    }

    private Map<String, String> simpleJsonParse(String jsonString) {
        Map<String, String> map = new HashMap<>();
        jsonString = jsonString.trim();
        if (jsonString.startsWith("{") && jsonString.endsWith("}")) {
            jsonString = jsonString.substring(1, jsonString.length() - 1);
            String[] parts = jsonString.split(",");
            for (String part : parts) {
                int colonIndex = part.indexOf(":");
                if (colonIndex > 0) {
                    String key = part.substring(0, colonIndex).trim().replace("\"", "");
                    String value = part.substring(colonIndex + 1).trim();
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        map.put(key, value.substring(1, value.length() - 1));
                    } else {
                        map.put(key, value);
                    }
                }
            }
        }
        return map;
    }

    private String[] parseArrayFromJson(String json, String key) {
        String pattern = "\"" + key + "\":\\[([^\\]]+)\\]";
        java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            String arrayContent = m.group(1);
            String[] items = arrayContent.split(",");
            for (int i = 0; i < items.length; i++) {
                items[i] = items[i].trim().replace("\"", "");
            }
            return items;
        }
        return new String[0];
    }

    public void start() {
        server.setExecutor(null);
        server.start();
        System.out.println("Recruitment API Server started on http://localhost:8080");
    }

    public static void main(String[] args) throws IOException {
        RecruitmentAPIServer apiServer = new RecruitmentAPIServer(8081);
        apiServer.start();
        
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Server shutting down...");
        }));
    }
}
