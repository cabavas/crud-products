# 🛒 E-Commerce Product Catalog API

[![Java Version](https://img.shields.io/badge/Java-17%20%2F%2021-orange.svg)](https://www.oracle.com/java/technologies/downloads/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Container-blue.svg)](https://www.docker.com/)

This project consists of a robust REST API for managing an e-commerce product catalog, applying rigorous corporate architectural patterns.

---

## 🎯 Challenge Goals

*   **Paradigm Adaptation:** Transitioning from dynamic/hybrid typing to Java's strict, static typing.
*   **Layer Isolation:** Strict implementation of the DTO (*Data Transfer Object*) pattern to protect JPA database entities.
*   **Centralized Error Handling:** Eliminating procedural `try-catch` blocks inside Controllers by using a global exception handler.
*   **Data Integrity Assurance:** Rigid input payload validation using structural annotations (*Bean Validation*) and Regular Expressions (Regex).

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
