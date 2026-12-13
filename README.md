# Student Management REST API (Spring Boot)

Run: `mvn spring-boot:run` (or run StudentApplication in IntelliJ). Base URL: http://localhost:8080/api/students

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /api/students | Add a student |
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get student by ID |
| PUT | /api/students/{id} | Update student |
| DELETE | /api/students/{id} | Delete student |

Sample body:
{"id":101,"name":"Rahim Ahmed","email":"rahim@gmail.com","department":"CSE","semester":"5th"}
