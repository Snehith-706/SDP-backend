# Student Feedback Backend - Setup Guide

## Quick Start Guide

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+
- Git (optional)

### Step 1: Database Setup

#### Option A: Using MySQL Command Line
```bash
mysql -u root -p < database-init.sql
```

#### Option B: Manual Setup
1. Open MySQL Workbench or MySQL Client
2. Execute the SQL script from `database-init.sql`
3. Verify database creation:
```sql
USE student_feedback_db;
SHOW TABLES;
```

### Step 2: Configure Application Properties

Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_feedback_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

**Important**: Update the password with your MySQL password.

### Step 3: Build the Project

```bash
cd student-feedback-backend
mvn clean install
```

### Step 4: Run the Application

#### Using Maven
```bash
mvn spring-boot:run
```

#### Using IDE
1. Open the project in IntelliJ IDEA or Eclipse
2. Right-click `StudentFeedbackBackendApplication.java`
3. Select "Run"

#### Using JAR
```bash
mvn clean package
java -jar target/student-feedback-backend-0.0.1-SNAPSHOT.jar
```

### Step 5: Verify Application

Navigate to: `http://localhost:8080/health`

Expected Response:
```json
{
  "status": "UP",
  "message": "Student Feedback Backend is running",
  "timestamp": 1712608920000
}
```

## Testing APIs

### Option 1: Using Postman
1. Import `Student_Feedback_API.postman_collection.json` into Postman
2. Test the endpoints from the collection

### Option 2: Using cURL

#### Register a Student
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "role": "STUDENT"
  }'
```

#### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

#### Health Check
```bash
curl http://localhost:8080/health
```

## Project Structure

```
student-feedback-backend/
├── src/
│   ├── main/
│   │   ├── java/com/fsad/studentfeedbackbackend/
│   │   │   ├── config/              # Spring configuration
│   │   │   ├── controller/          # REST endpoints
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   ├── entity/              # JPA entities
│   │   │   ├── exception/           # Exception handling
│   │   │   ├── repository/          # Data access layer
│   │   │   ├── security/            # JWT & security
│   │   │   ├── service/             # Business logic
│   │   │   └── util/                # Utilities
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
├── database-init.sql
└── Student_Feedback_API.postman_collection.json
```

## Key Features Implemented

✅ JWT-based Authentication
✅ User Registration & Login
✅ Role-based Access Control (ADMIN, STUDENT)
✅ Secure Password Encryption (BCrypt)
✅ Complete Entity Relationships
✅ Spring Data JPA Repositories
✅ Global Exception Handling
✅ API Request Validation
✅ CORS Support
✅ Health Check Endpoint

## Dependencies

- Spring Boot 4.0.5
- Spring Security
- Spring Data JPA
- MySQL Connector 8.2.0
- JJWT 0.12.3
- Lombok
- Validation

## Default Configuration

| Property | Value |
|----------|-------|
| Server Port | 8080 |
| Database | student_feedback_db |
| JWT Expiration | 24 hours |
| JWT Algorithm | HS512 |

## Important Notes

1. **JWT Secret**: Update `app.jwt.secret` in production
2. **Database Password**: Update credentials in `application.properties`
3. **CORS**: Currently allows all origins - configure for production
4. **Logging**: Check console for detailed logs during development

## Troubleshooting

### Database Connection Error
```
Error: Cannot connect to MySQL
Solution: 
- Verify MySQL is running
- Check credentials in application.properties
- Ensure database exists: CREATE DATABASE student_feedback_db;
```

### Port Already in Use
```
Error: Port 8080 already in use
Solution:
- Change port in application.properties: server.port=8081
- Or kill the process using port 8080
```

### JWT Token Invalid
```
Error: Invalid or expired token
Solution:
- Login again to get a new token
- Check token expiration (24 hours by default)
- Verify Authorization header format: Bearer <token>
```

## Next Steps

1. **Implement Additional Endpoints**
   - Course Management (GET, POST, PUT, DELETE)
   - Feedback Form Management
   - Submission & Answer endpoints

2. **Add More Features**
   - Email notifications
   - Advanced analytics
   - File uploads
   - Audit logging

3. **Deployment**
   - Deploy to AWS, Heroku, or Docker
   - Set up CI/CD pipeline
   - Configure production database

## Support

For issues or questions:
1. Check logs: `target/logs/application.log`
2. Review exception messages
3. Check database integrity
4. Verify JWT token validity

## License

This project is provided as-is for educational and development purposes.

