# Full-Stack E-Commerce Application

A portfolio-grade e-commerce demo with a React + TypeScript frontend and a Spring Boot REST API.

## Stack
- Java 21, Spring Boot 3.3, Spring Security, Spring Data JPA, MySQL 8
- React, TypeScript, Vite
- JWT bearer authentication, BCrypt password hashing
- JUnit 5, Mockito, Spring Boot Test

## Implemented scope
- Customer registration and login
- JWT-protected customer and admin endpoints
- Product catalogue, keyword search, category filter, sorting and pagination
- Customer shopping cart
- Checkout with stock validation and transactional stock decrement
- Order history and admin order-status management
- Simulated payment confirmation (no real payment provider or money movement)

## Run locally

### 1. Start MySQL
```bash
docker compose up -d mysql
```

### 2. Start backend
```bash
cd backend
./mvnw spring-boot:run
```
On Windows PowerShell:
```powershell
.\mvnw.cmd spring-boot:run
```
If the Maven wrapper is not present, install Maven 3.9+ and run `mvn spring-boot:run`.

Backend: http://localhost:8080  
Swagger UI: http://localhost:8080/swagger-ui/index.html

### 3. Start frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5173

## Demo admin
For safety, the application does not ship with a hard-coded production admin password.
Register a normal user, then promote that account in the local database:
```sql
UPDATE users SET role = 'ADMIN' WHERE email = 'your-email@example.com';
```
Log out and log in again to receive an ADMIN token.

## Main API routes
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/admin/products`
- `PUT /api/admin/products/{id}`
- `DELETE /api/admin/products/{id}`
- `GET /api/cart`
- `POST /api/cart/items`
- `PUT /api/cart/items/{productId}`
- `DELETE /api/cart/items/{productId}`
- `POST /api/orders/checkout`
- `GET /api/orders/my`
- `GET /api/orders/{id}`
- `PATCH /api/admin/orders/{id}/status`

All monetary values are represented as `BigDecimal` and stored as `DECIMAL(12,2)`.
Checkout runs in a database transaction and performs a conditional stock decrement to avoid overselling under concurrent requests.

## Honest portfolio metrics
Do not claim API counts, latency, load-test concurrency or zero oversells until you run and record those tests yourself. Add measured results to your resume only after benchmarking a documented dataset and environment.
