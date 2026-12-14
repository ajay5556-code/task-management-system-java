# Task Management System – Backend

A RESTful Task Management application built using Java, Spring Boot, Spring Security, JWT Authentication, Spring Data JPA, and MySQL.

## Features

- User Registration and Login
- Password Encryption using BCrypt
- JWT-based Authentication
- Spring Security
- User-specific Task Access
- Create, Read, Update and Delete Tasks
- Task Status Management
- Pagination
- Sorting by Creation Date
- Filter Tasks by Status
- Global Exception Handling
- RESTful API Architecture

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT
- MySQL
- Maven
- Lombok

## Database

Database Name: `task_management_system_db`

Configure the following environment variables before running:

- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

Never commit actual credentials or JWT secrets to GitHub.

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register User |
| POST | `/api/auth/login` | Login User |

### Task Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create Task |
| GET | `/api/tasks` | Get All Tasks |
| GET | `/api/tasks/{id}` | Get Task by ID |
| PUT | `/api/tasks/{id}` | Update Task |
| DELETE | `/api/tasks/{id}` | Delete Task |

All task endpoints require JWT authentication.

### Pagination, Filtering and Sorting

Example:

`GET /api/tasks?page=1&limit=10&status=pending&sort=desc`

Supported status values:

- PENDING
- IN_PROGRESS
- COMPLETED

## Installation and Setup

### 1. Clone Repository

```bash
git clone https://github.com/ajay5556-code/task-management-system-java.git
```

### 2. Navigate to Project

```bash
cd task-management-system-java
```

### 3. Configure Environment Variables

Set these variables in your environment:

- DB_USERNAME
- DB_PASSWORD
- JWT_SECRET

### 4. Run Application

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Backend runs at:

http://localhost:8080

## Frontend Repository

https://github.com/ajay5556-code/task-management-frontend

## Author

Ajay Malviya

GitHub: https://github.com/ajay5556-code