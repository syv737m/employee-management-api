# Employee Management API

A simple REST API for managing employees, built with Spring Boot as a learning project on the path to becoming a Java/Spring Boot developer.

## Overview

This project demonstrates a typical layered Spring Boot architecture (Controller → Service → Repository) and is being built incrementally to practice core backend concepts: REST APIs, dependency injection, data persistence with JPA, and validation.

## Tech Stack

- **Java 17**
- **Spring Boot**
    - Spring Web
    - Spring Data JPA
- **H2 Database** (in-memory, for development)
- **Maven**

## Features

- [x] REST endpoint to list employees
- [ ] Create new employees (`POST`)
- [ ] Update employee details (`PUT`)
- [ ] Delete employees (`DELETE`)
- [ ] Persist data with JPA + database
- [ ] Input validation

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven (or use the included `mvnw` wrapper)

### Running the application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`.

### API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | Returns a list of all employees |

*(More endpoints will be added as the project develops.)*

## Project Structure

```
src/main/java/com/kamil/employeemanagement/
├── EmployeeManagementApplication.java
├── Employee.java
├── EmployeeService.java
└── EmployeeController.java
```

## About

This project is part of my hands-on learning path toward becoming a junior Java/Spring Boot developer. I'm building it step by step, adding new Spring concepts (REST, DI, JPA, validation) as I learn them.