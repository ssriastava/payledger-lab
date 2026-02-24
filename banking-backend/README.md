# Banking Backend (Spring Boot + Hibernate + Postgres)

This is a minimal banking backend with **Account**, **Ledger**, and **Audit** tables.

## Features
- Create Account (generates a unique **12-digit** account number)
- Send Money (creates **two** ledger entries: DEBIT for sender, CREDIT for receiver)
- Audit logs for account creation and transfers

## Tech
- Java 17
- Spring Boot (Web + Data JPA)
- Hibernate (via Spring Data JPA)
- Postgres (via Docker)

---

## Run Postgres (Docker)

```bash
cd banking-backend
docker compose up -d
```

Postgres will be available at `localhost:5432` with:
- DB: `banking`
- User: `banking`
- Password: `banking`

---

## Run the Spring Boot app

```bash
mvn spring-boot:run
```

App runs on `http://localhost:8080`.

---

## REST APIs

### 1) Create account

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Rakesh",
    "email": "rakesh@example.com",
    "phone": "9999999999"
  }'
```

Response includes `accountNumber`.

### 2) Send money (ledger entries)

```bash
curl -X POST http://localhost:8080/api/transfers \
  -H "Content-Type: application/json" \
  -d '{
    "fromAccountNumber": "123456789012",
    "toAccountNumber": "234567890123",
    "amount": 250.00
  }'
```

### Optional (helper) endpoints

- Get account:
```bash
curl http://localhost:8080/api/accounts/{accountNumber}
```

- Recent ledger entries:
```bash
curl "http://localhost:8080/api/accounts/{accountNumber}/ledger?limit=50"
```

- Recent audits:
```bash
curl "http://localhost:8080/api/accounts/{accountNumber}/audits?limit=50"
```

---

## Notes / Simplifications
- No balance table in this MVP; the ledger is the source of truth.
- No overdraft checks or locking (keep it simple). You can add these later.
