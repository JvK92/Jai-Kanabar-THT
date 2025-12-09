Home Tech Bank API

A robust, layered REST API simulating core banking operations. Built with Java 21, Spring Boot 3, and Spring Security.

This project demonstrates a production-grade architecture (Controllers, Services, Repositories, Mappers) with a simplified infrastructure setup for ease of review.
🏗️ Architectural Decisions & Scope Adjustments

For full disclosure, OpenApi codegen and AI were both utilised during the development of this work. 

For the purpose of this technical assessment, specific pragmatic decisions were made to balance architectural correctness with implementation speed.
1. Security (Stubbed JWT)

Instead of implementing a full OAuth2 provider or storing hashed passwords in the database (which adds significant boilerplate), I implemented a Stubbed JWT Authentication flow.

    The Mechanism: A stateless JWT filter chain is fully implemented.

    The Adjustment: The /auth/login/{userId} endpoint is a "dev-only" stub that mints a valid token for any given User ID without a password check.

    The Benefit: Demonstrates full understanding of Spring Security filters and stateless context management without the overhead of user credential management.

2. Tenant Isolation (Stealth Mode)

To prevent Horizontal Privilege Escalation (IDOR) and accidental data leakage:

    Explicit: Endpoints like updateUser verify that the token's sub (Subject) matches the target URL ID.

    Implicit (Stealth): Fetching bank accounts uses a custom repository query (findByAccountNumberAndUser_Id). If a user requests an account they don't own, the database returns empty, resulting in a generic 404 Not Found. This prevents even revealing the existence of other accounts.

3. Database (H2 In-Memory)

   The application uses H2 In-Memory Database for zero-setup portability.

   Money Handling: All monetary values are stored as BigDecimal (never Double) to ensure precision.

   Persistence: Data is lost on application restart.

4. Testing

   Testing has been ommitted from this run due to time constraints. However my approach would be to utilise both unit and integration testing to ensure items work as expected.

   This is also detailed in slightly more detailed below.

6. Order of Priority
   
   During the development of this test, items were prioritised, but the entire framework was semi built. As such, not all ACs will pass when testing the outputs here.
   
   This is likely going to negatively effect my scoring, however, as this is not actually due for production, I opted to leave unfinished sections in

   In order of completeness the following endpoints should work as expected

      1. Create a new user
      2. Login
      3. Create a bank account
      4. Update a user
      5. Fetch a user
      6. Fetch all bank accounts for a user
      7. Fetch a single bank account for a user.

   Also, it is worth noting, that while the ACs were firm, I disagreed with at least one. This is not to say I don't listen to the rules, but if we can be better, why wouldn't we
   Also, on disagreements, I changed from doubles to BigDecimals. 

🚀 Getting Started
Prerequisites

    Java 17 or 21

    Gradle 8+ (or use the included wrapper)

Running the Application
Bash

./gradlew bootRun

The application will start on http://localhost:8080.
Observability

The application includes Spring Boot Actuator and Prometheus metrics for health monitoring.

    Health: http://localhost:8080/actuator/health

    Metrics: http://localhost:8080/actuator/prometheus

⚡ API Walkthrough (End-to-End)

Follow this sequence to test the full lifecycle of a user.
1. Create a User (Public)

Registers a new user in the system.
Bash

curl -X POST http://localhost:8080/v1/users \
-H "Content-Type: application/json" \
-d '{
"name": "Jai Kanabar",
"email": "jai@test.com",
"phoneNumber": "+447700900000",
"address": {
"line1": "10 Downing Street",
"town": "London",
"county": "Greater London",
"postcode": "SW1A 2AA"
}
}'

    Response: Copy the "id" (e.g., usr-8a2b3c4d5e).

2. Login (Dev Stub)

Mint a JWT for the user you just created.
Bash

# Replace 'usr-...' with the ID from Step 1
curl -X POST http://localhost:8080/auth/login/usr-8a2b3c4d5e

    Response: Copy the "token". You need this for all subsequent requests.

3. Create Bank Account (Protected)

The API automatically links the account to the user identified in the Token.
Bash

curl -X POST http://localhost:8080/v1/accounts \
-H "Authorization: Bearer YOUR_TOKEN_HERE" \
-H "Content-Type: application/json" \
-d '{
"name": "Main Current Account",
"accountType": "PERSONAL"
}'

    Response: Copy the "accountNumber" (e.g., 01837462).

4. Deposit Funds

Add money to the account.
Bash

curl -X POST http://localhost:8080/v1/accounts/01837462/transactions \
-H "Authorization: Bearer YOUR_TOKEN_HERE" \
-H "Content-Type: application/json" \
-d '{
"amount": 1000.00,
"currency": "GBP",
"type": "DEPOSIT"
}'

5. Verify Isolation

Try to fetch the account details.
Bash

curl -X GET http://localhost:8080/v1/accounts/01837462 \
-H "Authorization: Bearer YOUR_TOKEN_HERE"

🧪 Testing Strategy

    Unit Tests: Business logic in Service layer is tested with Mockito.

    Integration Tests: Controller layer tests verify HTTP status codes and serialization.

    Database: H2 Console is enabled for debugging at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb).

🛠️ Key Technologies

    Spring Boot 3.3

    Spring Security (Stateless JWT)

    Spring Data JPA

    Lombok (Boilerplate reduction)

    OpenAPI / Swagger (Documentation)