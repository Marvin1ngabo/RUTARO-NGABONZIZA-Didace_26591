# Question 5 - Task Management API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Endpoints
- GET `/api/tasks` — list all tasks
- GET `/api/tasks/{taskId}` — get by id
- GET `/api/tasks/status?completed={true|false}` — filter by completion
- GET `/api/tasks/priority/{priority}` — filter by priority
- POST `/api/tasks` — create task
- PUT `/api/tasks/{taskId}` — update task
- PATCH `/api/tasks/{taskId}/complete` — mark completed
- DELETE `/api/tasks/{taskId}` — delete task

