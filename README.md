# 🗄️ Enterprise Cloud Relational Databases Implementation

[![Java Support](https://img.shields.io/badge/Java-25-blue.svg?style=for-the-badge&logo=java)](#)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-brightgreen.svg?style=for-the-badge&logo=spring)](#)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Relational_DB-336791.svg?style=for-the-badge&logo=postgresql)](#)
[![Maven Build](https://img.shields.io/badge/Maven-Build-orange.svg?style=for-the-badge&logo=apachemaven)](#)

> A Spring Boot REST & data-access implementation engineered for **relational database persistence** in cloud-native architectures. Built with **Spring Data JPA**, **Spring Data REST**, and **PostgreSQL**, this repository demonstrates decoupled database integration and hypermedia-driven CRUD endpoints.

---

## 📖 Architectural Context

This project is part of the **Enterprise Cloud Application (ECA)** module in the **Higher Diploma in Software Engineering (HDSE)** program at the **Institute of Software Engineering (IJSE)**. It illustrates how stateless application services connect to external relational database infrastructure (local Docker/PostgreSQL or managed cloud databases such as AWS RDS / Azure Database).

## 🎯 Implementation Objective

In a cloud-native architecture, persistent application state is externalized from the application runtime into a dedicated relational database.

**The Engineering Task:** Configure PostgreSQL connectivity, model domain entities with JPA/Lombok, expose repository resources via Spring Data REST, and verify end-to-end CRUD operations against local and cloud-hosted relational database instances.

---

## ⚙️ Technology Stack

- **Runtime Environment:** Java 25
- **Application Framework:** Spring Boot 4.2.0
- **Data Access & ORM:** Spring Data JPA (Hibernate)
- **Hypermedia REST Layer:** Spring Data REST
- **Relational Database:** PostgreSQL (`org.postgresql:postgresql`)
- **Build Automation:** Apache Maven
- **Boilerplate Reduction:** Lombok

---

## 🔌 API Interface Overview (Spring Data REST)

Spring Data REST exposes JPA repositories as RESTful hypermedia endpoints (default base path `/api` if configured, or root resource path):

| HTTP Method | Endpoint Pattern | Operation | Payload Type |
| :--- | :--- | :--- | :--- |
| `GET` | `/items` | List paginated items & HAL links | None |
| `GET` | `/items/{id}` | Fetch single item by ID | Path Variable |
| `POST` | `/items` | Create a new item record | `application/json` |
| `PUT` / `PATCH` | `/items/{id}` | Update an existing item | `application/json` |
| `DELETE` | `/items/{id}` | Delete an item by ID | Path Variable |

---

## 🚀 Initialization & Execution

**1. Start PostgreSQL (e.g., via Docker):**
```bash
docker run -d \
  --name pg-eca \
  -e POSTGRES_DB=eca_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  postgres:18.7-alpine
```

**2. Configure database properties in `src/main/resources/application.properties`:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/eca_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

**3. Build and run the Spring Boot application:**
```bash
./mvnw clean install
./mvnw spring-boot:run
```

---

## 🧪 Quality Assurance & Testing

Validate endpoints using `curl`, Postman, or HTTPie with `Content-Type: application/json` for write requests (`POST`, `PUT`, `PATCH`), and verify persisted rows directly in PostgreSQL.

View and import the pre-configured Postman collection:

[![Run in Postman](https://run.pstmn.io/button.svg)](https://documenter.getpostman.com/view/34588088/2sBYPwXBdM)

---

## 🆘 Support & Communication

If you run into build, JPA mapping, or database connectivity issues, start a thread in the official cohort Slack workspace.

**Access:**
🔗 [eca-ijse.slack.com](https://eca-ijse.slack.com)

---
**Lead Architect:** Shamodha Sahan | Enterprise Cloud Architecture
