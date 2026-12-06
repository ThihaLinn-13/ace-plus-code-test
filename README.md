# Ace Plus Employee Management API

A RESTful Employee Management API developed with **Java 25**, **Spring Boot 4**, and **PostgreSQL 18**.

This project demonstrates backend development practices including layered architecture, REST API design, data validation, exception handling, pagination, UUIDv7 identifiers, and Docker deployment.

## Table of Contents

- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Environment Configuration](#environment-configuration)
- [Run with Docker Hub](#run-with-docker-hub)
- [Run with Docker Compose](#run-with-docker-compose)
- [Run with All-in-One Docker](#run-with-all-in-one-docker)
- [Run Locally](#run-locally)
- [API Reference](#api-reference)
- [Pagination](#pagination)
- [Request Examples](#request-examples)
- [Error Handling](#error-handling)
- [Database Design](#database-design)
- [Demo Data](#demo-data)
- [Testing](#testing)

---

## Features

- Employee CRUD operations.
- UUIDv7 primary key generation.
- Paginated employee listing.
- Request validation using Jakarta Bean Validation.
- Duplicate email prevention.
- Soft delete functionality.
- Centralized global exception handling.
- DTO mapping using MapStruct.
- Consistent API response structure.
- Swagger UI and OpenAPI documentation.
- Application health monitoring using Spring Boot Actuator.
- Environment-based configuration.
- Docker and Docker Compose deployment support.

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
| SpringDoc OpenAPI | API documentation |
| Spring Boot Actuator | Application monitoring |
| Maven | Build management |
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
- **DAO:** Handles database operations.
- **Entity:** Represents database tables.
- **DTO:** Defines API request and response structures.
- **Mapper:** Converts between entities and DTOs.
- **Config:** Contains shared application configuration, exceptions, and response structures.

---

## Getting Started

### Prerequisites

For Docker deployment:

- Docker Engine or Docker Desktop
- Docker Compose (for Compose deployment)

For local execution:

- Java 25
- Maven 3.x
- PostgreSQL 18

## Environment Configuration

Create a `.env` file in the project root directory.

You can use `.env.example` as a template:

```bash
cp .env.example .env
```

Configure the environment variables:

```env
IPADDRESS=localhost
TIMEZONE=Asia/Yangon

POSTGRES_DB=aceplus
POSTGRES_USER=aceplus_user
POSTGRES_PASSWORD=aceplus@db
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

**Important:** Never commit your actual `.env` file to Git. Use `.env.example` to share the required configuration.

---

## Run with Docker Hub

The application image is published on Docker Hub:

**Image:** `thihalinn13/aceplus-app`

**Docker Hub Repository:**  
https://hub.docker.com/r/thihalinn13/aceplus-app

### 1. Pull the Docker Image

```bash
docker pull thihalinn13/aceplus-app:latest
```

### 2. Configure Environment Variables

Create your `.env` file using the configuration described above.

### 3. Run the Container

```bash
docker run -d \
  --name aceplus-app \
  -p 8080:8080 \
  --env-file .env \
  -v aceplus-postgres-data:/var/lib/postgresql \
  thihalinn13/aceplus-app:latest
```

This deployment uses the published image and a persistent Docker volume for PostgreSQL data.

### 4. Check Container Status

```bash
docker ps
```

### 5. View Application Logs

```bash
docker logs -f aceplus-app
```

### 6. Access the Application

```text
http://localhost:8080
```

### 7. Stop the Container

```bash
docker stop aceplus-app
```

### 8. Remove the Container

```bash
docker rm aceplus-app
```

The named volume preserves database data when the container is removed. To delete the database data as well:

```bash
docker volume rm aceplus-postgres-data
```

**Note:** The published image is intended for the all-in-one deployment. PostgreSQL and Spring Boot run in the same container.

---

## Run with Docker Compose

Docker Compose provides an alternative deployment architecture where the application and PostgreSQL run as separate containers.

### 1. Configure Environment Variables

Make sure your `.env` file is configured.

### 2. Build and Start Services

```bash
docker compose up --build -d
```

### 3. Check Running Containers

```bash
docker compose ps
```

### 4. View Application Logs

```bash
docker compose logs -f app
```

### 5. Stop Services

```bash
docker compose down
```

PostgreSQL data is stored in a named Docker volume and remains available after stopping the containers.

To remove containers and the database volume:

```bash
docker compose down -v
```

**Warning:** The `-v` option permanently deletes the Compose-managed database volume and its data.

---

## Run with All-in-One Docker

An alternative all-in-one image can also be built locally using `Dockerfile.allinone`.

### 1. Build the Image

```bash
docker build -f Dockerfile.allinone -t aceplus-allinone .
```

### 2. Start the Container

```bash
docker run -d \
  --name aceplus-allinone \
  -p 8080:8080 \
  --env-file .env \
  -v aceplus-postgres-data:/var/lib/postgresql \
  aceplus-allinone
```

### 3. View Logs

```bash
docker logs -f aceplus-allinone
```

### 4. Stop the Container

```bash
docker stop aceplus-allinone
```

---

## Run Locally

For local execution, PostgreSQL must be running and accessible using the configured database credentials.

### 1. Build the Application

```bash
mvn clean package -DskipTests
```

### 2. Start the Application

```bash
mvn spring-boot:run
```

Alternatively, execute the generated JAR:

```bash
java -jar target/aceplus-0.0.1-SNAPSHOT.jar
```

Application URL:

```text
http://localhost:8080
```

---

## API Reference

### Base URL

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

### Swagger UI

Interactive API documentation:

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

---

## Pagination

The employee listing endpoint supports pagination.

**Example request:**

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

The API returns employee records together with pagination metadata.

---

## Request Examples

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
  "time": "2026-12-05T15:54:25",
  "data": "01a24584-e0ae-7533-a4b3-4629bacd7141"
}
```

### Retrieve Employees

```http
GET /api/v1/employees?page=0&pageSize=10
```

Returns a paginated employee list.

### Retrieve Employee by ID

```http
GET /api/v1/employees/{id}
```

### Update Employee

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

```http
DELETE /api/v1/employees/{id}
```

The employee record is soft-deleted instead of physically removed from the database.

---

## Error Handling

The application provides centralized exception handling with consistent API responses.

| HTTP Status | Description |
|---|---|
| 400 Bad Request | Invalid request or validation failure |
| 404 Not Found | Employee does not exist or is not active |
| 409 Conflict | Duplicate email or database constraint conflict |
| 500 Internal Server Error | Unexpected server-side error |

**Example error response:**

```json
{
  "statusCode": 409,
  "success": false,
  "message": "Email already exists.",
  "time": "2026-12-05T15:54:25",
  "data": null
}
```

---

## Database Design

### Employee Entity

| Field | Type | Description |
|---|---|---|
| `id` | UUID | UUIDv7 primary key |
| `name` | String | Employee name |
| `email` | String | Unique employee email |
| `position` | String | Employee position |
| `salary` | BigDecimal | Employee salary |

### Base Entity

Shared fields are inherited from `BaseEntity`.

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

Deleting an employee changes its record status instead of physically deleting the database row.

Email uniqueness is maintained across active and soft-deleted records. An email address belonging to a deleted employee cannot be reused.

### Schema Management

Hibernate schema generation is configured with `ddl-auto: update`.

This allows Hibernate to update the database schema based on entity changes. For production systems, a version-controlled database migration strategy is recommended.

---

## Demo Data

On the first application startup, the application initializes five demo employees when the employee table is empty.

These records can be used to explore the API and test employee retrieval and pagination.

---

## Docker Hub

The published application image is available here:

https://hub.docker.com/r/thihalinn13/aceplus-app

Pull command:

```bash
docker pull thihalinn13/aceplus-app:latest
```

