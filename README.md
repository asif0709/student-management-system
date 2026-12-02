# Student Management System

A full-stack Student Management System built with Java 17, Spring Boot, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate and MySQL.

## Features

- Add, view, edit and delete student records
- Search students by name, email or course
- Server-side form validation with inline error messages
- Unique email validation to prevent duplicate student records
- Responsive dashboard and student form
- MySQL persistence through Spring Data JPA
- Environment-based database credentials (no password committed)

## Technology stack

| Layer | Technology |
| --- | --- |
| Language | Java 17 |
| Backend | Spring Boot 3.5.6, Spring MVC |
| View layer | Thymeleaf, HTML5, CSS3 |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL |
| Build | Maven |

## Project structure

```text
student-management-system/
├── sql/
│   └── create-database.sql
├── src/main/java/com/asif/studentmanagement/
│   ├── StudentManagementApplication.java
│   ├── controller/StudentController.java
│   ├── model/Student.java
│   └── repository/StudentRepository.java
├── src/main/resources/
│   ├── static/style.css
│   ├── templates/student-form.html
│   ├── templates/students.html
│   └── application.properties
├── .github/workflows/ci.yml
├── Dockerfile
├── .gitignore
└── pom.xml
```

## Requirements

- JDK 17 or later
- MySQL 8.x
- Git

## Run locally

### 1. Clone the repository

```bash
git clone https://github.com/asif0709/student-management-system.git
cd student-management-system
```

### 2. Create the database and table

Run the SQL script:

```bash
mysql -u root -p < sql/create-database.sql
```

The application also uses Hibernate schema update for local development.

### 3. Configure database connection

Set the database credentials as environment variables. Do not put your real password in source files.

**Windows PowerShell:**

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC"
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = Read-Host "Enter MySQL password"
```

**Git Bash:**

```bash
export DB_URL="jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC"
export DB_USERNAME="root"
read -s -p "Enter MySQL password: " DB_PASSWORD
export DB_PASSWORD
echo
```

### 4. Start the application

If Maven is installed:

```bash
mvn spring-boot:run
```

If you have the Maven Wrapper in your local project:

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux / Git Bash:**

```bash
./mvnw spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080).

## Main routes

| Method | Route | Purpose |
| --- | --- | --- |
| GET | `/` | List students |
| GET | `/?search=asha` | Search by name, email or course |
| GET | `/students/new` | Show add form |
| POST | `/students/save` | Create or update a student |
| GET | `/students/edit/{id}` | Show edit form |
| POST | `/students/delete/{id}` | Delete a student |

## Validation

- Student name and course are required.
- Email must be valid and unique.
- Academic year must be between 1 and 6.
- Validation messages are displayed next to the relevant fields.

## Screenshots

Application screenshots will be added after capturing the application running locally.

## Security notes

- Database password is read from `DB_PASSWORD`.
- Never commit database passwords or production credentials.
- For production deployment, use a dedicated database account and a managed secrets store.
- `ddl-auto=update` is intended for this learning project; use versioned database migrations for production systems.

## Author

**Shaik Police Asif**  
GitHub: [asif0709](https://github.com/asif0709)
