# 🛒 E-Commerce Product Catalog API (Challenge 1)

[![Java Version](https://img.shields.io/badge/Java-17%20%2F%2021-orange.svg)](https://www.oracle.com/java/technologies/downloads/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Container-blue.svg)](https://www.docker.com/)

This project consists of a robust REST API for managing an e-commerce product catalog, applying rigorous corporate architectural patterns.

---

## 🎯 Challenge Goals

- **Paradigm Adaptation:** Transitioning from dynamic/hybrid typing to Java's strict, static typing.
- **Layer Isolation:** Strict implementation of the DTO (*Data Transfer Object*) pattern to protect JPA database entities.
- **Centralized Error Handling:** Eliminating procedural `try-catch` blocks inside Controllers by using a global exception handler.
- **Data Integrity Assurance:** Rigid input payload validation using structural annotations (*Bean Validation*) and Regular Expressions (Regex).

---

## 🧱 Architecture & Project Structure

The project adopts the **Service-Repository** pattern, clearly separating the responsibilities of data transport, business logic, and persistence:

# 🛒 E-Commerce Product Catalog API (Challenge 1)

[![Java Version](https://img.shields.io/badge/Java-17%20%2F%2021-orange.svg)](https://www.oracle.com/java/technologies/downloads/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Container-blue.svg)](https://www.docker.com/)

This project consists of a robust REST API for managing an e-commerce product catalog, applying rigorous corporate architectural patterns.

---

## 🎯 Challenge Goals

- **Paradigm Adaptation:** Transitioning from dynamic/hybrid typing to Java's strict, static typing.
- **Layer Isolation:** Strict implementation of the DTO (*Data Transfer Object*) pattern to protect JPA database entities.
- **Centralized Error Handling:** Eliminating procedural `try-catch` blocks inside Controllers by using a global exception handler.
- **Data Integrity Assurance:** Rigid input payload validation using structural annotations (*Bean Validation*) and Regular Expressions (Regex).

---

## 🧱 Architecture & Project Structure

The project adopts the **Service-Repository** pattern, clearly separating the responsibilities of data transport, business logic, and persistence:

```text
src/main/java/com/example/demo/product/
├── Category.java              # Enum defining permitted product categories
├── Product.java               # JPA Entity (Database Mapping)
├── ProductController.java     # REST Endpoint (HTTP Exposure)
├── ProductRepository.java     # Persistence Interface (Spring Data JPA)
├── ProductRequestDTO.java     # Input Payload (Strict validations)
├── ProductResponseDTO.java    # Output Structure (Immutable)
├── ProductService.java        # Business Rules & Transaction Layer
└── exception/
    ├── BusinessException.java          # Business logic errors (e.g., Duplicate SKU)
    ├── ResourceNotFoundException.java  # Lookup errors (e.g., Non-existent ID)
    └── GlobalExceptionHandler.java     # Centralized exception interception (@RestControllerAdvice)
```
🛠️ Technologies & Tools Used
Java 17/21: Utilizing modern features of the language.

Spring Boot 3.x: Core framework for rapid backend development.

Spring Data JPA / Hibernate: Object-Relational Mapping (ORM) and transaction management.

Jakarta Validation: Declarative, annotation-driven data validation.

Lombok: Drastically reducing boilerplate code in entities.

MySQL 8.0 & Docker Compose: An isolated and replicable database environment.

🚀 How to Run the Project
Prerequisites
Docker and Docker Compose installed.

JDK 17 or higher.

Your IDE of choice (highly recommended: IntelliJ IDEA).

1. Spin Up the Database (MySQL in Docker)
In the root directory of the project, run the following command to start the database container in the background:
```bash
docker compose up -d
```
2. Environment Configuration
The project is already pre-configured via application.properties to connect automatically to the Docker container using these credentials:

URL: jdbc:mysql://localhost:3306/ecommerce_catalog

User: devuser

Password: devpassword

3. Run the Application
Execute the project through your IDE or via terminal using the Maven Wrapper:
```bash
./mvnw spring-boot:run
```
The API will be up and running at http://localhost:8080.
---
🔒 Implemented Business Rules
SKU Formatting: The product's stock-keeping unit identifier must strictly follow the corporate pattern AAA-1111 (validated via Regex ^[A-Z]{3}-\\d{4}$).

SKU Uniqueness: The system prevents creating or updating a product with an SKU that already exists in the database, throwing a BusinessException (HTTP 400).

Price Consistency: Product pricing is validated at entry and can never be less than or equal to zero (@Positive).

Default State: If the activation status is not explicitly provided during registration, the product defaults to Inactive (false).
---
📡 API Endpoints
| Method | Endpoint | Description | Success Status |
|--------|----------|-------------|----------------|
| GET | `/api/products` | Lists all registered products | `200 OK` |
| GET | `/api/products/{id}` | Fetches a specific product by ID | `200 OK` |
| POST | `/api/products` | Registers a new product | `201 Created` |
| PUT | `/api/products/{id}` | Updates data for an existing product | `200 OK` |
| DELETE | `/api/products/{id}` | Removes a product from the catalog | `204 No Content` |
---
🛠️ Example Input Payload (POST /api/products)
```json
{
  "name": "RGB Mechanical Keyboard",
  "description": "Blue switch mechanical keyboard, standard layout",
  "price": 299.90,
  "sku": "TEC-1234",
  "category": "Home",
  "status": true
}
```
---
🛡️ Standardized Error Handling
Thanks to the GlobalExceptionHandler, any validation or business logic failure returns a clean, structured JSON response to the API client, avoiding leaking Java stack traces.

Example Response for Validation Error (422 Unprocessable Entity):
```json
{
  "timestamp": "2026-05-20T16:30:00Z",
  "status": 422,
  "errors": {
    "sku": "SKU must follow pattern AAA-1111",
    "price": "Price must be greater than zero"
  }
}
```
Example Response for Resource Not Found (404 Not Found):
```json
{
  "timestamp": "2026-05-20T16:32:15Z",
  "status": 404,
  "error": "Product not found with id: 99"
}
```
