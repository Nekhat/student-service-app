# Student Service App
**Student Service App** — A backend REST API for managing student records, built using Java and Spring Boot.

---

## Table of Contents
- [Overview](#overview)
- [Tech Stack](#tech-stack)
- [Project Status](#project-status)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Key Design Decisions](#key-design-decisions)
- [Project Setup](#project-setup)

---

## Overview

The Student Service App is a backend REST API application built to manage student records — including adding, retrieving, updating, and deleting student data with full validation.

This was built as a first hands-on Spring Boot project, focused on applying core Java and Spring Boot fundamentals through real implementation rather than tutorials. It was the foundation for a more complex follow-on project, [FinSight](https://github.com/Nekhat/finsight).

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| **Language** | Java |
| **Framework** | Spring Boot |
| **Web Layer** | Spring MVC |
| **ORM** | Spring Data JPA |
| **Database** | MySQL |
| **Build Tool** | Maven |
| **API Documentation** | Swagger / OpenAPI |
| **API Testing** | Postman + MySQL Workbench |

---

## Project Status

**Complete ✅** — All CRUD operations implemented, tested end-to-end via Postman, and verified against a local MySQL database using MySQL Workbench.

---

## Architecture

The application follows a layered architecture with a **Command/Query separation pattern** — each operation has its own dedicated service class rather than a single monolithic service.

```
Controller Layer   →  Handles HTTP requests, delegates to service classes
Service Layer      →  One dedicated service per operation (Command/Query pattern)
Repository Layer   →  Spring Data JPA for all database access
Database Layer     →  MySQL — student data stored in relational table
```

**Package structure:**
```
src/main/java/com/example/StudentServiceApp
│
├── student
│   ├── StudentController.java
│   ├── StudentRepository.java
│   ├── Command.java              (write interface)
│   ├── Query.java                (read interface)
│   ├── model
│   │   ├── Student.java          (JPA entity)
│   │   ├── StudentDTO.java       (response DTO)
│   │   ├── UpdateStudentCommand.java
│   │   └── ErrorResponse.java
│   ├── services
│   │   ├── CreateStudentService.java
│   │   ├── GetStudentService.java
│   │   ├── GetStudentsService.java
│   │   ├── UpdateStudentService.java
│   │   └── DeleteStudentService.java
│   └── validators
│       └── StudentValidator.java
│
├── exceptions
│   ├── GlobalExceptionHandler.java    (@ControllerAdvice)
│   ├── StudentNotFoundException.java
│   ├── StudentNotValidException.java
│   └── ErrorMessages.java             (enum)
│
└── StudentServiceApplication.java
```

---

## API Endpoints

| Method | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| POST | `/student` | Add a new student record | 201 Created |
| GET | `/students` | Retrieve all students | 200 OK |
| GET | `/student/{id}` | Fetch a student by ID | 200 OK |
| PUT | `/student/{id}` | Update existing student details | 200 OK |
| DELETE | `/student/{id}` | Delete a student record | 204 No Content |

**Student fields:** `id`, `name`, `email`, `dob` (date of birth), `age`

**Validation rules enforced:**
- Name and email are required (non-blank)
- Date of birth is required and cannot be in the future
- Age is required and must mathematically match the date of birth

**Error responses:**
- `404 Not Found` — student ID does not exist
- `400 Bad Request` — validation failure (missing fields, invalid data, age/DOB mismatch)

---

## Key Design Decisions

**Command/Query separation — one service per operation:**
Rather than a single `StudentService` with all methods, each operation has its own dedicated class (`CreateStudentService`, `GetStudentService`, etc.) implementing either a `Command` (write) or `Query` (read) interface. This keeps each class small, focused, and independently testable.

**Global exception handler with `@ControllerAdvice`:**
All exceptions are handled centrally in `GlobalExceptionHandler` — `StudentNotFoundException` maps to `404 Not Found` and `StudentNotValidException` maps to `400 Bad Request`. Controllers stay clean with no try-catch blocks.

**ErrorMessages enum for all error strings:**
Every error message in the application is defined once in the `ErrorMessages` enum. No hardcoded strings scattered across classes — a single place to update, extend, or audit.

**StudentValidator with age/DOB cross-validation:**
A dedicated `StudentValidator` class checks that the submitted `age` field mathematically matches the submitted `dob` using `Period.between(dob, today)`. This prevents data inconsistency between the two related fields.

**DTO pattern — entity never exposed directly:**
`StudentDTO` (id, name, email only) is returned from all API responses instead of the `Student` entity. This keeps internal fields (like `dob` and `age`) out of API responses and decouples the API surface from the database schema.

---

## Project Setup

### Prerequisites
- Java 17+
- Maven 3.9+
- MySQL Server
- Postman (optional, for API testing)

### 1. Clone the repository
```bash
git clone https://github.com/Nekhat/student-service-app.git
cd student-service-app
```

### 2. Create the database
```sql
CREATE DATABASE student;
```

### 3. Configure application properties
Update `src/main/resources/application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 4. Run the application
```bash
mvn spring-boot:run
```
The application will start on `http://localhost:8080`

### 5. Access Swagger UI
```
http://localhost:8080/swagger-ui/index.html
```

---

## About

Built as part of a technical upskilling initiative to deepen backend development knowledge during a career break. This project served as the foundation before building [FinSight](https://github.com/Nekhat/finsight) — a more complex personal finance management platform.

**2025**
