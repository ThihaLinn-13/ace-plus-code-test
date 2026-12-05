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

## 🐳 Docker Deployment

### Option 1: Docker Compose (Recommended)

```bash
# Build and start both PostgreSQL + App
docker compose up -d --build

# Stop and remove containers (keeps volume data)
docker compose down

# Stop and remove containers + delete database data
docker compose down -v
```

Services:
- **`db`**: `postgres:18` (port `5432`)
- **`app`**: Spring Boot jar (port `8080`), waits for DB to be healthy

Access app: `http://localhost:8080`

---

## 🛠️ Build & Run Locally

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

## 🧹 Deployment Notes

- **Build**: `mvn package -DskipTests`
- **Docker**: `docker compose up -d --build`
- **Demo/Temporary Hosting**: Render free tier (Docker web service + managed PostgreSQL)
- **Note**: Render free web service sleeps after 15 minutes of inactivity; first request after sleep may take ~30–60s.

---

## 📌 License

MIT