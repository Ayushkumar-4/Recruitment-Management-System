// PAGE MANAGEMENT
function showPage(pageName) {
    // Hide all pages
    const pages = document.querySelectorAll('.page');
    pages.forEach(page => page.classList.remove('active'));

    // Show selected page
    const selectedPage = document.getElementById(pageName);
    if (selectedPage) {
        selectedPage.classList.add('active');
    }

    // Update page title
    const titles = {
        'dashboard': 'Dashboard',
        'candidates': 'Candidate Management',
        'jobs': 'Job Management',
        'applications': 'Application Tracking',
        'shortlist': 'Shortlisting Panel',
        'reports': 'Reports & Analytics'
    };
    document.getElementById('pageTitle').textContent = titles[pageName] || 'Dashboard';

    // Load page data
    if (pageName === 'dashboard') {
        loadDashboard();
    } else if (pageName === 'candidates') {
        loadCandidates();
    } else if (pageName === 'jobs') {
        loadJobs();
    } else if (pageName === 'applications') {
        loadApplications();
    } else if (pageName === 'reports') {
        loadReports();
    }
}

// DASHBOARD LOADING
async function loadDashboard() {
    const stats = await getSystemStatistics();
    
    document.getElementById('stat-candidates').textContent = stats.totalCandidates || 0;
    document.getElementById('stat-jobs').textContent = stats.totalJobs || 0;
    document.getElementById('stat-applications').textContent = stats.totalApplications || 0;
    document.getElementById('stat-shortlisted').textContent = stats.shortlistedCandidates || 0;
}

// CANDIDATES MANAGEMENT
async function loadCandidates() {
    const candidates = await getAllCandidates();
    const tbody = document.getElementById('candidatesTable');
    tbody.innerHTML = '';

    if (candidates.length === 0) {
        tbody.innerHTML = '<tr><td colspan="7">No candidates found</td></tr>';
        return;
    }

    candidates.forEach(candidate => {
        const row = tbody.insertRow();
        row.innerHTML = `
            <td>${candidate.id}</td>
            <td>${candidate.name}</td>
            <td>${candidate.skills}</td>
            <td>${candidate.experience}</td>
            <td><strong>${candidate.score}</strong></td>
            <td><span class="badge badge-applied">${candidate.status}</span></td>
            <td>
                <button class="btn btn-info" onclick="viewCandidateDetails(${candidate.id})">View</button>
            </td>
        `;
    });
}

function toggleAddCandidateForm() {
    const form = document.getElementById('addCandidateForm');
    form.style.display = form.style.display === 'none' ? 'block' : 'none';
}

async function addCandidate(event) {
    event.preventDefault();

    const name = document.getElementById('candidateName').value.trim();
    const skillsStr = document.getElementById('candidateSkills').value.trim();
    const experience = document.getElementById('candidateExperience').value;
    const score = document.getElementById('candidateScore').value;

    if (!name || !skillsStr || !experience || !score) {
        showNotification('Please fill in all fields', 'error');
        return;
    }

    const skills = skillsStr.split(',').map(s => s.trim()).filter(s => s);

    if (skills.length === 0) {
        showNotification('Please enter at least one skill', 'error');
        return;
    }

    const result = await addNewCandidate(name, skills, experience, score);
    
    if (result.success) {
        showNotification('Candidate added successfully!', 'success');
        document.getElementById('candidateName').value = '';
        document.getElementById('candidateSkills').value = '';
        document.getElementById('candidateExperience').value = '';
        document.getElementById('candidateScore').value = '';
        toggleAddCandidateForm();
        loadCandidates();
    }
}

