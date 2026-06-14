# Run Instructions (Spring Cloud Gateway + Eureka)

## 1) Prerequisites
- Java 17
- Maven installed

## 2) Build
From the project root (where `pom.xml` is present):
- `mvn clean package`

## 3) Start in this order
1. **Eureka Server**
   - `mvn -pl eureka-server spring-boot:run`
   - Open: http://localhost:8761

2. **Microservices** (each in separate terminal)
   - Auth: `mvn -pl auth-service spring-boot:run`
   - User: `mvn -pl user-service spring-boot:run`
   - Wallet: `mvn -pl wallet-service spring-boot:run`
   - Payment: `mvn -pl payment-service spring-boot:run`
   - Transaction: `mvn -pl transaction-service spring-boot:run`

3. **API Gateway**
   - `mvn -pl api-gateway spring-boot:run`
   - Open/health: http://localhost:8080/actuator/health

## 4) Test routes via Gateway
Use curl (or browser):
- Auth ping:
  - `curl http://localhost:8080/api/auth/ping`
- User ping:
  - `curl http://localhost:8080/api/users/ping`
- Wallet ping:
  - `curl http://localhost:8080/api/wallet/ping`
- Payment ping:
  - `curl http://localhost:8080/api/payments/ping`
- Transaction ping:
  - `curl http://localhost:8080/api/transactions/ping`

Expected response format from each service:
- `{"service":"<service-name>","status":"ok"}`

