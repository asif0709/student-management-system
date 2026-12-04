# CampusDesk — Student Management System

A responsive student-record management web application built with Java 17, Spring Boot 3.5.6, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, and MySQL 8.

## Features

- Create, view, edit, and delete student records
- Search students by name, email address, or course
- Server-side form validation
- Duplicate email protection
- Dashboard showing total students and filtered result count
- Responsive student directory and add/edit form
- Environment-based database configuration (no credentials committed)

## Technology stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 3.5.6, Spring MVC |
| UI | Thymeleaf, HTML, CSS |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Build | Maven |

## Prerequisites

- JDK 17 or later
- Apache Maven
- MySQL Server 8

## Run locally (Windows PowerShell)

1. Clone the repository and open its folder:

   ```powershell
   git clone https://github.com/asif0709/student-management-system.git
   cd student-management-system
   ```

2. Create the database and application user. Open MySQL as an administrator and run the SQL in `sql/create-database.sql`. **Before running it, replace `CHANGE_THIS_PASSWORD` in that file with a strong private password of your own.**

3. In the project-root PowerShell terminal, configure the connection. Enter the same password you chose in the SQL script when prompted:

   ```powershell
   $env:DB_URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
   $env:DB_USERNAME = "student_app"
   $secure = Read-Host "Enter student_app password" -AsSecureString
   $ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
   try { $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr) }
   finally { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr) }
   ```

4. Start the application:

   ```powershell
   mvn spring-boot:run
   ```

5. Open [http://localhost:8080](http://localhost:8080). The directory is also available at `/students`.

## Main routes

| Method | Route | Purpose |
|---|---|---|
| GET | `/` or `/students` | Student directory |
| GET | `/?keyword=asha` | Search by name, email, or course |
| GET | `/students/new` | Add-student form |
| POST | `/students/save` | Create or update a student |
| GET | `/students/edit/{id}` | Edit-student form |
| POST | `/students/delete/{id}` | Delete a student |

## Configuration

The application reads `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `PORT` from environment variables. Never commit real credentials or production secrets.

Hibernate `ddl-auto=update` is used for this learning project. For production, use schema migrations, a least-privilege database account, and appropriate security controls.

## Author

**Shaik Asif**  
GitHub: https://github.com/asif0709
