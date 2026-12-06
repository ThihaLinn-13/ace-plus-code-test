# Ace Plus Employee API

A clean **Spring Boot Employee CRUD REST API** built with **Spring Boot 4.2.0**, **Java 25**, **PostgreSQL**, **MapStruct**, **Lombok**, **SpringDoc OpenAPI (Swagger)**, and **Spring Boot Actuator**.

---

## 🚀 Features

- **CRUD Operations** for employees (Create, Read All, Read One, Full Update, Soft Delete)
- **UUID v7** identifiers (`@UuidGenerator(VERSION_7)`)
- **Soft delete** via `recordStatus` (`1` = active, `4` = deleted)
- **Pagination** for list endpoint (`PageResponse`)
- **Validation**:
  - `name` / `position` → required, min 2 characters
  - `email` → required, valid format, unique
  - `salary` → required, positive, max 19 integer digits + 2 decimals (`BigDecimal`)
- **Generic API Response** (`ApiResponse`): `statusCode`, `success`, `message`, `time`, `data`
- **Swagger UI** + OpenAPI 3 docs
- **Actuator** endpoints: `/actuator/health`, `/actuator/info`
- **Exception handling**: 404, 400, 409, 500 with consistent JSON responses
- **Timezone-aware** timestamps (`Asia/Yangon`)
- **Demo data seeding** on first run (5 Myanmar employees)
- **Docker-ready**: `Dockerfile` + `docker-compose.yml` (Postgres + App)
- **Env file support**: `.env` loaded via Spring Dotenv
- **Flyway removed**, Hibernate `ddl-auto: update`

---

## 📁 Project Structure

```
src/main/java/com/aceplus/
├── AceplusApplication.java
├── config/
│   ├── common/
│   │   ├── OpenApiConfig.java
│   │   └── SwaggerController.java      # GET / and GET /api/swagger → Swagger UI
│   ├── entity/
│   │   └── BaseEntity.java             # id (UUID v7), createdAt, updatedAt, recordStatus
│   ├── exception/
│   │   └── GlobalExceptionHandler.java # Global error handling + timezone
│   └── response/
│       ├── ApiResponse.java            # Generic response wrapper
│       └── PageResponse.java           # Paginated response wrapper
├── employee/
│   ├── controller/
│   │   └── EmployeeController.java     # REST endpoints
│   ├── dao/
│   │   └── EmployeeDao.java            # Spring Data JPA repository
│   ├── dto/
│   │   ├── request/
│   │   │   ├── EmployeeCreateRequest.java
│   │   │   └── EmployeeUpdateRequest.java
│   │   └── response/
│   │       └── EmployeeResponse.java
│   ├── entity/
│   │   └── Employee.java
│   ├── exception/
│   │   ├── EmailAlreadyExistsException.java
│   │   └── EmployeeNotFoundException.java
│   ├── mapper/
│   │   └── EmployeeMapper.java         # MapStruct mapper
│   ├── service/
│   │   ├── DemoDataInitializer.java    # Seeds 5 Myanmar employees if table empty
│   │   ├── EmployeeService.java
│   │   └── EmployeeServiceImpl.java
├── impl/
│   └── EmployeeServiceImpl.java
```

---

## 📡 API Endpoints

Base path: `http://<host>:8080/api/v1/employees`

| Method | Endpoint | Description | Status |
|--------|----------|-------------|--------|
| `POST` | `/api/v1/employees` | Create employee | `201` + UUID |
| `GET` | `/api/v1/employees` | Get all (paginated) | `200` + PageResponse |
| `GET` | `/api/v1/employees/{id}` | Get employee by ID | `200` / `404` |
| `PUT` | `/api/v1/employees/{id}` | Full update employee | `200` / `400` / `404` / `409` |
| `DELETE` | `/api/v1/employees/{id}` | Soft delete employee | `200` / `404` |

### Example Request Body (Create / Update)

```json
{
  "name": "Aung Bo Bo",
  "email": "aungbobobo@example.com",
  "position": "Software Engineer",
  "salary": 1500.00
}
```

### Example Response

```json
{
  "statusCode": 201,
  "success": true,
  "message": "Employee created successfully",
  "time": "2026-12-05T15:54:25.950321944",
  "data": "01a24584-e0ae-7533-a4b3-4629bacd7141"
}
```

---

## 📖 API Documentation

| Path | Description |
|------|-------------|
| `http://localhost:8080/` | Redirects to Swagger UI |
| `http://localhost:8080/api/swagger` | Redirects to Swagger UI |
| `http://localhost:8080/swagger-ui.html` | Swagger UI |
| `http://localhost:8080/v3/api-docs` | OpenAPI JSON |
| `http://localhost:8080/actuator/health` | Health check |
| `http://localhost:8080/actuator/info` | App info |

