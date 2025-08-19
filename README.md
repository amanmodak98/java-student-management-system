<div align="center">

# Java Student Management System

Light, modern Spring Boot + Thymeleaf application to manage students and their performance with a clean UI, charts, and CSV export.

</div>

## Features
- Dashboard: total students, average score, and recent students
- Students: searchable/sortable table, add/edit/delete, per-student marks average
- Marks: per-student marks management (subject + score)
- Reports: Chart.js visualizations with loading skeletons
- CSV export: `/students/report.csv` with student details, marks, and averages
- Polished light theme, smooth micro-animations, and toasts

## Quick start (H2 in-memory)
Prerequisites: Java 17+

```bash
# From project root
./mvnw spring-boot:run
```

Then open http://localhost:8080

Notes:
- Seed data (3 students + marks) auto-loads from `src/main/resources/data.sql`.
- Live reload is enabled via Spring Devtools during development.

## Use MySQL instead of H2
Edit `src/main/resources/application.properties` and uncomment the MySQL block:

```
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

Restart the app. Tables are created/updated by JPA (`spring.jpa.hibernate.ddl-auto=update`).

## Build a runnable JAR
```bash
./mvnw clean package
java -jar target/student-management-0.0.1-SNAPSHOT.jar
```

## CSV Export
- Endpoint: `GET /students/report.csv`
- Columns: Student ID, First Name, Last Name, Subject, Score, Average
- Proper CSV quoting and numeric formatting (two decimals)

## Tech stack
- Java 17+, Spring Boot 3 (Web, Thymeleaf, Data JPA, Validation)
- H2 for dev; MySQL optional
- Bootstrap 5, Chart.js, and custom light theme CSS

## Project structure (high-level)
- `model/Student`, `model/Mark`
- `repository/*Repository`
- `service/StudentService` (CRUD, marks, metrics, CSV)
- `controller/*Controller` (Home, Students, Marks, Reports)
- `templates/` (Thymeleaf views with a shared layout)
- `static/css/styles.css`, `static/js/app.js`
- `application.properties`, `data.sql`

## Development
- Live reload: Spring Devtools
- Validation: Bean Validation annotations, server-side error feedback
- UI: Light theme; tables, cards, forms, and toasts styled for clarity

