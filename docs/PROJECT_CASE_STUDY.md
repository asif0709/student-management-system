# CampusDesk — Project Case Study

## At a glance

**Project type:** Full-stack, server-rendered student management web application  
**Role:** Individual project  
**Backend:** Java 17, Spring Boot 3.5.6, Spring MVC  
**UI:** Thymeleaf, HTML, CSS  
**Data:** MySQL 8, Spring Data JPA, Hibernate  
**Build:** Maven  
**Source:** https://github.com/asif0709/student-management-system

## 1. Problem

Student details maintained across separate documents can become difficult to search and update consistently. CampusDesk demonstrates a centralized student directory backed by MySQL.

## 2. Solution

CampusDesk provides a browser-based interface for viewing and maintaining student records. The dashboard summarizes the number of registered students and the number matching the current search. A form supports creating and editing records, while the directory provides edit and delete actions.

## 3. Architecture

The application follows a layered Spring MVC design:

1. Thymeleaf templates render the browser interface.
2. `StudentController` receives requests and coordinates page actions.
3. `StudentRepository` uses Spring Data JPA to access records.
4. Hibernate/JPA maps the student entity to MySQL.

The current implementation is server-rendered MVC. A separate JSON REST API is a possible future extension, not part of the current implementation.

## 4. Data model

The `students` table contains:

- `id`: auto-increment primary key
- `name`: student name
- `email`: unique email address
- `course`: course or branch
- `year`: academic year, constrained to 1 through 6 in the setup SQL

## 5. Main application routes

| HTTP method | Route | Behavior |
|---|---|---|
| GET | `/` and `/students` | Render student directory |
| GET | `/?keyword=...` | Filter by name, email, or course |
| GET | `/students/new` | Render create form |
| POST | `/students/save` | Validate and save create/update |
| GET | `/students/edit/{id}` | Load an existing student into the form |
| POST | `/students/delete/{id}` | Delete a student |

## 6. Validation and error handling

- Jakarta Bean Validation is invoked with `@Valid`.
- Duplicate email values are checked before persistence.
- The database unique constraint protects email uniqueness at the data layer.
- Data-integrity failures are handled and returned as a form error.
- Missing records show a flash message and redirect to the directory.

## 7. Verification status

Verified during local run:

- Spring Boot starts successfully.
- HikariCP establishes a MySQL connection.
- The dashboard renders student records from the database.
- The delete action was demonstrated and the visible record count decreased.

Still to verify with a fresh test record:

- Add a student
- Edit a student
- Search by name, email, and course

Do not describe these remaining tests as completed until they have been exercised.

## 8. Running locally

1. Install JDK 17+, Maven, and MySQL 8.
2. Run `sql/create-database.sql` after replacing its password placeholder with a private password.
3. Set `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in the terminal.
4. Run `mvn spring-boot:run`.
5. Visit http://localhost:8080.

Detailed commands are in the repository's root [README](../README.md).

## 9. Future roadmap

- Administrator authentication and authorization
- Dedicated REST endpoints and API documentation
- Pagination and sorting
- Automated tests
- Flyway/Liquibase migrations
- Docker Compose and CI pipeline
- Deployment with environment-managed secrets

## 10. Portfolio summary

CampusDesk demonstrates practical Java backend fundamentals: Spring MVC request handling, layered application structure, Spring Data JPA persistence, relational database constraints, server-side validation, and CRUD workflows. It can be discussed as a learning project with a clear path toward API development, automated testing, and production hardening.