---

## ⚙️ Configuration

### `.env` (project root)

```env
IPADDRESS=localhost
TIMEZONE=Asia/Yangon
POSTGRES_DB=aceplus
POSTGRES_USER=aceplus_user
POSTGRES_PASSWORD=aceplus@db
POSTGRES_PORT=5432
SERVER_PORT=8080
```

Loaded automatically via Spring Dotenv (`springboot4-dotenv`).

---

## 🐳 Run with Docker Compose (Recommended — Easy)

From the project root directory:

```bash
# Start both PostgreSQL + App in one command
docker compose up -d
```

### What happens:
- `db` service → PostgreSQL 18 starts first
- `app` service → waits for PostgreSQL to be healthy, then runs the Spring Boot app

### Useful commands:

```bash
# Check running containers
docker compose ps

# View logs
docker compose logs -f app

# Stop containers (keeps database data)
docker compose down

# Stop containers and delete database data
docker compose down -v

# Rebuild and restart
docker compose up -d --build
```

Access the app at: `http://localhost:8080`

---

## 🐳 Run with Docker Image from Docker Hub

Pull and run the pre-built image directly (no local build needed):

### 1. Pull the image

```bash
docker pull thihalinn13/aceplus-code-test:latest
```

### 2. Run the container

```bash
docker run -d --name aceplus \
  -p 8080:8080 \
  -e POSTGRES_DB=aceplus \
  -e POSTGRES_USER=aceplus_user \
  -e POSTGRES_PASSWORD=aceplus@db \
  -e SERVER_PORT=8080 \
  -e TZ=Asia/Yangon \
  -v aceplus-all-data:/var/lib/postgresql \
  thihalinn13/aceplus-code-test:latest
```

### 3. Verify it's running

```bash
docker ps
```

Access the app at: `http://localhost:8080`

---

## 🛠️ Build & Run Locally (from source)

```bash
# Build the jar (no database needed)
mvn package -DskipTests

# Run locally (PostgreSQL must be running on localhost:5432)
mvn spring-boot:run
# or
java -jar target/aceplus-0.0.1-SNAPSHOT.jar
```

---

## 🧪 Demo Data

On first startup, if the `employees` table is empty, **5 demo employees** are seeded automatically:

| Name | Email | Position | Salary |
|------|-------|----------|--------|
| Aung Bo Bo | aungbobobo@example.com | Software Engineer | 1500.00 |
| Hla Hla Thiha | hlahlaththa@example.com | Software Engineer | 1500.00 |
| Aung Ko | aungko@example.com | Software Engineer | 1500.00 |
| Thiri Khaing | thirikhahing@example.com | Software Engineer | 1500.00 |
| Kyaw Zin | kyawzin@example.com | Software Engineer | 1500.00 |

---

## 🔐 Email Uniqueness with Soft Delete

Soft delete sets `recordStatus = 4` instead of removing the row. Because the deleted row still exists, its `email` stays in the table — so re-creating an employee with that same email triggers **"email already exists"** unless you handle it.

Your company can pick either flow below (and change it later based on policy):

| Option | Behavior | Best when |
|--------|----------|-----------|
| **A — Reuse email** | Email is unique only among **active** employees (`recordStatus = 1`). Soft-deleted emails are freed, so you can create a new employee with the same email. | You want deleted employees' emails to be reusable. |
| **B — Keep unique** | Email stays unique across **all** rows (active + deleted). A soft-deleted employee's email can never be reused. | You never want to reuse a departed employee's email (audit/compliance). |

### Current implementation
This project uses **Option B** by default — `email` is unique across **all** rows (active + deleted), so a soft-deleted employee's email cannot be reused. To reuse emails, switch to Option A below.

### To switch to Option B (company policy)
- Remove the partial index (`WHERE record_status = 1`) and make the email constraint cover all rows, OR
- Keep `unique = true` on the `email` column and do not exclude `recordStatus = 4` rows in the uniqueness check.

> **Note:** Update this flow to match your company's policy. Both options are valid — choose the one that fits your data-retention and audit requirements, then keep the README and code consistent.

---

## 🏗️ Tech Stack

| Component | Version |
|-----------|---------|
| Spring Boot | 4.2.0 |
| Java | 25 |
| Maven | 3.x |
| PostgreSQL | 18 |
| Spring Data JPA | Hibernate 7.4.15 |
| MapStruct | 1.6.3 |
| Lombok | Latest |
| SpringDoc OpenAPI | 3.2.1 |
| Spring Boot Actuator | Included |
| Spring Dotenv (Boot 4) | 5.1.0 |

---

## 📌 License

MIT