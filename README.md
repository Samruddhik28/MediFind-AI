# MediFind AI — Spring Boot starter

## Requirements
- JDK 21
- Maven 3.9+ (or use the IDE's Maven support)
- MySQL 8+
- Internet connection for Bootstrap and Chart.js CDN assets

## 1. Create database
Start MySQL and run:
```sql
CREATE DATABASE medifind_db;
```

## 2. Configure database password
Open `src/main/resources/application.properties` and change:
```properties
spring.datasource.password=CHANGE_ME
```
to your local MySQL password. Do not commit real passwords to source control.

## 3. Run
Import as an existing Maven project, wait for dependencies to download, then run:
`com.medifind.medicine.MediFindApplication`

Or from the project directory:
```bash
mvn spring-boot:run
```
Open `http://localhost:8080`.

## Demo accounts
- Patient: `patient` / `Patient@123`
- Pharmacy: `pharmacy` / `Pharmacy@123`
- Admin: `admin` / `Admin@123`

These accounts are in-memory demonstration accounts, not production authentication. No self-registration is included in this starter.

## Main routes
- `/` — landing page
- `/login` — login
- `/patient/dashboard` — patient home
- `/patient/search` — search stored medicine listings
- `/patient/orders` — reservations and demo PIN verification
- `/pharmacy/dashboard` — inventory, add listing, illustrative chart
- `/admin/dashboard` — platform totals and demo pharmacy verification

## Important limitations
- Demo inventory is seeded into MySQL on first startup.
- The reservation PIN is displayed to the logged-in patient as a demo; it is not sent through email/SMS.
- Stock is a stored database quantity, not live pharmacy stock.
- The pharmacy controller is a single-demo-pharmacy workflow; production must bind each pharmacy user to their own pharmacy.
- Demand chart is illustrative and not a trained Random Forest model.
- Pharmacy verification does not check government licensing.
- No medical advice, prescription validation, OCR, real GPS/map, TOPSIS, or active-ingredient substitution is implemented yet.
- Before real use, implement database-backed users, password reset, CSRF-aware UI forms, role-to-pharmacy ownership checks, audit logging, robust reservation expiry/rollback, external OTP provider, input validation, privacy/security review, and applicable healthcare/legal requirements.
