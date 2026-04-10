# Student Feedback and Evaluation System - Backend

A complete Spring Boot 3 backend system for managing student feedback and course evaluations using JWT authentication.

## Project Structure

```
src/main/java/com/fsad/studentfeedbackbackend/
├── config/              # Spring configuration and security setup
├── controller/          # REST API endpoints
├── dto/                 # Data Transfer Objects
├── entity/              # JPA entities
├── exception/           # Exception handling
├── repository/          # Spring Data repositories
├── security/            # JWT and security utilities
├── service/             # Business logic interfaces
│   └── impl/            # Service implementations
├── util/                # Utility classes
└── StudentFeedbackBackendApplication.java
```

## Technologies & Dependencies

- **Java**: 17
- **Spring Boot**: 4.0.5
- **MySQL**: 8.0+
- **JWT**: jjwt 0.12.3
- **Lombok**: Code generation
- **Spring Security**: Authentication & Authorization
- **Maven**: Build tool

## Database Configuration

Located in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_feedback_db
spring.datasource.username=root
spring.datasource.password=Snehith@1234
spring.jpa.hibernate.ddl-auto=update
```

**Note**: Update username and password for your environment.

## Entities

### User
- id (Long, PK)
- name (String)
- email (String, Unique)
- password (String, Encrypted)
- role (Enum: ADMIN, STUDENT)

### Course
- id (Long, PK)
- courseName (String)
- courseCode (String, Unique)
- description (Text)

### Instructor
- id (Long, PK)
- name (String)
- email (String, Unique)
- department (String)

### FeedbackForm
- id (Long, PK)
- title (String)
- description (Text)
- active (Boolean)
- course (FK)
- instructor (FK)
- createdBy (FK - User)
- createdAt (LocalDateTime)
- updatedAt (LocalDateTime)

### Question
- id (Long, PK)
- questionText (Text)
- questionType (Enum: RATING, TEXT)
- feedbackForm (FK)
- questionOrder (Integer)

### FeedbackSubmission
- id (Long, PK)
- student (FK - User)
- feedbackForm (FK)
- submittedAt (LocalDateTime)

### Answer
- id (Long, PK)
- ratingAnswer (Integer)
- textAnswer (Text)
- submission (FK - FeedbackSubmission)
- question (FK)

## API Endpoints

### Authentication

#### Register User
```
POST /api/auth/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "password": "password123",
  "role": "STUDENT"
}

Response:
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "STUDENT"
}
```

#### Login
```
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "password": "password123"
}

Response:
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "type": "Bearer",
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "STUDENT"
}
```

#### Health Check
```
GET /health

Response:
{
  "status": "UP",
  "message": "Student Feedback Backend is running",
  "timestamp": 1712608920000
}
```

## Security

### JWT Configuration
- **Secret Key**: `yourSuperSecretKeyForJwtToken123456789` (update in production)
- **Expiration**: 86400000 ms (24 hours)
- **Algorithm**: HS512

### Protected Endpoints
All endpoints except `/api/auth/**` require a valid JWT token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

### Password Encryption
Passwords are encrypted using BCrypt before storage.

## Running the Application

### Prerequisites
- Java 17+ installed
- MySQL 8.0+ running
- Maven installed

### Steps

1. **Clone the repository**
```bash
git clone <repository-url>
cd student-feedback-backend
```

2. **Create MySQL database**
```sql
CREATE DATABASE student_feedback_db;
```

3. **Update application.properties** (if needed)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_feedback_db
spring.datasource.username=<your-username>
spring.datasource.password=<your-password>
```

4. **Build the project**
```bash
mvn clean install
```

5. **Run the application**
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Project Structure Details

### config/
- `SecurityConfig.java` - Spring Security configuration with JWT support

### controller/
- `AuthController.java` - Login and Register endpoints
- `HealthController.java` - Application health check

### dto/
- `RegisterRequest.java` - User registration payload
- `LoginRequest.java` - User login payload
- `AuthResponse.java` - Authentication response with JWT token

### entity/
- `User.java` - User entity
- `Course.java` - Course entity
- `Instructor.java` - Instructor entity
- `FeedbackForm.java` - Feedback form entity
- `Question.java` - Question entity
- `FeedbackSubmission.java` - Submission entity
- `Answer.java` - Answer entity
- `Role.java` - Role enum
- `QuestionType.java` - Question type enum

### repository/
- `UserRepository.java` - User data access
- `CourseRepository.java` - Course data access
- `InstructorRepository.java` - Instructor data access
- `FeedbackFormRepository.java` - Form data access
- `QuestionRepository.java` - Question data access
- `FeedbackSubmissionRepository.java` - Submission data access
- `AnswerRepository.java` - Answer data access

### security/
- `JwtUtil.java` - JWT token generation and validation
- `JwtAuthenticationFilter.java` - Filter for JWT validation
- `CustomUserDetailsService.java` - Custom user details loading

### service/
- `AuthService.java` - Authentication service interface
- `CourseService.java` - Course service interface
- `impl/AuthServiceImpl.java` - Authentication service implementation
- `impl/CourseServiceImpl.java` - Course service implementation

### exception/
- `GlobalExceptionHandler.java` - Global exception handling
- `ApiResponse.java` - Standard API error response

## Error Handling

The application includes comprehensive error handling with standard API responses:

```json
{
  "message": "Error message",
  "status": 400,
  "timestamp": 1712608920000
}
```

## Future Enhancements

- Add more controller endpoints (Course, Feedback, Submission CRUD)
- Implement pagination and filtering
- Add audit logging
- Role-based access control (RBAC)
- Email notifications
- Advanced reporting and analytics

## License

This project is provided as-is for educational purposes.

