# Quick Reference Card

## 🎯 Start Here (Copy-Paste Commands)

### Windows:
```bash
cd c:\Users\91934\OneDrive\Desktop\DSA_proj\backend
javac *.java
java RecruitmentAPIServer
```

In a NEW command prompt:
```bash
cd c:\Users\91934\OneDrive\Desktop\DSA_proj\frontend
python -m http.server 8000
```

Then open: **http://localhost:8000**

### Mac/Linux:
```bash
cd ~/DSA_proj/backend
javac *.java
java RecruitmentAPIServer &
cd ../frontend
python3 -m http.server 8000
```

Then open: **http://localhost:8000**

---

## 📚 Documentation Map

| File | Content | Read Time |
|------|---------|-----------|
| **QUICKSTART.md** | Get running in 5 minutes | 5 min |
| **README.md** | Complete overview | 10 min |
| **PROJECT_SUMMARY.md** | What's built & why | 10 min |
| **DSA_IMPLEMENTATION_GUIDE.md** | Each DSA explained with diagrams | 30 min |
| **ARCHITECTURE.md** | System design & data flow | 20 min |
| **INDEX.md** | Full navigation guide | 10 min |

**Recommended Order:** QUICKSTART → README → DSA_IMPLEMENTATION_GUIDE

---

## 🎓 The 9 DSA Explained Simply

### 1. **Linked List** (Candidates)
- Sequential list of candidates
- Add: O(1) | Search: O(n)
- Used for: Storing in order, traversal

### 2. **HashMap** (Fast Lookup)
- Dictionary of ID → Candidate
- Look up by ID: O(1) instantly
- Used for: Quick candidate access

### 3. **HashMap + Set** (Skills)
- Dictionary of Skill → {Candidate IDs}
- Look up "Java" → gets all candidates with Java
- Used for: Skill-based search O(1)

### 4. **Queue** (Applications)
- First In, First Out
- Process applications in order received
- Used for: FIFO application flow

### 5. **Priority Queue** (Shortlist Heap)
- Automatically sorts by score
- Top candidate always O(1) access
- Used for: Ranking candidates by score

### 6. **Stack** (Interview Undo)
- Last In, First Out
- Undo operations perfectly
- Used for: Reversible interview scheduling

### 7. **Tree** (Hierarchy)
- CEO → Managers → Employees
- Represents organization
- Used for: Recruiter structure

### 8. **Graph + DFS** (Dependencies)
- Job A depends on Job B
- Detect circular dependencies
- Used for: Prevent impossible scenarios

### 9. **Merge Sort** (Sorting)
- Sort candidates by score
- Guaranteed O(n log n)
- Used for: Generate sorted reports

---

## 🔌 API Quick Reference

### Add Candidate
```bash
POST http://localhost:8080/api/candidates
Body: {
  "name": "John Doe",
  "skills": ["Java", "Python"],
  "experience": 5,
  "score": 92
}
```

### Search Candidates  
```bash
GET http://localhost:8080/api/search?skill=Java
```

### Get Top Candidates
```bash
GET http://localhost:8080/api/shortlist?count=10
```

### Add to Shortlist
```bash
POST http://localhost:8080/api/shortlist
Body: { "candidateId": 5 }
```

### Get All Candidates
```bash
GET http://localhost:8080/api/candidates
```

---

## 💻 File Locations

```
Frontend:  c:\Users\91934\OneDrive\Desktop\DSA_proj\frontend\
  - index.html (main page)
  - css/style.css (styling)
  - js/api.js (backend calls)
  - js/app.js (page logic)

Backend:   c:\Users\91934\OneDrive\Desktop\DSA_proj\backend\
  - RecruitmentSystem.java (core DSA)
  - RecruitmentAPIServer.java (REST server)
  - *.java (models and structures)
```

---

## ⏱️ Time Complexity Cheat Sheet

| Operation | Complexity | Example Time |
|-----------|-----------|--------------|
| Add candidate | O(1) | < 1ms |
| Find by ID | O(1) | < 1ms |
| Find by skill | O(k) | < 10ms |
| Add to shortlist | O(log n) | < 5ms |
| Get top 10 | O(10 log n) | < 10ms |
| Undo interview | O(1) | < 1ms |
| Sort all (report) | O(n log n) | < 100ms |
| View hierarchy | O(n) | < 5ms |

---

## 🧪 Quick Test Steps

1. **Add 3 Candidates**
   - Go to Candidates page
   - Click "Add Candidate"
   - Fill in details
   - See confirmation

