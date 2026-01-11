<<<<<<< HEAD
# Task Management System - Full Stack Application

A complete full-stack application with Spring Boot backend and React frontend, featuring JWT authentication, role-based access control, and task management.

## 📋 Project Overview

This project consists of two main components:
- **Backend**: Spring Boot REST API with JWT authentication
- **Frontend**: React application with modern UI

## 🏗️ Project Structure

```
.
├── Assignment/              # Spring Boot Backend
│   ├── src/
│   ├── pom.xml
│   └── README.md
├── assignment-frontend/     # React Frontend
│   ├── src/
│   ├── package.json
│   └── README.md
└── README.md               # This file
```

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Node.js 14+
- MySQL 8.0+
- Maven 3.6+

### Backend Setup

1. Navigate to backend directory:
```bash
cd Assignment
```

2. Update database credentials in `src/main/resources/application.properties`

3. Run the backend:
```bash
mvn spring-boot:run
```

Backend will run on: `http://localhost:8081`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd assignment-frontend
```

2. Install dependencies:
```bash
npm install
npm install -D tailwindcss postcss autoprefixer
```

3. Run the frontend:
```bash
npm start
```

Frontend will run on: `http://localhost:3000`

## ✨ Features

### Backend Features
- ✅ RESTful API with proper HTTP methods
- ✅ JWT-based authentication
- ✅ Role-based access control (Admin/User)
- ✅ Password hashing with BCrypt
- ✅ API versioning (v1)
- ✅ Swagger/OpenAPI documentation
- ✅ Global exception handling
- ✅ Input validation
- ✅ MySQL database integration
- ✅ CORS configuration

### Frontend Features
- ✅ User registration and login
- ✅ JWT token management
- ✅ Protected routes
- ✅ Role-based dashboards
- ✅ Task CRUD operations
- ✅ Modern, responsive UI with Tailwind CSS
- ✅ Admin dashboard for user/task management
- ✅ Real-time error handling

## 🔐 Default Credentials

### Creating an Admin User

Use the API to create an admin user:

```bash
curl -X POST http://localhost:8081/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "roles": ["ROLE_ADMIN"]
  }'
```

Or use Swagger UI at: `http://localhost:8081/swagger-ui.html`

## 📚 API Documentation

- **Swagger UI**: http://localhost:8081/swagger-ui.html
- **API Docs**: http://localhost:8081/v3/api-docs

## 🎯 Key Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token

### Tasks
- `GET /api/v1/tasks` - Get all tasks (Admin)
- `POST /api/v1/tasks` - Create task
- `PUT /api/v1/tasks/{id}` - Update task
- `DELETE /api/v1/tasks/{id}` - Delete task

### User Tasks
- `GET /api/v1/user/my-tasks/{username}` - Get user's tasks
- `PUT /api/v1/user/tasks/{id}` - Update own task
- `DELETE /api/v1/user/tasks/{id}` - Delete own task

### Admin
- `GET /api/v1/admin/users` - Get all users
- `DELETE /api/v1/admin/users/{id}` - Delete user
- `GET /api/v1/admin/tasks/user/{username}` - Get tasks by user

## 🗄️ Database Schema

### Users Table
- `id` (Primary Key)
- `username` (Unique)
- `password` (Encrypted)
- `roles` (Set: ROLE_USER, ROLE_ADMIN)

### Tasks Table
- `id` (Primary Key)
- `title` (Required)
- `description`
- `completed` (Boolean)
- `username` (Foreign Key to Users)

## 🛠️ Tech Stack

### Backend
- Spring Boot 4.0.1
- Java 17
- Spring Security
- JWT (jjwt)
- MySQL
- Maven
- Swagger/OpenAPI

### Frontend
- React 19.2.3
- React Router DOM 7.12.0
- Axios 1.13.2
- Tailwind CSS
- Lucide React (Icons)

## 📝 Environment Configuration

### Backend (`Assignment/src/main/resources/application.properties`)
```properties
spring.datasource.url=jdbc:mysql://localhost:3303/assignment_db
spring.datasource.username=root
spring.datasource.password=root
server.port=8081
assignment.app.jwtSecret=YourSecretKeyHere
```

### Frontend (`assignment-frontend/src/api/axiosConfig.js`)
```javascript
baseURL: 'http://localhost:8081/api'
```

## 🚀 Deployment

### Backend
```bash
cd Assignment
mvn clean package
java -jar target/Assignment-0.0.1-SNAPSHOT.jar
```

### Frontend
```bash
cd assignment-frontend
npm run build
# Deploy the 'build' folder to your hosting service
```

## 📖 Documentation

- [Backend README](./Assignment/README.md)
- [Frontend README](./assignment-frontend/README.md)

## 🐛 Troubleshooting

### Backend Issues
- Ensure MySQL is running on port 3303
- Check database credentials in `application.properties`
- Verify JWT secret is at least 32 characters

### Frontend Issues
- Ensure backend is running on port 8081
- Check API base URL in `axiosConfig.js`
- Verify Tailwind CSS is installed and configured

### CORS Issues
- Backend CORS is configured for `http://localhost:3000` and `http://localhost:3001`
- Update `SecurityConfig.java` if using different ports

## 📄 License

This project is part of a backend developer assignment.

## 👤 Author

Backend Developer Assignment

---

**Note**: Make sure to update database credentials and JWT secret before deploying to production!
=======
# Task-Management-System-Assignment
Project for managing different tasks for each users.
>>>>>>> 779808f906858517ae672a928e94a314c50ee630
