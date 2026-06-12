# 💳 Personal Finance Tracker API

A RESTful backend API built with **Spring Boot** for tracking personal income and expenses. Features JWT-based authentication, PostgreSQL persistence, and clean microservice-ready architecture.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 3.2 |
| Language | Java 17 |
| Security | Spring Security + JWT |
| ORM | Hibernate / Spring Data JPA |
| Database | PostgreSQL |
| Build Tool | Maven |
| API Testing | Postman |

---

## 🚀 Features

- ✅ User Registration & Login with JWT Authentication
- ✅ Add Income / Expense transactions
- ✅ Filter by type, category, or date range
- ✅ Monthly summary (income vs expense vs savings)
- ✅ Delete transactions (owner-only)
- ✅ Input validation & global error handling
- ✅ Stateless REST API (no sessions)

---

## 📁 Project Structure

```
src/main/java/com/ramkumar/financetracker/
├── controller/        # REST endpoints
│   ├── AuthController.java
│   └── TransactionController.java
├── service/           # Business logic
│   ├── AuthService.java
│   └── TransactionService.java
├── repository/        # Database layer (JPA)
│   ├── UserRepository.java
│   └── TransactionRepository.java
├── model/             # JPA entities
│   ├── User.java
│   └── Transaction.java
├── dto/               # Request/Response DTOs
│   └── Dto.java
├── security/          # JWT logic
│   ├── JwtUtil.java
│   └── JwtAuthFilter.java
├── config/            # Spring Security config
│   └── SecurityConfig.java
└── exception/         # Global error handler
    └── GlobalExceptionHandler.java
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- PostgreSQL running locally
- Maven

### 1. Create Database
```sql
CREATE DATABASE finance_tracker;
```

### 2. Configure application.properties
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/finance_tracker
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 3. Run the app
```bash
mvn spring-boot:run
```
Server starts at: `http://localhost:8080`

---

## 📬 API Endpoints

### Auth

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login & get JWT token |

### Transactions (🔒 JWT Required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/transactions` | Add transaction |
| GET | `/api/transactions` | Get all transactions |
| GET | `/api/transactions?type=INCOME` | Filter by type |
| GET | `/api/transactions?category=Food` | Filter by category |
| GET | `/api/transactions?startDate=2024-01-01&endDate=2024-01-31` | Filter by date range |
| GET | `/api/transactions/summary?year=2024&month=6` | Monthly summary |
| DELETE | `/api/transactions/{id}` | Delete transaction |

---

## 🧪 Sample Requests

### Register
```json
POST /api/auth/register
{
  "name": "Ramkumar",
  "email": "ram@example.com",
  "password": "password123"
}
```

### Login
```json
POST /api/auth/login
{
  "email": "ram@example.com",
  "password": "password123"
}
// Response: { "token": "eyJ..." }
```

### Add Transaction
```json
POST /api/transactions
Authorization: Bearer eyJ...

{
  "type": "EXPENSE",
  "amount": 500.00,
  "category": "Food",
  "date": "2024-06-12",
  "description": "Lunch at restaurant"
}
```

### Monthly Summary Response
```json
{
  "year": 2024,
  "month": 6,
  "totalIncome": 50000.00,
  "totalExpense": 18500.00,
  "netSavings": 31500.00
}
```

---

## 📊 Database Schema

```sql
-- Users table
CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR NOT NULL,
  email VARCHAR UNIQUE NOT NULL,
  password VARCHAR NOT NULL,
  created_at TIMESTAMP
);

-- Transactions table
CREATE TABLE transactions (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT REFERENCES users(id),
  type VARCHAR NOT NULL,       -- INCOME or EXPENSE
  amount DECIMAL(10,2) NOT NULL,
  category VARCHAR NOT NULL,
  date DATE NOT NULL,
  description VARCHAR,
  created_at TIMESTAMP
);
```

---

## 👨‍💻 Author

**Ramkumar D** — Backend Developer  
[LinkedIn](https://linkedin.com/in/ramkumar27) | ramkumarndr620@gmail.com
