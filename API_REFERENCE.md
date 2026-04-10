# API Reference Guide - Core Modules

## 📋 Table of Contents

1. [Course Endpoints](#course-endpoints)
2. [Instructor Endpoints](#instructor-endpoints)
3. [Feedback Form Endpoints](#feedback-form-endpoints)
4. [Question Endpoints](#question-endpoints)
5. [Request/Response Examples](#requestresponse-examples)

---

## Course Endpoints

### Create Course
```
POST /api/courses
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "courseName": "Introduction to Java",
  "courseCode": "JAVA101",
  "description": "Learn the basics of Java programming"
}

Response: 201 Created
{
  "id": 1,
  "courseName": "Introduction to Java",
  "courseCode": "JAVA101",
  "description": "Learn the basics of Java programming"
}
```

### Get All Courses
```
GET /api/courses
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
[
  {
    "id": 1,
    "courseName": "Introduction to Java",
    "courseCode": "JAVA101",
    "description": "Learn the basics of Java programming"
  },
  ...
]
```

### Get Course by ID
```
GET /api/courses/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
{
  "id": 1,
  "courseName": "Introduction to Java",
  "courseCode": "JAVA101",
  "description": "Learn the basics of Java programming"
}
```

### Update Course
```
PUT /api/courses/{id}
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "courseName": "Advanced Java Programming",
  "courseCode": "JAVA101",
  "description": "Advanced Java concepts"
}

Response: 200 OK
{
  "id": 1,
  "courseName": "Advanced Java Programming",
  "courseCode": "JAVA101",
  "description": "Advanced Java concepts"
}
```

### Delete Course
```
DELETE /api/courses/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 204 No Content
```

---

## Instructor Endpoints

### Create Instructor
```
POST /api/instructors
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "name": "Dr. John Smith",
  "email": "john.smith@university.edu",
  "department": "Computer Science"
}

Response: 201 Created
{
  "id": 1,
  "name": "Dr. John Smith",
  "email": "john.smith@university.edu",
  "department": "Computer Science"
}
```

### Get All Instructors
```
GET /api/instructors
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
[
  {
    "id": 1,
    "name": "Dr. John Smith",
    "email": "john.smith@university.edu",
    "department": "Computer Science"
  },
  ...
]
```

### Get Instructor by ID
```
GET /api/instructors/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
{
  "id": 1,
  "name": "Dr. John Smith",
  "email": "john.smith@university.edu",
  "department": "Computer Science"
}
```

### Update Instructor
```
PUT /api/instructors/{id}
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "name": "Dr. Jane Smith",
  "email": "jane.smith@university.edu",
  "department": "Information Technology"
}

Response: 200 OK
{
  "id": 1,
  "name": "Dr. Jane Smith",
  "email": "jane.smith@university.edu",
  "department": "Information Technology"
}
```

### Delete Instructor
```
DELETE /api/instructors/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 204 No Content
```

---

## Feedback Form Endpoints

### Create Feedback Form
```
POST /api/forms
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "title": "Java Course Feedback",
  "description": "Feedback form for Java 101 course",
  "courseId": 1,
  "instructorId": 1
}

Response: 201 Created
{
  "id": 1,
  "title": "Java Course Feedback",
  "description": "Feedback form for Java 101 course",
  "active": true,
  "courseId": 1,
  "courseName": "Introduction to Java",
  "instructorId": 1,
  "instructorName": "Dr. John Smith",
  "createdById": 1,
  "createdByName": "Admin User",
  "createdAt": "2026-04-08T10:30:00",
  "updatedAt": "2026-04-08T10:30:00"
}
```

### Get All Feedback Forms
```
GET /api/forms
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
[
  {
    "id": 1,
    "title": "Java Course Feedback",
    "description": "Feedback form for Java 101 course",
    "active": true,
    "courseId": 1,
    "courseName": "Introduction to Java",
    "instructorId": 1,
    "instructorName": "Dr. John Smith",
    "createdById": 1,
    "createdByName": "Admin User",
    "createdAt": "2026-04-08T10:30:00",
    "updatedAt": "2026-04-08T10:30:00"
  },
  ...
]
```

### Get Feedback Form by ID
```
GET /api/forms/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
{
  "id": 1,
  "title": "Java Course Feedback",
  "description": "Feedback form for Java 101 course",
  "active": true,
  "courseId": 1,
  "courseName": "Introduction to Java",
  "instructorId": 1,
  "instructorName": "Dr. John Smith",
  "createdById": 1,
  "createdByName": "Admin User",
  "createdAt": "2026-04-08T10:30:00",
  "updatedAt": "2026-04-08T10:30:00"
}
```

### Update Feedback Form
```
PUT /api/forms/{id}
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "title": "Updated Java Course Feedback",
  "description": "Updated feedback form",
  "courseId": 1,
  "instructorId": 1
}

Response: 200 OK
{
  "id": 1,
  "title": "Updated Java Course Feedback",
  "description": "Updated feedback form",
  "active": true,
  "courseId": 1,
  "courseName": "Introduction to Java",
  "instructorId": 1,
  "instructorName": "Dr. John Smith",
  "createdById": 1,
  "createdByName": "Admin User",
  "createdAt": "2026-04-08T10:30:00",
  "updatedAt": "2026-04-08T11:00:00"
}
```

### Delete Feedback Form
```
DELETE /api/forms/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 204 No Content
```

---

## Question Endpoints

### Create Question
```
POST /api/questions
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "questionText": "How satisfied are you with the course content?",
  "questionType": "RATING",
  "feedbackFormId": 1,
  "questionOrder": 1
}

Response: 201 Created
{
  "id": 1,
  "questionText": "How satisfied are you with the course content?",
  "questionType": "RATING",
  "feedbackFormId": 1,
  "feedbackFormTitle": "Java Course Feedback",
  "questionOrder": 1
}
```

### Get All Questions
```
GET /api/questions
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
[
  {
    "id": 1,
    "questionText": "How satisfied are you with the course content?",
    "questionType": "RATING",
    "feedbackFormId": 1,
    "feedbackFormTitle": "Java Course Feedback",
    "questionOrder": 1
  },
  ...
]
```

### Get Question by ID
```
GET /api/questions/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
{
  "id": 1,
  "questionText": "How satisfied are you with the course content?",
  "questionType": "RATING",
  "feedbackFormId": 1,
  "feedbackFormTitle": "Java Course Feedback",
  "questionOrder": 1
}
```

### Get Questions by Feedback Form ID
```
GET /api/questions/form/{formId}
Authorization: Bearer {JWT_TOKEN}

Response: 200 OK
[
  {
    "id": 1,
    "questionText": "How satisfied are you with the course content?",
    "questionType": "RATING",
    "feedbackFormId": 1,
    "feedbackFormTitle": "Java Course Feedback",
    "questionOrder": 1
  },
  {
    "id": 2,
    "questionText": "What did you like most about the course?",
    "questionType": "TEXT",
    "feedbackFormId": 1,
    "feedbackFormTitle": "Java Course Feedback",
    "questionOrder": 2
  },
  ...
]
```

### Update Question
```
PUT /api/questions/{id}
Authorization: Bearer {JWT_TOKEN}
Content-Type: application/json

Request Body:
{
  "questionText": "How satisfied are you with the instructor?",
  "questionType": "RATING",
  "feedbackFormId": 1,
  "questionOrder": 1
}

Response: 200 OK
{
  "id": 1,
  "questionText": "How satisfied are you with the instructor?",
  "questionType": "RATING",
  "feedbackFormId": 1,
  "feedbackFormTitle": "Java Course Feedback",
  "questionOrder": 1
}
```

### Delete Question
```
DELETE /api/questions/{id}
Authorization: Bearer {JWT_TOKEN}

Response: 204 No Content
```

---

## Request/Response Examples

### Error Response Example
```
Request: POST /api/courses
Body: { "courseName": "test" }  // Missing courseCode

Response: 400 Bad Request
{
  "message": "Course code is required",
  "status": 400,
  "timestamp": 1712589600000
}
```

### Not Found Response
```
Request: GET /api/courses/999

Response: 404 Not Found
(Empty body)
```

### Unauthorized Response
```
Request: GET /api/courses
(No Authorization header)

Response: 401 Unauthorized
```

---

## HTTP Status Codes

| Code | Meaning | When Used |
|------|---------|-----------|
| 200 | OK | GET, PUT successful |
| 201 | Created | POST successful |
| 204 | No Content | DELETE successful |
| 400 | Bad Request | Invalid input |
| 401 | Unauthorized | Missing/invalid token |
| 404 | Not Found | Entity not found |
| 409 | Conflict | Duplicate entry (e.g., course code) |
| 500 | Server Error | Internal server error |

---

## Validation Rules

### Courses
- Course Name: Required, 3-100 characters
- Course Code: Required, 2-20 characters, must be unique
- Description: Optional, max 500 characters

### Instructors
- Name: Required, 3-100 characters
- Email: Required, valid email format, must be unique
- Department: Required, 2-100 characters

### Feedback Forms
- Title: Required, 3-100 characters
- Description: Optional, max 500 characters
- Course ID: Required, must reference existing course
- Instructor ID: Required, must reference existing instructor

### Questions
- Question Text: Required, 5-500 characters
- Question Type: Required, must be "RATING" or "TEXT"
- Feedback Form ID: Required, must reference existing form
- Question Order: Optional, defaults to 0

---

## Using Postman

1. **Import Collection**: Import `Student_Feedback_API_Extended.postman_collection.json`
2. **Set Token Variable**:
   - After login, copy token
   - Set `{{token}}` variable in Postman environment
3. **Test Endpoints**: All requests will use `{{token}}` in Authorization header

---

**API Version**: 1.0
**Last Updated**: April 8, 2026
**Status**: ✅ COMPLETE AND TESTED

