# CampusDesk — Student Management System

Responsive student-record web application built with Java 17, Spring Boot 3.5.6, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, and MySQL.

## Features
- Add, view, edit, and delete student records
- Search by name, email, or course
- Server-side validation for required fields, email format, and academic year
- Duplicate email protection
- Dashboard with total registered students and matching search results
- Responsive directory and add/edit forms
- Environment-based database credentials

## Run locally (Windows PowerShell / VS Code)
1. Install JDK 17+, Maven, and MySQL 8.
2. In a MySQL command-line session, run \`sql/create-database.sql\`. Replace \`CHANGE_THIS_PASSWORD\` with a strong private password before running it.
3. In PowerShell at the project root, configure:

\`\`\`powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME = "student_app"
$secure = Read-Host "Enter student_app password" -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
try { $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr) }
finally { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr) }
\`\`\`

4. Run \`mvn clean package\` and \`mvn spring-boot:run\`.
5. Open http://localhost:8080.

## Routes
| Method | Route | Purpose |
|---|---|---|
| GET | \`/\` | List students |
| GET | \`/?keyword=asha\` | Search students |
| GET | \`/students/new\` | Add form |
| POST | \`/students/save\` | Create or update |
| GET | \`/students/edit/{id}\` | Edit form |
| POST | \`/students/delete/{id}\` | Delete record |

## Configuration
\`DB_URL\`, \`DB_USERNAME\`, \`DB_PASSWORD\`, and \`PORT\` are configurable environment variables. Hibernate \`ddl-auto=update\` is intended for this learning project; use schema migrations and a least-privilege database user for production.

## Preview
Open \`preview/dashboard-preview.html\` for a static visual preview with illustrative rows. The live application reads records from MySQL.

Author: **Shaik Asif** · https://github.com/asif0709