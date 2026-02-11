# Bonus - User Profile API

## How to Run
- Ensure JDK 17+ and Maven are installed.
- In this folder, run: `mvn spring-boot:run`

## Response Wrapper
- All responses use `ApiResponse<T>` with `success`, `message`, and `data`.

## Endpoints
- GET `/api/users` — list all profiles
- GET `/api/users/{userId}` — get profile by id
- GET `/api/users/search/username?username={username}` — search by username
- GET `/api/users/search/country/{country}` — filter by country
- GET `/api/users/search/age-range?min={min}&max={max}` — filter by age range
- POST `/api/users` — create profile
- PUT `/api/users/{userId}` — update profile
- PATCH `/api/users/{userId}/activate` — activate profile
- PATCH `/api/users/{userId}/deactivate` — deactivate profile
- DELETE `/api/users/{userId}` — delete profile

## Sample Response
```json
{
  "success": true,
  "message": "User profile created successfully",
  "data": {
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com"
  }
}
```

