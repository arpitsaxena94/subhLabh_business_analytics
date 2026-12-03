# SHUBH LABH – Full Stack General Store Manager

## Stack
- Frontend: HTML, CSS, JavaScript (served by Spring Boot)
- Backend: Java 17+, Spring Boot 3.4, REST API, Spring Data JPA
- Database: MySQL 8.4

## Requirements
- JDK 17 or newer
- Maven 3.9+
- Docker Desktop (recommended for MySQL), or a local MySQL 8 server

## Run with Docker (database)
From the project folder:
```bash
docker compose up -d
```
This starts MySQL and creates database `shubh_labh`.

## Run backend + frontend
```bash
mvn spring-boot:run
```
Open: http://localhost:8080

The frontend is served from `src/main/resources/static/index.html`; it calls the REST API on the same host.

## REST API
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/records` | List all records |
| GET | `/api/records?from=2026-12-01&to=2026-12-31` | Date-filtered records |
| POST | `/api/records` | Create sale, purchase or expense |
| PUT | `/api/records/{id}` | Update record |
| DELETE | `/api/records/{id}` | Delete record |
| GET | `/api/analytics` | Summary analytics |
| GET | `/api/analytics?from=...&to=...` | Date-filtered analytics |
| GET | `/api/settings/target` | Get monthly target |
| PUT | `/api/settings/target` | Save monthly target |

### Example POST body
```json
{
  "type": "sale",
  "date": "2026-12-03",
  "category": "Grocery",
  "description": "Rice 5kg",
  "qty": 1,
  "amount": 650,
  "cost": 560,
  "mode": "UPI",
  "reference": "BILL-001",
  "notes": "Example sale"
}
```

## Database configuration
Defaults are in `src/main/resources/application.properties`.
Override with environment variables:
- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

Default local Docker credentials are for development only. Change them before production use.

## Important
This is a working starter implementation for sales, purchases, expenses, analytics and monthly target. Inventory, GST invoicing, barcode scanning, user login/roles, supplier/customer ledgers, and automated backups are not included yet. Do not expose this development server directly to the public internet without authentication, authorization, HTTPS and production security configuration.
