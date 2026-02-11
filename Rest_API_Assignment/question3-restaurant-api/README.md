# Question 3 - Restaurant Menu API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Endpoints
- GET `/api/menu` — list all items
- GET `/api/menu/{id}` — get by id
- GET `/api/menu/category/{category}` — filter by category
- GET `/api/menu/available?available=true` — filter by availability
- GET `/api/menu/search?name={name}` — search by name
- POST `/api/menu` — create item
- PUT `/api/menu/{id}/availability` — toggle availability
- DELETE `/api/menu/{id}` — delete item

## Challenge
- Sample data includes 8 items across categories.

