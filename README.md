
# springboot-banking-security

Secure banking API demonstrating authenticated account access and transaction audit.

## Highlights
- Spring Security with HTTP Basic authentication
- Protected banking endpoints for account details and recent transactions
- Sample in-memory user with role-based access

## Endpoints
- `GET /api/accounts`
- `GET /api/accounts/{id}`
- `GET /api/accounts/transactions`

## Credentials
- `username`: customer
- `password`: SecurePass123

## Run
```bash
mvn spring-boot:run
```