async function searchCandidates() {
    const candidateId = document.getElementById('candidateSearchId').value.trim();
    const skill = document.getElementById('skillSearch').value.trim();

    if (candidateId) {
        // Search by ID
        const candidate = await getCandidateById(parseInt(candidateId));
        const tbody = document.getElementById('candidatesTable');
        tbody.innerHTML = '';

        if (candidate) {
            const row = tbody.insertRow();
            row.innerHTML = `
                <td>${candidate.id}</td>
                <td>${candidate.name}</td>
                <td>${candidate.skills}</td>
                <td>${candidate.experience}</td>
                <td><strong>${candidate.score}</strong></td>
                <td><span class="badge badge-applied">${candidate.status}</span></td>
                <td><button class="btn btn-info" onclick="viewCandidateDetails(${candidate.id})">View</button></td>
            `;
        } else {
            tbody.innerHTML = '<tr><td colspan="7">No candidate found</td></tr>';
        }
    } else if (skill) {
        // Search by skill
        const candidates = await searchCandidatesBySkill(skill);
        const tbody = document.getElementById('candidatesTable');
        tbody.innerHTML = '';

        if (candidates.length === 0) {
            tbody.innerHTML = '<tr><td colspan="7">No candidates with this skill</td></tr>';
            return;
        }

        candidates.forEach(candidate => {
            const row = tbody.insertRow();
            row.innerHTML = `
                <td>${candidate.id}</td>
                <td>${candidate.name}</td>
                <td>${candidate.skills}</td>
                <td>${candidate.experience}</td>
                <td><strong>${candidate.score}</strong></td>
                <td><span class="badge badge-applied">${candidate.status}</span></td>
                <td><button class="btn btn-info" onclick="viewCandidateDetails(${candidate.id})">View</button></td>
            `;
        });
    } else {
        loadCandidates();
    }
}

function viewCandidateDetails(candidateId) {
    showNotification(`View details for candidate ${candidateId}`, 'info');
}

// JOBS MANAGEMENT
async function loadJobs() {
    const jobs = await getAllJobs();
    const tbody = document.getElementById('jobsTable');
    tbody.innerHTML = '';

    if (jobs.length === 0) {
        tbody.innerHTML = '<tr><td colspan="6">No jobs found</td></tr>';
        return;
    }

    jobs.forEach(job => {
        const row = tbody.insertRow();
        row.innerHTML = `
            <td>${job.id}</td>
            <td>${job.title}</td>
            <td>${job.requiredSkills}</td>
            <td>${job.minExperience}</td>
            <td>${job.numberOfPositions}</td>
            <td><span class="badge badge-applied">${job.status}</span></td>
        `;
    });
}

function toggleAddJobForm() {
    const form = document.getElementById('addJobForm');
    form.style.display = form.style.display === 'none' ? 'block' : 'none';
}

async function addJob(event) {
    event.preventDefault();

    const title = document.getElementById('jobTitle').value.trim();
    const skillsStr = document.getElementById('jobSkills').value.trim();
    const experience = document.getElementById('jobExperience').value;
    const positions = document.getElementById('jobPositions').value;

    if (!title || !skillsStr || !experience || !positions) {
        showNotification('Please fill in all fields', 'error');
        return;
    }

    const skills = skillsStr.split(',').map(s => s.trim()).filter(s => s);

    if (skills.length === 0) {
        showNotification('Please enter at least one required skill', 'error');
        return;
    }

    const result = await addNewJob(title, skills, experience, positions);
    
    if (result.success) {
        showNotification('Job added successfully!', 'success');
        document.getElementById('jobTitle').value = '';
        document.getElementById('jobSkills').value = '';
        document.getElementById('jobExperience').value = '';
        document.getElementById('jobPositions').value = '';
        toggleAddJobForm();
        loadJobs();
    }
}

// APPLICATIONS MANAGEMENT
async function loadApplications() {
    const applications = await getAllApplications();
    const tbody = document.getElementById('applicationsTable');
    tbody.innerHTML = '';

    if (applications.length === 0) {
        tbody.innerHTML = '<tr><td colspan="6">No applications found</td></tr>';
        return;
    }

    applications.forEach(app => {
        const row = tbody.insertRow();
        const statusBadge = `badge-${app.status.toLowerCase().replace(/\s+/g, '-')}`;
        row.innerHTML = `
            <td>${app.id}</td>
            <td>${app.candidateId}</td>
            <td>${app.jobId}</td>
            <td><span class="badge ${statusBadge}">${app.status}</span></td>
            <td>${new Date(app.appliedDate).toLocaleDateString()}</td>
            <td>${app.scheduledInterviewDate ? new Date(app.scheduledInterviewDate).toLocaleDateString() : '-'}</td>
        `;
    });
}

