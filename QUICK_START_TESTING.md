# Quick Start Guide - Testing Core Features

## 🚀 5-Minute Setup

### 1. Build Project
```bash
cd C:\Users\snehi\IdeaProjects\student-feedback-backend
mvn clean install
```

### 2. Run Application
```bash
mvn spring-boot:run
```
Server runs on: `http://localhost:8080`

### 3. Verify Health
```bash
curl http://localhost:8080/health
# Response: {"status":"UP","message":"Student Feedback Backend is running",...}
```

---

## 🧪 Testing Steps

### Step 1: Register & Get Token
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Admin User",
    "email": "admin@example.com",
    "password": "password123",
    "role": "ADMIN"
  }'
```
**Save the token from response**

---

### Step 2: Create a Course
```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "courseName": "Introduction to Java",
    "courseCode": "JAVA101",
    "description": "Learn Java basics"
  }'
```
**Save the course ID (should be 1)**

---

### Step 3: Create an Instructor
```bash
curl -X POST http://localhost:8080/api/instructors \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "name": "Dr. John Smith",
    "email": "john.smith@university.edu",
    "department": "Computer Science"
  }'
```
**Save the instructor ID (should be 1)**

---

### Step 4: Create a Feedback Form
```bash
curl -X POST http://localhost:8080/api/forms \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title": "Java Course Feedback",
    "description": "Feedback for Java 101",
    "courseId": 1,
    "instructorId": 1
  }'
```
**Save the form ID (should be 1)**

---

### Step 5: Create Questions
```bash
# Question 1: RATING type
curl -X POST http://localhost:8080/api/questions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "questionText": "How satisfied are you with course content?",
    "questionType": "RATING",
    "feedbackFormId": 1,
    "questionOrder": 1
  }'

# Question 2: TEXT type
curl -X POST http://localhost:8080/api/questions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "questionText": "What did you like most?",
    "questionType": "TEXT",
    "feedbackFormId": 1,
    "questionOrder": 2
  }'
```

---

### Step 6: List All Entities
```bash
# List courses
curl -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  http://localhost:8080/api/courses

# List instructors
curl -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  http://localhost:8080/api/instructors

# List feedback forms
curl -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  http://localhost:8080/api/forms

# List all questions
curl -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  http://localhost:8080/api/questions

# List questions for specific form
curl -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  http://localhost:8080/api/questions/form/1
```

---

## 📱 Using Postman (Recommended)

1. **Import Collection**:
   - Open Postman
   - File → Import
   - Select: `Student_Feedback_API_Extended.postman_collection.json`

2. **Set Token Variable**:
   - Register user via `Authentication → Register`
   - Copy token from response
   - Environment → Set `token = YOUR_TOKEN_HERE`

3. **Test Endpoints**:
   - All requests automatically use `{{token}}`
   - Just click Send on each request
   - Follow the folder structure (Courses → Instructors → Forms → Questions)

---

## ✅ Expected Flow

```
1. Register
   ↓
2. Get Token
   ↓
3. Create Course (get ID = 1)
   ↓
4. Create Instructor (get ID = 1)
   ↓
5. Create Feedback Form (requires courseId=1, instructorId=1)
   ↓
6. Create Questions (requires feedbackFormId=1)
   ↓
7. List all to verify
```

---

## 🔍 Troubleshooting

### Issue: 401 Unauthorized
**Solution**: Token is missing or expired
- Re-authenticate using register/login endpoint
- Copy the new token
- Update `{{token}}` variable

### Issue: 400 Bad Request
**Solution**: Invalid input data
- Check validation rules in API_REFERENCE.md
- Ensure all required fields present
- Verify field lengths and formats

### Issue: 404 Not Found
**Solution**: Entity doesn't exist
- Verify IDs are correct
- Create prerequisites first (course before form, form before question)
- Check entity exists: GET endpoints

### Issue: Duplicate Email/Code
**Solution**: Value already exists
- Use unique email and course codes
- Modify the email/code in request

---

## 📚 Documentation References

- **Full API Reference**: See `API_REFERENCE.md`
- **Implementation Details**: See `CORE_FEATURES_IMPLEMENTATION.md`
- **Complete Implementation**: See `IMPLEMENTATION_COMPLETE.md`

---

## 🎯 What Each Module Does

### Courses
Manage academic courses in the system
- Course name, code, description
- Course code must be unique
- Linked to feedback forms

### Instructors
Manage instructor information
- Name, email, department
- Email must be unique
- Linked to feedback forms

### Feedback Forms
Create feedback collection templates
- Linked to specific course and instructor
- Tracks who created it (admin)
- Contains multiple questions
- Has active/inactive status

### Questions
Define questions in feedback forms
- Two types: RATING (numerical) or TEXT (open-ended)
- Ordered within form
- Linked to specific feedback form

---

## 💡 Example Workflow

**Real-world scenario**: Create feedback for Java course taught by Dr. Smith

1. **Create Course**:
   - Name: "Introduction to Java"
   - Code: "JAVA101"
   - Description: "Learn Java basics"

2. **Create Instructor**:
   - Name: "Dr. John Smith"
   - Email: "john.smith@university.edu"
   - Department: "Computer Science"

3. **Create Feedback Form**:
   - Title: "Java 101 Feedback"
   - Course: JAVA101
   - Instructor: Dr. Smith

4. **Add Questions**:
   - "Rate course content" (RATING)
   - "Rate instructor" (RATING)
   - "What improvements?" (TEXT)

5. **Deploy to Students**:
   - Students fill out the form
   - Submit answers
   - View aggregate feedback

---

## 🔒 Security Notes

- All endpoints require JWT token (except /auth/* and /health)
- Token obtained from register/login
- Token included in `Authorization: Bearer {TOKEN}` header
- Tokens expire after 24 hours
- Only authenticated users can access module endpoints

---

## ✨ That's It!

You now have a fully functional Student Feedback System with:
- ✅ Course management
- ✅ Instructor management
- ✅ Feedback form management
- ✅ Question management
- ✅ Full CRUD operations
- ✅ Security
- ✅ Validation
- ✅ Error handling

**Ready to test!** 🚀

---

**For detailed information**: See the comprehensive documentation files
**For API details**: See API_REFERENCE.md
**For implementation details**: See CORE_FEATURES_IMPLEMENTATION.md

