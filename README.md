# FitCore Payment & Discount Management — Backend

## Overview
REST API backend for the FitCore gym management system. Handles payment processing, invoice generation, member/trainer management, and discount logic.

## System Architecture
```text
Frontend (HTML/JS)
      ↓  HTTP REST
Controller Layer
      ↓
Service Layer (Business Logic)
      ↓
Repository Layer (Spring Data JPA)
      ↓
MySQL Database
```

## Project Structure
```text
fitcore-payment-backend/
├── README.md                                # Project documentation
├── .gitignore                               # Git ignore rules for backend
├── pom.xml                                  # Maven build file and dependencies
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── fitcore/
    │   │           └── payment/
    │   │               ├── FitcoreApplication.java                # Spring Boot app entry point
    │   │               ├── config/                                 # Cross-cutting configuration classes
    │   │               │   ├── CorsConfig.java                    # CORS origin/method policy
    │   │               │   └── SwaggerConfig.java                 # OpenAPI/Swagger metadata config
    │   │               ├── controller/                             # REST controllers for API endpoints
    │   │               │   ├── PaymentController.java             # Payment CRUD/search/stats endpoints
    │   │               │   ├── InvoiceController.java             # Invoice generation/retrieval endpoints
    │   │               │   ├── MemberController.java              # Member CRUD/type filter endpoints
    │   │               │   └── TrainerController.java             # Trainer CRUD endpoints
    │   │               ├── service/                                # Business logic layer
    │   │               │   ├── PaymentService.java                # Payment lifecycle and calculations
    │   │               │   ├── InvoiceService.java                # Invoice creation and mapping
    │   │               │   ├── MemberService.java                 # Member operations
    │   │               │   ├── TrainerService.java                # Trainer operations
    │   │               │   └── DiscountService.java               # Default discount logic
    │   │               ├── repository/                             # Spring Data JPA repositories
    │   │               │   ├── PaymentRepository.java             # Payment DB access and queries
    │   │               │   ├── InvoiceRepository.java             # Invoice DB access
    │   │               │   ├── MemberRepository.java              # Member DB access
    │   │               │   └── TrainerRepository.java             # Trainer DB access
    │   │               ├── model/                                  # JPA entity classes
    │   │               │   ├── Payment.java                       # Payment entity
    │   │               │   ├── Invoice.java                       # Invoice entity
    │   │               │   ├── Member.java                        # Member entity
    │   │               │   └── Trainer.java                       # Trainer entity
    │   │               ├── dto/                                    # Request/response DTO contracts
    │   │               │   ├── PaymentRequestDTO.java             # Payment create/update payload
    │   │               │   ├── PaymentResponseDTO.java            # Payment API response model
    │   │               │   └── InvoiceDTO.java                    # Invoice API response model
    │   │               ├── enums/                                  # Domain enums
    │   │               │   ├── MemberType.java                    # PREMIUM / NEW
    │   │               │   ├── PayeeType.java                     # MEMBER / TRAINER
    │   │               │   ├── PaymentMethod.java                 # CARD / CASH
    │   │               │   └── PaymentStatus.java                 # PAID / PENDING
    │   │               └── exception/                              # Custom exceptions and handlers
    │   │                   ├── ResourceNotFoundException.java     # Resource-not-found exception type
    │   │                   └── GlobalExceptionHandler.java        # Centralized API error responses
    │   └── resources/
    │       ├── application.properties            # App/server/db configuration
    │       └── data.sql                          # Sample seed data
    └── test/
        └── java/
            └── com/
                └── fitcore/
                    └── payment/                  # Unit/integration tests
```

## Tech Stack
| Technology        | Version  | Purpose                    |
|-------------------|----------|----------------------------|
| Java              | 17       | Core language               |
| Spring Boot       | 3.x      | REST framework              |
| Spring Data JPA   | -        | ORM / database access       |
| MySQL             | 8.x      | Relational database         |
| Lombok            | -        | Reduce boilerplate code     |
| springdoc-openapi | -        | Swagger API documentation   |
| Maven             | 3.x      | Build & dependency manager  |

## Prerequisites
- Java 17 installed
- MySQL 8.x installed and running
- Maven 3.x installed
- VS Code with Extension Pack for Java

## Database Setup
1. Open MySQL Workbench or terminal
2. Run: `CREATE DATABASE fitcore_db;`
3. Update credentials in `application.properties`
4. Run the app — JPA auto-creates tables

## How to Run
1. Clone this repository
2. Open in VS Code
3. Update `src/main/resources/application.properties`:
   - `spring.datasource.username=YOUR_USERNAME`
   - `spring.datasource.password=your_password_here`
4. Run: `mvn spring-boot:run`
5. Server starts at: `http://localhost:8080`
6. API docs at: `http://localhost:8080/swagger-ui.html`

## API Endpoints Reference

### Payments
| Method | Endpoint                      | Description              |
|--------|-------------------------------|--------------------------|
| GET    | /api/payments                 | Get all payments          |
| POST   | /api/payments                 | Create new payment        |
| GET    | /api/payments/{id}            | Get payment by ID         |
| PUT    | /api/payments/{id}            | Update payment            |
| DELETE | /api/payments/{id}            | Delete payment            |
| GET    | /api/payments/search?q=name   | Search by member name     |
| GET    | /api/payments/stats           | Dashboard summary stats   |
| GET    | /api/payments/status/{status} | Filter PAID or PENDING    |

### Invoices
| Method | Endpoint                        | Description            |
|--------|---------------------------------|------------------------|
| GET    | /api/invoices                   | All invoices           |
| GET    | /api/invoices/{id}              | Single invoice         |
| GET    | /api/invoices/payment/{payId}   | Invoice by payment ID  |

### Members
| Method | Endpoint                   | Description             |
|--------|----------------------------|-------------------------|
| GET    | /api/members               | All members             |
| POST   | /api/members               | Create member           |
| GET    | /api/members/{id}          | Single member           |
| GET    | /api/members/type/PREMIUM  | All premium members     |
| GET    | /api/members/type/NEW      | All new members         |

### Trainers
| Method | Endpoint           | Description      |
|--------|--------------------|------------------|
| GET    | /api/trainers      | All trainers     |
| POST   | /api/trainers      | Create trainer   |
| GET    | /api/trainers/{id} | Single trainer   |

## Business Rules
- Premium members receive 10% discount by default
- New members receive 0% discount by default
- Invoice IDs are auto-generated: INV-001, INV-002...
- Final amount = original amount × (1 - discountPercent/100)
- Payment status: PAID or PENDING
- Payment methods: CARD or CASH
- Payee types: MEMBER or TRAINER

## CORS Configuration
Allowed origins: http://localhost:5500, http://127.0.0.1:5500  
Allowed methods: GET, POST, PUT, DELETE, OPTIONS

## Sample Data
- Premium members (3): Kasun Silva, Amaya Jayasinghe, Dilani Perera
- New members (2): Nimal Perera, Ruwan Fernando
- Trainers (2): Chamara De Silva, Sachini Weerasinghe
- Sample payments (4): INV-001, INV-002, INV-003, INV-004

## Running Tests
`mvn test`

## Contributors
Group 21 — SE1020 OOP Project 2025

## License
MIT
