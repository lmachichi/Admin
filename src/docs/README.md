[🇬🇧 English](README.md) |
[🇫🇷 Français](README_FR.md) |
[🇧🇷 Português](README/README_PT.md) |
[🇪🇸 Español](README/README_ES.md) |
[🇨🇳 中文](README/README_ZH.md) |
[🇷🇺 Русский](README/README_RU.md) |
[🇸🇦 العربية](README/README_AR.md)

# FINTECH SaaS

**A Financial Management SaaS Platform**

FINTECH SaaS is a multi-tenant financial management platform designed to help individuals and businesses manage their financial operations through a secure and scalable application.

The project is developed using Java and Spring Boot, following a modular architecture with a focus on security, maintainability, and future scalability.

---

## 1. Project Overview

FINTECH SaaS aims to provide a centralized platform for managing financial activities.

The platform is designed to support multiple companies (tenants), with isolated data and independent user accounts.

### Main Objectives

- Manage users and authentication.
- Manage financial accounts.
- Track income and expenses.
- Organize financial transactions.
- Monitor financial performance.
- Provide dashboards and financial reports.
- Support a SaaS subscription model.

---

## 2. Technologies

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming language |
| Spring Boot 4.1.1 | Backend framework |
| Spring Data JPA | Data persistence |
| Hibernate | ORM |
| MySQL | Relational database |
| Maven | Dependency management |
| Spring Security | Application security |
| JWT | Authentication |
| BCrypt | Password hashing |
| JUnit 5 | Unit testing |
| Mockito | Mock testing |
| Postman | API testing |
| Git | Version control |

### Frontend (Planned)

- HTML5
- CSS3
- JavaScript Vanilla
- Bootstrap

### Mobile Application (Planned)

- Java
- Android XML

---

## 3. Architecture

The application follows a modular monolithic architecture with separation of responsibilities.

### Main Layers

```text
FINTECH
│
├── API
│   └── Controllers, DTOs and REST endpoints
│
├── Application
│   └── Services and business logic
│
├── Domain
│   └── Entities and business rules
│
└── Infrastructure
    └── Repositories and database access
```

### Main Modules

| Module | Responsibility |
|---|---|
| Auth | User authentication |
| Users | User management |
| Tenants | Company management |
| Security | Authentication and authorization |
| Accounts | Financial account management |
| Transactions | Financial transactions |
| Categories | Income and expense categories |
| Budgets | Budget management |
| Dashboard | Financial overview |

---

## 4. Project Structure

```text
FINTECH/
│
├── docs/
│   ├── architecture.md
│   ├── authentication.md
│   ├── users.md
│   ├── security.md
│   └── database.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/appsaaas/fintech/
│   │   │       ├── auth/
│   │   │       ├── users/
│   │   │       ├── tenants/
│   │   │       └── security/
│   │   │
│   │   └── resources/
│   │
│   └── test/
│       └── java/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 5. Features

### Implemented

- [x] User management foundation
- [x] User authentication (Login)
- [x] JWT token generation
- [x] User DTO
- [x] User Service
- [x] User Repository
- [x] User Controller
- [x] Initial automated tests
- [x] API testing with Postman

### In Development / Planned

- [ ] Complete security configuration
- [ ] Complete tenant isolation
- [ ] Role and permission management
- [ ] Password recovery
- [ ] Email verification
- [ ] Financial accounts
- [ ] Income management
- [ ] Expense management
- [ ] Financial transactions
- [ ] Categories
- [ ] Budgets
- [ ] Dashboard
- [ ] Financial reports
- [ ] SaaS subscription management
- [ ] Web application
- [ ] Android application

---

## 6. Multi-Tenancy

FINTECH SaaS uses a shared database architecture.

Each company has a unique identifier called `tenant_id`.

Business data is associated with its respective tenant.

This architecture allows multiple companies to use the same application while maintaining logical data isolation.

### Main Principles

- Each tenant has its own users.
- Each tenant accesses only its authorized data.
- Database queries must respect tenant boundaries.
- Tenant isolation is enforced on the backend.

---

## 7. Authentication and Security

The authentication system uses JSON Web Tokens (JWT).

### Authentication Flow

```text
Client
  |
  v
POST /api/auth/login
  |
  v
Validate Credentials
  |
  v
Generate JWT
  |
  v
Return Access Token
  |
  v
Access Protected Resources
```

### Security Principles

- Password hashing with BCrypt.
- JWT-based authentication.
- Protected REST endpoints.
- Tenant-based data isolation.
- Environment variables for sensitive configuration.
- HTTPS in production.

---

## 8. Database

The project uses MySQL as its relational database.

MySQL HeatWave is the planned cloud database environment.

### Main Entities

- Tenant
- User
- Account
- Category
- Transaction

The database architecture will evolve as new financial modules are implemented.

---

## 9. Getting Started

### Requirements

- Java JDK 25
- Maven Wrapper
- MySQL
- IntelliJ IDEA (recommended)
- Postman (for API testing)

### Clone the Repository

```bash
git clone YOUR_REPOSITORY_URL
```

```bash
cd FINTECH
```

### Configure Environment Variables

Configure the database connection:

```properties
DB_URL=jdbc:mysql://localhost:3306/fintech
DB_USERNAME=your_username
DB_PASSWORD=your_password
JWT_SECRET=your_secret_key
```

These values must be configured in your environment, not committed as secrets.

### Run the Application

On Windows:

```powershell
.\mvnw.cmd clean verify
```

Start the application using the appropriate Spring profile:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

Alternatively, run the generated JAR:

```powershell
java -jar target/fintech.jar --spring.profiles.active=local
```

The actual JAR filename must match the configuration in `../../pom.xml`.

---

## 10. API Testing

Postman is used to test REST API endpoints.

Example authentication endpoint:

```http
POST /api/auth/login
```

Example user endpoint:

```http
GET /api/users
```

Protected endpoints require:

```http
Authorization: Bearer YOUR_ACCESS_TOKEN
```

Refer to the API controllers for the currently implemented endpoints.

---

## 11. Documentation

Technical documentation is available in the `docs/` directory.

| File | Description |
|---|---|
| architecture.md | Application architecture |
| authentication.md | Authentication and JWT |
| users.md | User management |
| security.md | Security principles |
| database.md | Database architecture |

---

## 12. Development Roadmap

### Phase 1 — Foundation

- Project configuration.
- Modular architecture.
- Tenant foundation.
- User management.
- Authentication.
- Security.

### Phase 2 — Financial Management

- Financial accounts.
- Income management.
- Expense management.
- Transactions.
- Categories.

### Phase 3 — Financial Intelligence

- Dashboard.
- Financial statistics.
- Charts.
- Reports.
- Budget management.

### Phase 4 — SaaS Platform

- Subscription management.
- Free and premium plans.
- Payment integration.
- Tenant administration.

### Phase 5 — Applications

- Web application.
- Android application.
- Cloud deployment.
- CI/CD pipeline.

---

## 13. Development Philosophy

The project is developed progressively, focusing on complete and tested features.

Each feature should include, where applicable:

1. Domain
2. Repository
3. Service
4. Controller
5. DTO and validation
6. Unit and integration tests
7. API testing
8. Documentation

The objective is to maintain clean, understandable, maintainable, and secure code.

---

## 14. Project Status

**Status:** Active Development

**Version:** 0.1.0

**Backend:** Java 25 + Spring Boot

**Database:** MySQL

**Architecture:** Modular Monolith

---

## 15. License

This project is currently under private development.

License and distribution terms will be defined later.