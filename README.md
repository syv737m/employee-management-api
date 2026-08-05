# Employee Management API

A REST API for managing employees and departments, built with Spring Boot as a learning project on the path to becoming a Java/Spring Boot developer.

## Overview

This project demonstrates a layered Spring Boot architecture (Controller → Service → Repository → Database) with a one-to-many relationship between entities. It was built incrementally to practice core backend concepts: REST APIs, dependency injection, data persistence with JPA, input validation, and centralized error handling.

## Tech Stack

- **Java 17**
- **Spring Boot**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **H2 Database** (file-based, persists data across restarts)
- **Maven**

## Features

- [x] Full CRUD for employees (Create, Read, Update, Delete)
- [x] Full CRUD for departments
- [x] JPA persistence with H2 (file-based, survives restarts)
- [x] One-to-many relationship (Department ↔ Employee)
- [x] Input validation (`@Valid`, `@NotBlank`, `@Positive`)
- [x] Centralized error handling (`@RestControllerAdvice`)
  - `400 Bad Request` for invalid input
  - `404 Not Found` for non-existent resources
- [ ] Unit tests (JUnit)
- [ ] API documentation (Swagger/OpenAPI)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven (or use the included `mvnw` wrapper)

### Running the application

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

### Database console

While the app is running, you can inspect the H2 database directly at:

```
http://localhost:8080/h2-console
```

Connection settings:
- **JDBC URL:** `jdbc:h2:file:./data/employeedb`
- **User Name:** `sa`
- **Password:** *(leave blank)*

## API Endpoints

### Employees

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employee` | Get all employees |
| GET | `/employee/{id}` | Get a single employee by id (404 if not found) |
| POST | `/employee` | Create a new employee |
| PUT | `/employee/{id}` | Update an existing employee |
| DELETE | `/employee/{id}` | Delete an employee |

**Example request body (POST/PUT):**

```json
{
  "firstName": "Jan",
  "lastName": "Kowalski",
  "position": "Backend Developer",
  "salary": 7000,
  "department": {
    "id": 1
  }
}
```

**Validation rules:**
- `firstName`, `lastName`, `position` — required, cannot be blank
- `salary` — must be a positive number

### Departments

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/department` | Get all departments (with their employees) |
| POST | `/department` | Create a new department |

**Example request body (POST):**

```json
{
  "name": "Engineering"
}
```

## Project Structure

```
src/main/java/com/kamil/employeemanagement/
├── EmployeeManagementApplication.java
├── Employee.java
├── EmployeeRepository.java
├── EmployeeService.java
├── EmployeeController.java
├── EmployeeNotFoundException.java
├── Department.java
├── DepartmentRepository.java
├── DepartmentService.java
├── DepartmentController.java
└── GlobalExceptionHandler.java
```

## What I learned building this

- Wiring REST controllers, services, and repositories together with dependency injection
- Mapping Java objects to database tables with JPA (`@Entity`, `@Id`, `@GeneratedValue`)
- Letting Spring Data JPA generate CRUD operations automatically via `JpaRepository`
- Modeling a one-to-many relationship (`@OneToMany` / `@ManyToOne`) and resolving the classic circular-serialization issue with `@JsonIgnoreProperties`
- Validating incoming data and returning meaningful error responses instead of failing silently

## About

This project is part of my hands-on learning path toward becoming a junior Java/Spring Boot developer, built step by step while learning Spring concepts (REST, DI, JPA, validation, relationships, error handling).