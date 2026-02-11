# Question 2 - Student Registration API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Endpoints
- GET `/api/students` — list all students
- GET `/api/students/{studentId}` — get by id
- GET `/api/students/major/{major}` — filter by major
- GET `/api/students/filter?gpa={minGpa}` — filter by minimum GPA
- POST `/api/students` — create student
- PUT `/api/students/{studentId}` — update student

## Testing Scenarios
- Sample data includes 5 students with varied majors and GPAs.
- Filter by major `Computer Science`.
- Filter by GPA `>= 3.5`.

