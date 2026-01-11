# Backend Assignment - Spring Boot REST API

A scalable REST API with JWT Authentication and Role-Based Access Control (RBAC) built with Spring Boot.

## 🚀 Features

- ✅ User registration and login with JWT authentication
- ✅ Password hashing using BCrypt
- ✅ Role-based access control (ROLE_USER, ROLE_ADMIN)
- ✅ CRUD operations for Tasks entity
- ✅ API versioning (v1)
- ✅ Comprehensive error handling
- ✅ Input validation
- ✅ Swagger/OpenAPI documentation
- ✅ MySQL database integration
- ✅ CORS configuration for frontend integration

## 🛠️ Tech Stack

- **Framework**: Spring Boot 4.0.1
- **Language**: Java 17
- **Database**: MySQL
- **Security**: Spring Security with JWT
- **Documentation**: Swagger/OpenAPI 3
- **Build Tool**: Maven

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+ (running on port 3303)
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🔧 Setup Instructions

### 1. Database Setup

1. Install and start MySQL server
2. Create a database (or it will be created automatically):
```sql
CREATE DATABASE assignment_db;
```

3. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3303/assignment_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Configuration

Update `src/main/resources/application.properties` with your database credentials:
- Database URL
- Username
- Password
- JWT Secret (should be at least 32 characters)

### 3. Build and Run

```bash
# Navigate to the project directory
cd Assignment

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

Or use the Maven wrapper:
```bash
./mvnw spring-boot:run
```

The API will be available at: `http://localhost:8081`

## 📚 API Documentation

Once the application is running, access Swagger UI at:
- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **API Docs**: http://localhost:8081/v3/api-docs

## 🔐 API Endpoints

### Authentication Endpoints

- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get JWT token

### Task Endpoints (v1)

- `GET /api/v1/tasks` - Get all tasks (Admin only)
- `POST /api/v1/tasks` - Create a new task
- `PUT /api/v1/tasks/{id}` - Update a task
- `DELETE /api/v1/tasks/{id}` - Delete a task (Admin only)

### User Endpoints (v1)

- `GET /api/v1/user/my-tasks/{username}` - Get tasks by username
- `PUT /api/v1/user/tasks/{id}` - Update own task
- `DELETE /api/v1/user/tasks/{id}` - Delete own task

### Admin Endpoints (v1)

- `GET /api/v1/admin/users` - Get all users (Admin only)
- `DELETE /api/v1/admin/users/{id}` - Delete a user (Admin only)
- `DELETE /api/v1/admin/tasks/{id}` - Delete any task (Admin only)
- `GET /api/v1/admin/tasks/user/{username}` - Get tasks by user (Admin only)

## 🔑 Creating an Admin User

To create an admin user, use the registration endpoint with admin role:

**Using curl:**
```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "roles": ["ROLE_ADMIN"]
  }'
```

**Using Swagger UI:**
1. Go to http://localhost:8081/swagger-ui.html
2. Find `/api/auth/register` endpoint
3. Use the request body:
```json
{
  "username": "admin",
  "password": "admin123",
  "roles": ["ROLE_ADMIN"]
}
```

## 🔒 Security Features

- JWT token-based authentication
- Password encryption with BCrypt
- Role-based authorization
- CORS configuration for frontend
- Input validation
- Global exception handling

## 📁 Project Structure

```
Assignment/
├── src/
│   ├── main/
│   │   ├── java/com/assignment/
│   │   │   ├── config/          # Security, JWT, CORS configuration
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── dao/             # Data access objects (repositories)
│   │   │   ├── dto/             # Data transfer objects
│   │   │   ├── entity/          # JPA entities
│   │   │   └── service/         # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Test files
├── pom.xml
└── README.md
```

## 🧪 Testing

Run tests with:
```bash
mvn test
```

## 📝 Environment Variables

For production, consider using environment variables instead of hardcoding in `application.properties`:

```properties
spring.datasource.url=${DB_URL}
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
assignment.app.jwtSecret=${JWT_SECRET}
```

## 🚀 Deployment

1. Build the JAR file:
```bash
mvn clean package
```

2. Run the JAR:
```bash
java -jar target/Assignment-0.0.1-SNAPSHOT.jar
```

## 📄 License

This project is part of a backend developer assignment.

## 👤 Author

Backend Developer Assignment

---

**Note**: Make sure to update the database credentials and JWT secret before deploying to production!
