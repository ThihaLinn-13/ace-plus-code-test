# Project Requirements

## 1. API Endpoints
Implement the following RESTful API endpoints:

* **`GET /api/employees`** - Fetch all employee records.
* **`GET /api/employees/{id}`** - Fetch an employee by ID.
* **`POST /api/employees`** - Create a new employee. The request body should include the employee's details (`name`, `email`, `position`, `salary`).
* **`PUT /api/employees/{id}`** - Update an employee's details by ID.
* **`DELETE /api/employees/{id}`** - Delete an employee by ID.

## 2. Database
* Use **PostgreSQL** to store the employee data.
* Create a table named `employees` in the PostgreSQL database corresponding to the `Employee` entity.

## 3. Validation
* Ensure that all fields are validated before saving/updating records:
  * `name` and `position` should not be empty.
  * `salary` should be a positive number.
  * `email` should be unique.
* Handle and return appropriate HTTP status codes for success and error scenarios (e.g., `404` for not found, `400` for bad requests).

## 4. Exception Handling
* Add global exception handling to return meaningful error responses in case of invalid data or resource not found.

## 5. Technical Instructions
* Use **Spring Boot** to create the application.
* Use **JPA (Hibernate)** for PostgreSQL database interaction.
* Follow **RESTful API** best practices.