# FitCore Payment Backend - Spring Boot Project

## Project Structure

```
fitcore-project/
├── frontend/                          # Frontend files (HTML, CSS, JS)
│   ├── components/
│   ├── pages/
│   ├── styles/
│   └── assets/
└── backend/                           # Spring Boot backend
    ├── src/main/java/com/fitcore/payment/
    │   ├── FitcoreApplication.java   # Main application entry point
    │   ├── config/
    │   │   ├── CorsConfig.java       # CORS & ModelMapper config
    │   │   └── SwaggerConfig.java    # Swagger/OpenAPI config
    │   ├── model/                    # JPA Entity models
    │   │   ├── Member.java
    │   │   ├── Trainer.java
    │   │   ├── Payment.java
    │   │   ├── Invoice.java
    │   │   └── Discount.java
    │   ├── enums/
    │   │   ├── MemberType.java       # PREMIUM, NEW
    │   │   ├── PayeeType.java        # MEMBER, TRAINER
    │   │   ├── PaymentMethod.java    # CARD, CASH
    │   │   └── PaymentStatus.java    # PAID, PENDING
    │   ├── repository/               # Spring Data JPA Repositories
    │   │   ├── MemberRepository.java
    │   │   ├── TrainerRepository.java
    │   │   ├── PaymentRepository.java
    │   │   ├── InvoiceRepository.java
    │   │   └── DiscountRepository.java
    │   ├── service/                  # Business Logic Layer
    │   │   ├── MemberService.java
    │   │   ├── TrainerService.java
    │   │   ├── PaymentService.java
    │   │   ├── InvoiceService.java
    │   │   └── DiscountService.java
    │   ├── controller/               # REST API Controllers
    │   │   ├── PaymentController.java
    │   │   ├── InvoiceController.java
    │   │   ├── MemberController.java
    │   │   └── TrainerController.java
    │   └── dto/                      # Data Transfer Objects
    │       ├── PaymentRequestDTO.java
    │       ├── PaymentResponseDTO.java
    │       └── InvoiceDTO.java
    ├── src/main/resources/
    │   ├── application.properties
    │   └── data.sql                  # Sample data
    └── pom.xml

```

## Technology Stack

- **Language:** Java 17
- **Framework:** Spring Boot 3.2.5
- **Database:** MySQL 8.x
- **ORM:** Spring Data JPA + Hibernate
- **Build Tool:** Maven
- **API Documentation:** Swagger (springdoc-openapi)
- **Utilities:** Lombok, ModelMapper
- **CORS:** Enabled for frontend at localhost:5500

## Setup Instructions

### 1. Database Setup

Create MySQL database:
```sql
CREATE DATABASE fitcore_db;
```

Update `application.properties` with your MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fitcore_db
spring.datasource.username=root
spring.datasource.password=root
```

### 2. Build & Run

Navigate to backend folder:
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The application will:
- Start on `http://localhost:8080`
- Auto-create tables via Hibernate
- Load sample data from `data.sql`

### 3. Access Swagger UI

Open browser and navigate to:
```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

### Payments
- `POST /api/payments` - Create payment
- `GET /api/payments` - List all payments
- `GET /api/payments/{id}` - Get payment by ID
- `PUT /api/payments/{id}` - Update payment
- `DELETE /api/payments/{id}` - Delete payment
- `GET /api/payments/search?q=name` - Search by keyword
- `GET /api/payments/status/{status}` - Filter by PAID/PENDING
- `GET /api/payments/stats` - Summary statistics

### Invoices
- `POST /api/invoices/payment/{paymentId}` - Generate invoice
- `GET /api/invoices` - List all invoices
- `GET /api/invoices/payment/{paymentId}` - Get by payment ID

### Members
- `GET /api/members` - List all members
- `POST /api/members` - Create member
- `GET /api/members/{id}` - Get member by ID
- `GET /api/members/type/{type}` - Filter by PREMIUM/NEW
- `PUT /api/members/{id}` - Update member
- `DELETE /api/members/{id}` - Delete member

### Trainers
- `GET /api/trainers` - List all trainers
- `POST /api/trainers` - Create trainer
- `GET /api/trainers/{id}` - Get trainer by ID
- `PUT /api/trainers/{id}` - Update trainer
- `DELETE /api/trainers/{id}` - Delete trainer

## Business Logic

### Auto-Generate Invoice ID
Format: `INV-001`, `INV-002`, `INV-003`...
- Queries DB for last invoice number
- Auto-increments

### Auto-Calculate Discount
- **PREMIUM Members:** 10% default discount
- **NEW Members:** 0% default discount
- **Trainers:** 0% discount
- Admin can override (0%, 5%, 10%, 15%, 20%)

### Final Amount Calculation
```
finalAmount = amount - (amount × discountPercent / 100)
```

### Summary Statistics
Returns JSON with:
- `totalRevenue` - Sum of all final amounts
- `paidCount` - Count of PAID payments
- `pendingCount` - Count of PENDING payments
- `discountedCount` - Count of payments with discount > 0

## Sample Data

- **3 Premium Members:** Kasun Silva, Amaya Jayasinghe, Dilani Perera
- **2 New Members:** Nimal Perera, Ruwan Fernando
- **2 Trainers:** Chamara De Silva, Sachini Weerasinghe
- **4 Sample Payments** with varying discounts and statuses

## Next Steps

1. Test all endpoints via Swagger UI
2. Build frontend to consume these APIs
3. Implement payment gateway integration
4. Add authentication/authorization
5. Add logging and error handling

---

**Project for:** SE1020 - OOP/Java Course  
**Status:** ✅ Backend Complete & Ready for Frontend Integration
