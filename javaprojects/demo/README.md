# Student Management System

A web-based Student Management System built for Chinmaya Vidyalaya, Rajapalayam.
Supports adding, viewing and deleting student records.

## Features
- Login page
- Add student details (name, age, course)
- View all students in a table
- Delete student records
- REST API backend connected to MySQL

## Tech Stack
- **Frontend:** HTML, CSS, JavaScript
- **Backend:** Java 17, Spring Boot 3.2.5 (REST API)
- **Database:** MySQL
- **Build Tool:** Maven

## Project Structure
```
demo/
 ├── src/main/java/com/example/
 │     ├── App.java            (Spring Boot main class)
 │     ├── DBConnection.java   (MySQL connection)
 │     └── StudentDAO.java     (REST API endpoints)
 ├── FRONT END/
 │     ├── login.html
 │     ├── add.html
 │     ├── view.html
 │     ├── style.css
 │     ├── script.js
 │     └── school.png
 └── pom.xml
```

## API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/students | Get all students |
| POST | /api/students | Add a student |
| PUT | /api/students/{id} | Update a student |
| DELETE | /api/students/{id} | Delete a student |

## Database Setup
Create the database and table in MySQL:

```sql
CREATE DATABASE studentdb;
USE studentdb;

CREATE TABLE student (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  age INT,
  course VARCHAR(100)
);
```

Update the MySQL username and password in `DBConnection.java`.

## How to Run
1. Start MySQL and create the database as shown above.
2. Open a terminal in the `demo` folder and run:
   ```
   mvn spring-boot:run
   ```
3. Wait for `Tomcat started on port 8080`.
4. Open `FRONT END/login.html` with Live Server in VS Code.
5. Enter any username and password to log in.

## Author
Jeya Rubika