2. **Create 2 Jobs**
   - Go to Jobs page
   - Add 2 job openings
   - See them listed

3. **Create Application**
   - Go to Applications
   - Link candidate to job
   - See status "Applied"

4. **Shortlist Candidate**
   - Go to Shortlist
   - Add candidate ID
   - See ranked display

5. **Generate Report**
   - Go to Reports
   - Click "Generate Report"
   - See candidates sorted by score (Merge Sort!)

---

## 🚨 Troubleshooting

| Problem | Solution |
|---------|----------|
| "Connection refused" | Start backend first: `java RecruitmentAPIServer` |
| Port 8080 in use | Kill process or use different port |
| Java not found | Install Java 8+: java.com |
| No styles | Clear browser cache (Ctrl+Shift+Delete) |
| Data lost | Expected! It's in-memory. Save to DB if needed. |

---

## 🎓 Learning Checklist

- [ ] Read QUICKSTART.md (5 min)
- [ ] Get system running (10 min)
- [ ] Add sample data (5 min)
- [ ] Read README.md (10 min)
- [ ] Explore each page (15 min)
- [ ] Read DSA guide (30 min)
- [ ] Find LinkedList code
- [ ] Find HashMap code
- [ ] Find PriorityQueue code
- [ ] Find Merge Sort code
- [ ] Trace a complete flow
- [ ] Modify one parameter
- [ ] Add one new feature

---

## 📞 File Purpose Summary

| File | Purpose | Contains |
|------|---------|----------|
| RecruitmentSystem.java | **Main logic** | 9 DSA implementations |
| RecruitmentAPIServer.java | **REST endpoints** | 14 API routes |
| Candidate.java | **Model** | Candidate data |
| CandidateLinkedList.java | **Linked List** | Sequential storage |
| index.html | **UI** | 7 pages, forms, tables |
| api.js | **Communication** | Fetch calls to backend |
| app.js | **Logic** | Page transitions, events |
| style.css | **Design** | Responsive styling |

---

## 🔗 Key Relationships

```
User → Frontend (HTML/CSS/JS)
         ↓ JSON
Backend (Java)
  └─ RecruitmentSystem
      ├─ Linked List (store candidates)
      ├─ HashMap (fast ID lookup)
      ├─ Queue (application flow)
      ├─ Heap (ranking)
      ├─ Stack (undo)
      ├─ Tree (hierarchy)
      ├─ Graph (dependencies)
      └─ Merge Sort (sorting)
```

---

## 🎯 What This Project Teaches

✓ **9 Data Structures** - practical use cases
✓ **4 Algorithms** - real implementation
✓ **REST API** - server design
✓ **Frontend** - modern UI practices
✓ **System Design** - architecture patterns
✓ **Performance** - complexity analysis
✓ **Integration** - full-stack flow

---

## 💡 Pro Tips

1. **Compile once, run many** - Only compile Java files once
2. **Keep backend running** - Test with quick frontend refreshes
3. **Use browser dev tools** - Press F12 to see API responses
4. **Check logs** - Server shows all requests in console
5. **Test empty searches** - See error handling
6. **Try large numbers** - See performance

---

## 📊 System Stats

- **Lines of Code:** 2000+ (Java) + 1000+ (JS)
- **Data Structures:** 9
- **Algorithms:** 4
- **API Endpoints:** 14
- **Pages:** 7
- **Performance:** Fast! (All O(1) to O(n log n))
- **Setup Time:** 5 minutes

---

## 🎁 What You Get

✅ Working recruitment system
✅ Clean, readable code
✅ Complete documentation
✅ Real DSA implementations
✅ Modern UI/UX
✅ REST API
✅ Educational content
✅ Extensible design

---

## 🚀 Next Level

After mastering this:
- [ ] Add database (MySQL/PostgreSQL)
- [ ] Add authentication (JWT)
- [ ] Deploy to cloud (AWS/Azure)
- [ ] Add machine learning features
- [ ] Scale to microservices
- [ ] Add real-time updates (WebSocket)

---

## 📈 Success Metrics

**You'll know you've succeeded when:**
- ✅ Backend compiles without errors
- ✅ API server starts on port 8080
- ✅ Frontend loads in browser
- ✅ Can add candidates
- ✅ Can search by skill
- ✅ Can generate sorted report
- ✅ Understand how each DSA works
- ✅ Can modify and extend code

---

**Ready? Start with QUICKSTART.md! 🎉**

Questions? Check INDEX.md for full navigation.
