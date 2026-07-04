# Employee Management System (Spring Boot REST API)

A full-stack employee management backend built with Spring Boot, exposing
REST APIs for CRUD operations on employee records, departments, and daily
attendance — backed by a normalized MySQL schema via Hibernate ORM.

## Features

- **Employee CRUD** — create, read, update, and delete employee records
  with input validation (name, email format, etc.)
- **Department management** — organize employees under departments,
  modeled as a one-to-many relationship
- **Attendance tracking** — mark and query daily attendance status
  (PRESENT / ABSENT / ON_LEAVE) per employee
- **Centralized exception handling** — consistent JSON error responses for
  not-found and validation errors via `@RestControllerAdvice`
- **JUnit test coverage** — service-layer tests run against an in-memory
  H2 database via a dedicated `test` profile

## Tech Stack

Java 17, Spring Boot 3, Spring Data JPA, Hibernate, MySQL, JUnit 5, Maven

## Project Structure

```
src/main/java/com/priyanshi/ems/
├── controller/     REST endpoints (Employee, Department, Attendance)
├── service/        Business logic
├── repository/     Spring Data JPA repositories
├── model/          JPA entities
└── exception/      Custom exceptions + global handler
```

## Setup

1. Create a MySQL database:
   ```sql
   CREATE DATABASE ems_db;
   ```
2. Update credentials in `src/main/resources/application.properties` if needed.
3. Build and run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
   The API starts on `http://localhost:8080`.

## Running Tests

Tests run against an in-memory H2 database, so no MySQL setup is required:
```bash
mvn test
```

## API Endpoints

| Method | Endpoint                          | Description                  |
|--------|------------------------------------|-------------------------------|
| GET    | `/api/employees`                  | List all employees            |
| GET    | `/api/employees/{id}`             | Get employee by ID            |
| POST   | `/api/employees`                  | Create a new employee         |
| PUT    | `/api/employees/{id}`             | Update an employee            |
| DELETE | `/api/employees/{id}`             | Delete an employee            |
| GET    | `/api/departments`                | List all departments          |
| POST   | `/api/departments`                | Create a department           |
| POST   | `/api/attendance`                 | Mark attendance                |
| GET    | `/api/attendance/employee/{id}`   | Get attendance for an employee |

### Example: create an employee

```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Priya","lastName":"Sharma","email":"priya.sharma@example.com","designation":"SDE-1"}'
```

## Possible extensions

- JWT-based authentication and role-based authorization
- Pagination and filtering on the employee list endpoint
- Swagger/OpenAPI documentation via springdoc-openapi

## License

MIT
