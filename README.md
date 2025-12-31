# College Management System

A small Spring Boot application that models a college management system with entities for Students, Professors, Subjects and Admissions. It provides REST endpoints to create and manage students, professors and subjects, and to assign subjects to students. 

NOTE: Admissions entity is present but not exposed via any endpoints. When a student is created it will automatically be added in the Admission entity and response will contain the fee details

This README documents the project, how to build/run it, and the available API endpoints with request/response schemas and examples.

---

## Tech stack

- Java (11+)
- Spring Boot
- Maven
- Lombok

(See `pom.xml` for exact dependencies.)

## Quick start

Requirements:
- JDK 11 or newer
- Maven (you can use the included Maven wrapper)

Build and run using the project-provided wrapper (from project root):

```bash
./mvnw clean package
./mvnw spring-boot:run
```

Or run the generated jar:

```bash
java -jar target/*.jar
```

The application runs on port 8080 by default (see `src/main/resources/application.properties`).

---

## Exception handling

The application has a global exception handler that maps `NoSuchElementException` to HTTP 400 (Bad Request) with the exception message as the response body.

---

## API Overview

Base URL when run in local: `http://localhost:8080`

The API is organized into three main controllers:
- StudentController (`/student`)
- ProfessorController (`/professor`)
- SubjectController (`/subject`)

Below are the available endpoints, required parameters, example requests, and response shapes.

### DTOs (request / response shapes)

StudentRequestDto
- id: Long (optional)
- name: String
- fees: Integer

StudentResponseDto
- id: Long
- name: String
- fees: Integer
- professors: List<String> (names)
- subjects: List<String> (titles)

ProfessorRequestDto
- id: Long (optional)
- title: String
- subjects: List<String>

ProfessorResponseDto
- id: Long
- title: String
- subjects: List<String>
- students: List<String> (names)

SubjectResponseDto
- id: Long
- title: String
- professorName: String
- students: List<String> (names)

AdmissionResponseDto
- id: Long
- studentName: String
- fees: Integer

---

### Student endpoints

1) Create student
- URL: POST /student/create
- Request body (application/json): `StudentRequestDto`
- Success: 201 Created, returns `StudentResponseDto`

Example:

```bash
curl -X POST http://localhost:8080/student/create \
  -H "Content-Type: application/json" \
  -d '{"name":"Alice","fees":1500}'
```

2) Get student by id
- URL: GET /student/{id}
- Success: 200 OK, returns `StudentResponseDto`
- If not found: 400 Bad Request (NoSuchElementException handled globally)

Example:

```bash
curl http://localhost:8080/student/1
```

3) Get all students
- URL: GET /student
- Success: 200 OK, returns `List<StudentResponseDto>`

Example:

```bash
curl http://localhost:8080/student
```

4) Assign a subject to a student (student learns subject)
- URL: PUT /student/learnSubject
- Query params: `studentId` (Long), `subjectId` (Long)
- Success: 200 OK (plain text message)
- Failure: 500 Internal Server Error (when assignment fails)

Example:

```bash
curl -X PUT "http://localhost:8080/student/learnSubject?studentId=1&subjectId=2"
```

5) Delete student
- URL: DELETE /student/{id}
- Success: 200 OK (plain text)
- Not found: 404 Not Found (plain text)

Example:

```bash
curl -X DELETE http://localhost:8080/student/1
```

---

### Professor endpoints

1) Create professor
- URL: POST /professor/create
- Request body (application/json): `ProfessorRequestDto`
- Success: 201 Created, returns `ProfessorResponseDto`

Example:

```bash
curl -X POST http://localhost:8080/professor/create \
  -H "Content-Type: application/json" \
  -d '{"title":"Dr. Smith","subjects":["Mathematics","Physics"]}'
```

2) Get professor by id
- URL: GET /professor/{id}
- Success: 200 OK, returns `ProfessorResponseDto`

Example:

```bash
curl http://localhost:8080/professor/1
```

3) Get all professors
- URL: GET /professor
- Success: 200 OK, returns `List<ProfessorResponseDto>`

Example:

```bash
curl http://localhost:8080/professor
```

4) Delete professor
- URL: DELETE /professor/{id}
- Success: 200 OK (plain text)
- Not found: 404 Not Found

Example:

```bash
curl -X DELETE http://localhost:8080/professor/1
```

5) Get professor with students
- URL: GET /professor/{id}/students
- Success: 200 OK, returns `ProfessorResponseDto` including `students` list

Example:

```bash
curl http://localhost:8080/professor/1/students
```

---

### Subject endpoints

1) Create subject
- URL: POST /subject/create
- Query params: `title` (String), `professorId` (Long)
- Success: 201 Created, returns `SubjectResponseDto`

Example:

```bash
curl -X POST "http://localhost:8080/subject/create?title=Algebra&professorId=1"
```

2) Get all subjects
- URL: GET /subject
- Success: 200 OK, returns `List<SubjectResponseDto>`

Example:

```bash
curl http://localhost:8080/subject
```

3) Get subject with students
- URL: GET /subject/{id}/students
- Success: 200 OK, returns `SubjectResponseDto` including `students` list

Example:

```bash
curl http://localhost:8080/subject/1/students
```

---

## Notes and next steps

- I extracted the endpoints, HTTP methods, and DTO fields from the project's controller and dto source files under `src/main/java/com/charanjeri/practice/CollegeManagementSystem/controller` and `.../dto`. If you want, I can also:
  - Add example JSON schemas for request/response bodies,
  - Generate an OpenAPI/Swagger specification and enable a Swagger UI endpoint,
  - Add integration tests that exercise the main endpoints.

If you'd like any of those, tell me which and I'll implement them.

