
# Student Management System

A RESTful Student Management System developed using Java, Spring Boot, Spring Data JPA, and PostgreSQL.

## Project Overview

The Student Management System is a backend application that provides REST APIs to manage student records. It supports creating, retrieving, updating, deleting, searching, pagination, and sorting of student data.

## Technologies Used

- Java 24
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- REST API
- Bean Validation
- Postman
- Git & GitHub

## Features

- Create a new student record
- Retrieve all students
- Retrieve student by ID
- Update student details
- Delete student records
- Search students by name
- Search students by email
- Pagination and sorting
- DTO-based request and response handling
- Manual DTO mapping
- Input validation
- Global exception handling
- RESTful API architecture

## API Endpoints

Base URL: `/api/v1/student`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/save` | Create student |
| GET | `/getall` | Get all students |
| GET | `/get/{id}` | Get student by ID |
| PUT | `/update/{id}` | Update student |
| DELETE | `/delete/{id}` | Delete student |
| GET | `/page` | Pagination and sorting |
| GET | `/search/name?name=Amit` | Search by name |
| GET | `/search/email?email=gmail` | Search by email |

## Database Configuration

This project uses PostgreSQL.

Create a database named:

`studentmanagementp1`

Configure the following environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

The application reads database credentials from environment variables instead of hardcoding passwords.

## How to Run the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/parmanand-kumar47/student-management-system.git
   ```

2. Open the project in IntelliJ IDEA.

3. Configure PostgreSQL and the required environment variables.

4. Run the main application class:

   `StudentManagementApplication.java`

5. Test the REST APIs using Postman.

## Project Architecture

```text
Client (Postman)
       |
       v
StudentController
       |
       v
StudentService
       |
       v
StudentRepository
       |
       v
PostgreSQL Database
```

## Developer

**Parmanand Kumar**

GitHub: [parmanand-kumar47](https://github.com/parmanand-kumar47)