function toggleApplyForm() {
    const form = document.getElementById('applyForm');
    form.style.display = form.style.display === 'none' ? 'block' : 'none';
}

async function createApplication(event) {
    event.preventDefault();

    const candidateId = document.getElementById('appCandidateId').value;
    const jobId = document.getElementById('appJobId').value;

    if (!candidateId || !jobId) {
        showNotification('Please fill in all fields', 'error');
        return;
    }

    const result = await createNewApplication(candidateId, jobId);
    
    if (result.success) {
        showNotification('Application created successfully!', 'success');
        document.getElementById('appCandidateId').value = '';
        document.getElementById('appJobId').value = '';
        toggleApplyForm();
        loadApplications();
    }
}

// SHORTLIST MANAGEMENT
async function loadShortlist() {
    const shortlistedCandidates = await getShortlist(10);
    const container = document.getElementById('shortlistCards');
    container.innerHTML = '';

    if (shortlistedCandidates.length === 0) {
        container.innerHTML = '<p>No candidates shortlisted yet</p>';
        return;
    }

    shortlistedCandidates.forEach((candidate, index) => {
        const card = document.createElement('div');
        card.className = 'candidate-card';
        card.innerHTML = `
            <h4>#${index + 1} - ${candidate.name}</h4>
            <div class="info">
                <p><strong>ID:</strong> ${candidate.id}</p>
                <p><strong>Skills:</strong> ${candidate.skills}</p>
                <p><strong>Experience:</strong> ${candidate.experience} years</p>
                <p><strong>Status:</strong> ${candidate.status}</p>
            </div>
            <div class="score">
                <div class="score-label">SCORE</div>
                <div class="score-value">${candidate.score}</div>
            </div>
        `;
        container.appendChild(card);
    });
}

function toggleShortlistForm() {
    const form = document.getElementById('shortlistForm');
    form.style.display = form.style.display === 'none' ? 'block' : 'none';
}

async function addToShortlist(event) {
    event.preventDefault();

    const candidateId = document.getElementById('shortlistCandidateId').value;

    if (!candidateId) {
        showNotification('Please enter a candidate ID', 'error');
        return;
    }

    const result = await addCandidateToShortlist(candidateId);
    
    if (result.success) {
        showNotification('Candidate added to shortlist!', 'success');
        document.getElementById('shortlistCandidateId').value = '';
        toggleShortlistForm();
        loadShortlist();
    }
}

// REPORTS
async function generateSortedReport() {
    const candidates = await getAllCandidates();
    
    // Merge sort implementation (simulated - backend does this)
    candidates.sort((a, b) => b.score - a.score);
    
    let html = '<table class="table"><thead><tr><th>Rank</th><th>Name</th><th>Score</th><th>Experience</th></tr></thead><tbody>';
    
    candidates.forEach((candidate, index) => {
        html += `<tr><td>${index + 1}</td><td>${candidate.name}</td><td>${candidate.score}</td><td>${candidate.experience}</td></tr>`;
    });
    
    html += '</tbody></table>';
    document.getElementById('sortedReport').innerHTML = html;
}

async function generateHierarchyReport() {
    const hierarchy = await getRecruiterHierarchy();
    let html = '<pre class="hierarchy">';
    hierarchy.forEach(line => {
        html += line + '\n';
    });
    html += '</pre>';
    document.getElementById('hierarchyReport').innerHTML = html;
}

async function generateStatisticsReport() {
    const stats = await getSystemStatistics();
    let html = '<ul>';
    for (const [key, value] of Object.entries(stats)) {
        html += `<li><strong>${key}:</strong> ${value}</li>`;
    }
    html += '</ul>';
    document.getElementById('statisticsReport').innerHTML = html;
}

function loadReports() {
    // Reports will load when buttons are clicked
}

// INITIAL LOAD
document.addEventListener('DOMContentLoaded', () => {
    showPage('dashboard');
});
