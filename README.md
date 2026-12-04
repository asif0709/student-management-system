# CampusDesk — Student Management System

![Java](https://img.shields.io/badge/Java-17-orange) ![Spring%20Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen) ![MySQL](https://img.shields.io/badge/Database-MySQL%208-blue) ![Build](https://img.shields.io/badge/Build-Maven-blue)

CampusDesk is a student-record management web application built with Java, Spring Boot, Thymeleaf, Spring Data JPA, Hibernate, and MySQL. It provides a simple dashboard for maintaining student records through a browser.

> **Project status:** The application has been run locally. The dashboard and student records were visibly loaded from MySQL. The delete flow was demonstrated. Add, edit, and search should be tested again before describing all operations as fully verified.

## Project overview

Educational institutions need a consistent way to keep student information organized. CampusDesk demonstrates a small, maintainable student directory where an administrator can view records, find students, and maintain student details.

### Problem statement

Managing student details in scattered spreadsheets or manually maintained lists can make it harder to find records and keep information consistent. CampusDesk brings the core student-record workflow into one web application backed by a relational database.

### Features

- Student directory with total-record and current-result counts
- Create, view, edit, and delete student records
- Search by student name, email address, or course
- Server-side form validation
- Duplicate email protection
- Responsive dashboard and add/edit form
- Environment-based database configuration

## Technology stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Application framework | Spring Boot 3.5.6 |
| Web layer | Spring MVC |
| Server-rendered UI | Thymeleaf, HTML, CSS |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Build | Maven |

## Architecture

CampusDesk uses a conventional layered Spring MVC architecture:

```text
Browser
  |
  v
Thymeleaf pages (students.html, student-form.html)
  |
  v
StudentController
  |
  v
StudentRepository (Spring Data JPA)
  |
  v
Hibernate / JPA
  |
  v
MySQL: student_management
```

- **Presentation:** Thymeleaf templates render the directory and student form.
- **Controller:** `StudentController` handles browser requests, form submissions, validation feedback, and redirects.
- **Repository:** `StudentRepository` provides persistence and query methods.
- **Database:** MySQL stores student records in the `students` table.

This version is a server-rendered Spring MVC application; it is not currently a separate REST API + React application.

## Database design

The setup script creates the `student_management` database and a `students` table.

| Column | Type | Purpose |
|---|---|---|
| `id` | BIGINT, primary key, auto-increment | Unique student identifier |
| `name` | VARCHAR(100) | Student name |
| `email` | VARCHAR(150), unique | Student email |
| `course` | VARCHAR(100) | Course or branch |
| `year` | INT | Academic year (1–6 constraint) |

The SQL setup also creates a dedicated `student_app` database account and grants it permissions on this database only. Choose your own private password in the SQL script before running it.

## MVC routes and CRUD workflow

| Method | Route | Purpose |
|---|---|---|
| GET | `/` | Display student directory |
| GET | `/students` | Display the same directory |
| GET | `/?keyword=java` | Search by name, email, or course |
| GET | `/students/new` | Display add-student form |
| POST | `/students/save` | Create or update a student |
| GET | `/students/edit/{id}` | Display edit form |
| POST | `/students/delete/{id}` | Delete a student |

### CRUD mapping

- **Create:** Submit the add-student form.
- **Read:** Load the directory from MySQL.
- **Update:** Open a student's edit form and save changes.
- **Delete:** Submit the delete action; the browser asks for confirmation.

These are Spring MVC routes that return Thymeleaf views or redirects, not REST endpoints returning JSON.

## Validation and error handling

- Form submission uses Jakarta Bean Validation through `@Valid`.
- Validation errors return the form with field-level messages.
- Duplicate email addresses are checked before saving.
- A database uniqueness constraint provides an additional duplicate guard.
- A data-integrity exception is handled and shown as an email validation message.
- Missing student IDs produce a not-found flash message and redirect to the directory.

## Screenshots and preview

- [Open the static dashboard preview](preview/dashboard-preview.html). It uses illustrative sample records and is not connected to the live database.
- The live dashboard screenshot from local testing can be added at `docs/screenshots/dashboard.png`.
- Add form, edit form, and search-result screenshots can be added in the same folder after capturing them from the running application.

The screenshot files are not yet committed to this repository. The static preview is provided until the actual captures are added.

## Run locally (Windows PowerShell)

### Prerequisites

- JDK 17 or later
- Apache Maven
- MySQL Server 8

### 1. Clone the repository

```powershell
git clone https://github.com/asif0709/student-management-system.git
cd student-management-system
```

### 2. Create the database and application account

Open MySQL as an administrator. Before running `sql/create-database.sql`, replace `CHANGE_THIS_PASSWORD` with a strong private password of your own. Then execute the script.

### 3. Configure the application

In the same PowerShell terminal where you will run Maven:

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME = "student_app"
$secure = Read-Host "Enter student_app password" -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
try { $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr) }
finally { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr) }
```

Enter the same private password chosen in the SQL setup. Do not commit passwords, `.env` files, or production credentials.

### 4. Run the application

```powershell
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

## Future improvements

These are proposed enhancements, not features currently implemented:

1. Add authentication and role-based authorization for administrators.
2. Build a dedicated REST API and API documentation.
3. Add pagination and sorting for larger student lists.
4. Add automated unit and integration tests.
5. Use Flyway or Liquibase for database schema migrations.
6. Add audit history and soft-delete support.
7. Add Docker Compose for repeatable local setup.
8. Add deployment configuration and CI checks.

## Portfolio case study

See [docs/PROJECT_CASE_STUDY.md](docs/PROJECT_CASE_STUDY.md) for a concise project explanation suitable for a Java Backend portfolio or interview discussion.

## Author

**Shaik Asif**  
GitHub: [asif0709](https://github.com/asif0709)  
Repository: [student-management-system](https://github.com/asif0709/student-management-system)
