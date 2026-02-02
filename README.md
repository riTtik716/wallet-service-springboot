# Wallet Service

This project is an implementation of a high-performance wallet service designed as a technical assignment.

---

## Tech Stack

- Java 17
- Spring Boot 3
- PostgreSQL
- Liquibase
- Docker & Docker Compose
- JUnit / Spring Test

---

## Features

- Deposit / Withdraw money from wallet
- Fetch wallet balance
- ACID-safe operations
- Handles high concurrency (1000+ RPS per wallet)
- Database migrations via Liquibase
- Fully containerized setup

---

## API Endpoints

### Change Wallet Balance

**POST** `/api/v1/wallet`

```json
{
  "walletId": "UUID",
  "operationType": "DEPOSIT",
  "amount": 1000
}
```

---

## Wallet Service

## Tech Stack

- Java 17
- Spring Boot 3
- PostgreSQL
- Liquibase
- Docker & Docker Compose

---

## How to Run

```bash
git clone <https://github.com/riTtik716/wallet-service-springboot.git>
cd wallet-service-springboot
mvn clean package -DskipTests
docker-compose up -d
```

---

## Notes

- Designed to handle high concurrency with ACID guarantees
- Safe for concurrent wallet operations
- Suitable for backend system design & performance-focused
