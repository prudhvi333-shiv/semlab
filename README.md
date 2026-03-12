# SupplierOrder Spring Boot Application

Spring Boot application with JPA for **SupplierOrder** entity. Package: `com.klef.fsad.exam`, database: **fsadexam**.

## Prerequisites

- Java 17+
- Maven
- MySQL server (create database: `fsadexam`)
- Postman (for API testing)

## Database Setup

1. Create MySQL database:
   ```sql
   CREATE DATABASE fsadexam;
   ```
2. Update `src/main/resources/application.properties` if needed:
   - `spring.datasource.username`
   - `spring.datasource.password`

## Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

Server runs at: **http://localhost:8080**

---

## API Endpoints (Postman Testing)

### 1. Add SupplierOrder (POST)

- **URL:** `http://localhost:8080/api/supplier-orders`
- **Method:** POST
- **Headers:** `Content-Type: application/json`
- **Body (raw JSON):**

```json
{
  "supplierOrderId": 1,
  "name": "Office Supplies Order",
  "date": "2025-03-12",
  "status": "PENDING",
  "supplierName": "ABC Supplies",
  "amount": 1500.00,
  "description": "Quarterly office supplies"
}
```

**Note:** `supplierOrderId` is **required** and must not be null. Date format: `yyyy-MM-dd`.

- **Success:** 201 Created with the saved SupplierOrder in response.

---

### 2. Get All SupplierOrders (GET)

- **URL:** `http://localhost:8080/api/supplier-orders`
- **Method:** GET
- **Success:** 200 OK with list of all SupplierOrders.

---

### 3. Get SupplierOrder by ID (GET)

- **URL:** `http://localhost:8080/api/supplier-orders/{id}`
- **Method:** GET  
- **Example:** `http://localhost:8080/api/supplier-orders/1`
- **Success:** 200 OK with single SupplierOrder; 404 if not found.

---

## Project Structure

```
com.klef.fsad.exam
├── ExamApplication.java          # Main entry
├── model/
│   └── SupplierOrder.java        # Entity (ID, Name, Date, Status, etc.)
├── repository/
│   └── SupplierOrderRepository.java
├── service/
│   └── SupplierOrderService.java
└── controller/
    └── SupplierOrderController.java
```

## Entity: SupplierOrder

| Attribute         | Type      | Required | Description                    |
|------------------|-----------|----------|--------------------------------|
| supplierOrderId  | Long      | Yes      | Manual ID, must not be null    |
| name             | String    | Yes      | Order name                     |
| date             | LocalDate | Yes      | Order date (yyyy-MM-dd)        |
| status           | String    | Yes      | e.g. PENDING, DELIVERED        |
| supplierName     | String    | No       | Supplier name                  |
| amount           | Double    | No       | Order amount                   |
| description      | String    | No       | Order description              |
