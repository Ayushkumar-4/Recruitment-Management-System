// API Configuration
const API_BASE_URL = '/api';

// API Helper function
async function apiCall(endpoint, method = 'GET', data = null) {
    const options = {
        method: method,
        headers: {
            'Content-Type': 'application/json',
            'Access-Control-Allow-Origin': '*'
        }
    };

    if (data) {
        options.body = JSON.stringify(data);
    }

    try {
        const response = await fetch(`${API_BASE_URL}${endpoint}`, options);
        const result = await response.json();
        
        if (!result.success) {
            console.error('API Error:', result.error);
            showNotification('Error: ' + (result.error || 'Unknown error'), 'error');
        }
        return result;
    } catch (error) {
        console.error('Fetch Error:', error);
        showNotification('Connection Error: Make sure the backend server is running on localhost:8081', 'error');
        return { success: false, error: error.message };
    }
}

// Notification function
function showNotification(message, type = 'success') {
    // Create a simple alert for now (can be enhanced with a toast notification)
    console.log(`[${type.toUpperCase()}] ${message}`);
    // Optional: Show an alert
    if (type === 'error') {
        alert(message);
    }
}

// API Functions

// CANDIDATES API
async function getAllCandidates() {
    const result = await apiCall('/candidates');
    return result.success ? result.data : [];
}

async function getCandidateById(id) {
    const result = await apiCall(`/candidates/${id}`);
    return result.success ? result.data : null;
}

async function addNewCandidate(name, skills, experience, score) {
    const data = {
        name: name,
        skills: skills,
        experience: parseInt(experience),
        score: parseInt(score)
    };
    return await apiCall('/candidates', 'POST', data);
}

async function searchCandidatesBySkill(skill) {
    const result = await apiCall(`/search?skill=${encodeURIComponent(skill)}`);
    return result.success ? result.data : [];
}

// JOBS API
async function getAllJobs() {
    const result = await apiCall('/jobs');
    return result.success ? result.data : [];
}

async function getJobById(id) {
    const result = await apiCall(`/jobs/${id}`);
    return result.success ? result.data : null;
}

async function addNewJob(title, requiredSkills, minExperience, numberOfPositions) {
    const data = {
        title: title,
        requiredSkills: requiredSkills,
        minExperience: parseInt(minExperience),
        numberOfPositions: parseInt(numberOfPositions)
    };
    return await apiCall('/jobs', 'POST', data);
}

// APPLICATIONS API
async function getAllApplications() {
    const result = await apiCall('/applications');
    return result.success ? result.data : [];
}

async function createNewApplication(candidateId, jobId) {
    const data = {
        candidateId: parseInt(candidateId),
        jobId: parseInt(jobId)
    };
    return await apiCall('/applications', 'POST', data);
}

// SHORTLIST API
async function getShortlist(count = 10) {
    const result = await apiCall(`/shortlist?count=${count}`);
    return result.success ? result.data : [];
}

async function addCandidateToShortlist(candidateId) {
    const data = {
        candidateId: parseInt(candidateId)
    };
    return await apiCall('/shortlist', 'POST', data);
}

// INTERVIEW API
async function undoLastInterview() {
    return await apiCall('/interview/undo', 'POST');
}

// STATISTICS API
async function getSystemStatistics() {
    const result = await apiCall('/statistics');
    return result.success ? result.data : {};
}

// HIERARCHY API
async function getRecruiterHierarchy() {
    const result = await apiCall('/recruiter-hierarchy');
    return result.success ? result.data : [];
}
