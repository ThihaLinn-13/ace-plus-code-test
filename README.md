# Ace Plus Employee Management API

A RESTful Employee Management API built with **Java 25**, **Spring Boot 4**, and **PostgreSQL 18**. This project demonstrates backend development practices including layered architecture, REST API design, data validation, exception handling, pagination, UUIDv7 identifiers, and Docker deployment.

## Table of Contents

- [Ace Plus Employee Management API](#ace-plus-employee-management-api)
  - [Table of Contents](#table-of-contents)
  - [Features](#features)
  - [Technology Stack](#technology-stack)
  - [Project Structure](#project-structure)
  - [Getting Started](#getting-started)
    - [Prerequisites](#prerequisites)
    - [Environment Configuration](#environment-configuration)
    - [Run Locally](#run-locally)
    - [Run with Docker Compose](#run-with-docker-compose)
    - [Run with All-in-One Docker](#run-with-all-in-one-docker)
  - [API Reference](#api-reference)
    - [Employee Endpoints](#employee-endpoints)
    - [API Documentation](#api-documentation)
    - [Health Check](#health-check)
  - [Pagination](#pagination)
  - [Request and Response Examples](#request-and-response-examples)
    - [Create Employee](#create-employee)
    - [Retrieve Employees](#retrieve-employees)
    - [Update Employee](#update-employee)
    - [Delete Employee](#delete-employee)
  - [Error Handling](#error-handling)
  - [Database Design](#database-design)
    - [Employee](#employee)
    - [Base Entity](#base-entity)
    - [Soft Delete](#soft-delete)
    - [Schema Management](#schema-management)
  - [Demo Data](#demo-data)

---

## Features

- **Employee CRUD:** Create, retrieve, update, and soft-delete employees.
- **UUIDv7:** Time-ordered UUID identifiers.
- **Pagination:** Paginated employee listing with sorting.
- **Input Validation:** Request validation using Jakarta Bean Validation.
- **Email Uniqueness:** Prevent duplicate employee email addresses.
- **Soft Delete:** Preserve employee records instead of permanently deleting them.
- **Global Exception Handling:** Consistent error responses for API exceptions.
- **DTO Mapping:** Separate request/response objects from persistence entities using MapStruct.
- **API Documentation:** Interactive Swagger UI and OpenAPI documentation.
- **Health Monitoring:** Application health endpoints using Spring Boot Actuator.
- **Environment Configuration:** Externalized configuration using environment variables and `.env`.
- **Docker Support:** Separate-container and all-in-one deployment options.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| PostgreSQL 18 | Relational database |
| MapStruct 1.6.3 | DTO mapping |
| Lombok | Boilerplate reduction |
| Jakarta Validation | Request validation |
| SpringDoc OpenAPI 3.2.1 | API documentation |
| Spring Boot Actuator | Application monitoring |
| Maven | Dependency and build management |
| Docker | Containerization |
| Testcontainers | Database integration testing |

## Project Structure

```text
src/
├── main/
│   ├── java/com/aceplus/
│   │   ├── config/
│   │   │   ├── common/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   └── response/
│   │   ├── employee/
│   │   │   ├── controller/
│   │   │   ├── dao/
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   └── response/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── mapper/
│   │   │   └── service/
│   │   └── AceplusApplication.java
│   └── resources/
│       ├── application.yaml
│       ├── application-dev.yaml
│       └── application-prod.yaml
└── test/
    └── java/com/aceplus/
```

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **DAO:** Handles database operations through Spring Data JPA.
- **Entity:** Represents database tables.
- **DTO:** Defines API request and response structures.
- **Mapper:** Converts between entities and DTOs.
- **Config:** Contains shared application configuration, exceptions, and response structures.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 25
- Maven 3.x
- PostgreSQL 18 (for local execution)
- Docker Engine and Docker Compose (for containerized execution)

Verify your Java and Maven installations:

```bash
java -version
mvn -version
```

### Environment Configuration

Create a `.env` file in the project root directory.

You can use `.env.example` as a template:

```bash
cp .env.example .env
```

Configure your environment variables:

```env
IPADDRESS=localhost
TIMEZONE=Asia/Yangon

POSTGRES_DB=aceplus
POSTGRES_USER=aceplus_user
POSTGRES_PASSWORD=change_this_to_a_strong_password
POSTGRES_PORT=5432

SERVER_PORT=8080
```

| Variable | Description |
|---|---|
| `IPADDRESS` | Database host |
| `TIMEZONE` | Application timezone |
| `POSTGRES_DB` | Database name |
| `POSTGRES_USER` | Database username |
| `POSTGRES_PASSWORD` | Database password |
| `POSTGRES_PORT` | PostgreSQL port |
| `SERVER_PORT` | Application port |

**Important:** Use a strong password for your local environment. Never commit your actual `.env` file to Git.

### Run Locally

For local execution, PostgreSQL must be running and the database must be accessible using the configured credentials.

**1. Build the application**

```bash
mvn clean package -DskipTests
```

**2. Start the application**

```bash
mvn spring-boot:run
```

Alternatively, run the generated JAR:

```bash
java -jar target/aceplus-0.0.1-SNAPSHOT.jar
```

The application will be available at:

```text
http://localhost:8080
```

### Run with Docker Compose

Docker Compose is the recommended containerized deployment approach.

It runs the application and PostgreSQL as separate containers.

**1. Configure your `.env` file**

Make sure your database credentials are configured.

**2. Build and start the services**

```bash
docker compose up --build -d
```

**3. Check running containers**

```bash
docker compose ps
```

**4. View application logs**

```bash
docker compose logs -f app
```

**5. Stop the services**

```bash
docker compose down
```

The PostgreSQL data is stored in a named Docker volume, so stopping the containers does not remove the database.

To remove the containers and database volume:

```bash
docker compose down -v
```

**Warning:** The `-v` option permanently removes the Compose-managed database volume and its data.

Application URL:

```text
http://localhost:8080
```

### Run with All-in-One Docker

An alternative deployment is available through `Dockerfile.allinone`.

This approach runs both PostgreSQL and the Spring Boot application inside a single container.

**1. Build the image**

```bash
docker build -f Dockerfile.allinone -t aceplus-allinone .
```

**2. Start the container**

```bash
docker run -d \
  --name aceplus-allinone \
  -p 8080:8080 \
  --env-file .env \
  -v aceplus-all-data:/var/lib/postgresql \
  aceplus-allinone
```

**3. Check the container**

```bash
docker logs -f aceplus-allinone
```

**4. Stop the container**

```bash
docker stop aceplus-allinone
```

**5. Remove the container**

```bash
docker rm aceplus-allinone
```

The named volume preserves PostgreSQL data between container restarts.

> The all-in-one approach is provided as an alternative. Docker Compose with separate application and database containers is recommended for a more maintainable deployment architecture.

## API Reference

Base URL:

```text
http://localhost:8080/api/v1/employees
```

### Employee Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| POST | `/api/v1/employees` | Create an employee | 201 |
| GET | `/api/v1/employees` | Retrieve employees | 200 |
| GET | `/api/v1/employees/{id}` | Retrieve an employee by ID | 200 |
| PUT | `/api/v1/employees/{id}` | Update an employee | 200 |
| DELETE | `/api/v1/employees/{id}` | Soft-delete an employee | 200 |

### API Documentation

Interactive API documentation is available through Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

OpenAPI specification:

```text
http://localhost:8080/v3/api-docs
```

### Health Check

```text
http://localhost:8080/actuator/health
```

Application information:

```text
http://localhost:8080/actuator/info
```

## Pagination

The employee listing endpoint supports pagination.

**Request:**

```http
GET /api/v1/employees?page=0&pageSize=10
```

| Parameter | Default | Description |
|---|---:|---|
| `page` | 0 | Zero-based page number |
| `pageSize` | 10 | Number of records per page |

Example requests:

```http
GET /api/v1/employees?page=0&pageSize=10
GET /api/v1/employees?page=1&pageSize=10
GET /api/v1/employees?page=0&pageSize=20
```

The API returns paginated employee data with pagination metadata.

## Request and Response Examples

### Create Employee

**Request:**

```http
POST /api/v1/employees
Content-Type: application/json
```

```json
{
  "name": "Aung Bo Bo",
  "email": "aungbobobo@example.com",
  "position": "Software Engineer",
  "salary": 1500.00
}
```

**Successful Response — 201 Created**

```json
{
  "statusCode": 201,
  "success": true,
  "message": "Employee created successfully",
  "time": "2026-12-05T15:54:25.950321944",
  "data": "01a24584-e0ae-7533-a4b3-4629bacd7141"
}
```

### Retrieve Employees

**Request:**

```http
GET /api/v1/employees?page=0&pageSize=10
```

The response contains employee records and pagination information.

### Update Employee

**Request:**

```http
PUT /api/v1/employees/{id}
Content-Type: application/json
```

```json
{
  "name": "Aung Bo Bo",
  "email": "aungbobobo@example.com",
  "position": "Senior Software Engineer",
  "salary": 2500.00
}
```

### Delete Employee

**Request:**

```http
DELETE /api/v1/employees/{id}
```

The employee is soft-deleted rather than physically removed from the database.

## Error Handling

The application provides centralized exception handling with consistent API responses.

| HTTP Status | Description |
|---|---|
| 400 Bad Request | Invalid request or validation failure |
| 404 Not Found | Employee does not exist or is not active |
| 409 Conflict | Duplicate email or database constraint conflict |
| 500 Internal Server Error | Unexpected server-side error |

Example error response:

```json
{
  "statusCode": 409,
  "success": false,
  "message": "Email already exists.",
  "time": "2026-12-05T15:54:25.950321944",
  "data": null
}
```

## Database Design

### Employee

The employee entity contains the following main fields:

| Field | Type | Description |
|---|---|---|
| `id` | UUID | UUIDv7 primary key |
| `name` | String | Employee name |
| `email` | String | Unique employee email |
| `position` | String | Employee position |
| `salary` | BigDecimal | Employee salary |

### Base Entity

Shared entity fields are inherited from `BaseEntity`:

| Field | Description |
|---|---|
| `createdAt` | Record creation timestamp |
| `updatedAt` | Last update timestamp |
| `recordStatus` | Record status |

### Soft Delete

Employee records use the following status values:

| Value | Meaning |
|---|---|
| `1` | Active |
| `4` | Deleted |

Deleting an employee updates the record status instead of physically deleting the database row.

Email uniqueness is maintained across both active and soft-deleted records. Therefore, an email address belonging to a deleted employee cannot be reused.

### Schema Management

Hibernate schema generation is configured with `ddl-auto: update`.

This allows Hibernate to update the database schema based on entity changes. For production systems, a version-controlled database migration strategy is recommended.

## Demo Data

On the first application startup, the application initializes five demo employees when the employee table is empty.

These records can be used to explore the API and test pagination and employee retrieval.
