# Student Management REST API (Spring Boot)

## 1. Introduction

This project is a simple RESTful web application built with **Java** and **Spring Boot** to manage student information. It supports the four basic CRUD operations (Create, Read, Update, Delete) through REST API endpoints. Student data is stored in memory using a `HashMap`, so no database is required. All endpoints were tested using **Postman**.

**Technologies used:** Java 17+, Spring Boot 3.3.5, Spring Web, Maven, Postman.

## 2. Project Structure

```
student-api/
├── pom.xml
├── README.md
├── screenshots/
│   ├── 1_post.png
│   ├── 2_get_all.png
│   ├── 3_get_by_id.png
│   ├── 4_put.png
│   └── 5_delete.png
└── src/main/
    ├── java/com/example/student/
    │   ├── StudentApplication.java
    │   ├── model/Student.java
    │   └── controller/StudentController.java
    └── resources/application.properties
```

| File | Description |
|------|-------------|
| `StudentApplication.java` | Main class that starts the Spring Boot application |
| `Student.java` | Model class with fields: id, name, email, department, semester |
| `StudentController.java` | REST controller that handles all HTTP requests and stores students in a `HashMap` |
| `pom.xml` | Maven configuration and dependencies (Spring Web) |
| `application.properties` | Application configuration (port 8080) |

## 3. How to Run

1. Open the project in IntelliJ IDEA (open the folder containing `pom.xml`).
2. Wait for Maven to download the dependencies.
3. Run `StudentApplication.java`.
4. The API runs at `http://localhost:8080`.

Or from the terminal:

```bash
mvn spring-boot:run
```

## 4. API Endpoints

| HTTP Method | Endpoint | Description | Success Status |
|-------------|----------|-------------|----------------|
| POST | `/api/students` | Add a student | 201 Created |
| GET | `/api/students` | Get all students | 200 OK |
| GET | `/api/students/{id}` | Get student by ID | 200 OK |
| PUT | `/api/students/{id}` | Update student | 200 OK |
| DELETE | `/api/students/{id}` | Delete student | 200 OK |

**Error responses:** `404 Not Found` if the student does not exist, and `409 Conflict` if a student with the same ID already exists (POST).

**Sample JSON (request and response):**

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

## 5. Postman Testing Screenshots

### 5.1 POST: Add a student
`POST http://localhost:8080/api/students` returns **201 Created** with the new student.

![POST - Add student](screenshots/1_post.png)

### 5.2 GET: Get all students
`GET http://localhost:8080/api/students` returns **200 OK** with the list of all students.

![GET - All students](screenshots/2_get_all.png)

### 5.3 GET: Get student by ID
`GET http://localhost:8080/api/students/101` returns **200 OK** with the student whose ID is 101.

![GET - Student by ID](screenshots/3_get_by_id.png)

### 5.4 PUT: Update a student
`PUT http://localhost:8080/api/students/101` returns **200 OK**. The semester was changed from `5th` to `6th`.

![PUT - Update student](screenshots/4_put.png)

### 5.5 DELETE: Delete a student
`DELETE http://localhost:8080/api/students/101` returns **200 OK** with the message "Student deleted successfully".

![DELETE - Delete student](screenshots/5_delete.png)

## 6. Conclusion

In this assignment, a Student Management REST API was developed using Spring Boot. It covers a project setup with Maven and Spring Web, a `Student` model, a REST controller with all five required endpoints, and in-memory storage with a `HashMap`. Postman testing confirmed that all CRUD operations work correctly and return the proper HTTP status codes.

**Limitation:** Data is stored in memory, so it is lost when the application restarts. As a future improvement, a database such as MySQL or H2 with Spring Data JPA could be added for persistent storage.
