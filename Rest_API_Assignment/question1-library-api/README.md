# Question 1 - Library Book Management API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Endpoints
- GET `/api/books` — list all books
- GET `/api/books/{id}` — get book by id
- GET `/api/books/search?title={title}` — search by title
- POST `/api/books` — add new book
- DELETE `/api/books/{id}` — delete by id

## Sample Request/Response
GET `/api/books`
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008
  }
]
```

POST `/api/books`
```json
{
  "title": "Domain-Driven Design",
  "author": "Eric Evans",
  "isbn": "978-0321125217",
  "publicationYear": 2003
}
```

Responses use proper status codes: 200, 201, 204, 404.

