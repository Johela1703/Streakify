# Streakify

Streakify is a Spring Boot habit tracking backend that lets users create habits, log daily completion, and view streak and dashboard metrics.

## Tech Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- PostgreSQL
- Maven

## Setup Steps

1. Clone the repository.

```bash
git clone https://github.com/Johela1703/Streakify.git
cd Streakify
```

2. Make sure PostgreSQL is running.
3. Create a database named `streakify_db`.
4. Update DB credentials in `src/main/resources/application.properties`.
5. Run the app.

```bash
./mvnw spring-boot:run
```

For Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The API starts on:

```text
http://localhost:8081
```

## DB Configuration

Current database properties in `src/main/resources/application.properties`:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/streakify_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:change-me}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Recommended for GitHub:

- Do not commit real credentials.
- Use environment variables or local overrides.
- Example using env vars:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/streakify_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}
```

## API Endpoints

Base URL: `http://localhost:8081`

### User APIs

#### Create user

`POST /users`

Request:

```json
{
  "name": "Jonah",
  "email": "jonah@example.com"
}
```

Response (201):

```json
{
  "id": 1,
  "name": "Jonah",
  "email": "jonah@example.com",
  "createdAt": "2026-03-29T11:35:27.314"
}
```

#### Get user

`GET /users/{id}`

Response (200):

```json
{
  "id": 1,
  "name": "Jonah",
  "email": "jonah@example.com",
  "createdAt": "2026-03-29T11:35:27.314"
}
```

#### Delete user

`DELETE /users/{id}`

Response (200):

```text
User deleted successfully
```

### Habit APIs

#### Create habit for user

`POST /habits/{userId}`

Request:

```json
{
  "name": "Morning Run",
  "targetDaysPerWeek": 5
}
```

Response (200):

```json
{
  "id": 1,
  "name": "Morning Run",
  "targetDaysPerWeek": 5,
  "createdAt": "2026-03-29T11:40:00.000"
}
```

#### Get all habits by user

`GET /habits/user/{userId}`

Response (200):

```json
[
  {
    "id": 1,
    "name": "Morning Run",
    "targetDaysPerWeek": 5,
    "createdAt": "2026-03-29T11:40:00.000"
  }
]
```

#### Delete habit

`DELETE /habits/{habitId}`

Response (200):

```text
Habit deleted successfully
```

### Habit Log APIs

#### Create habit log

`POST /habits/{habitId}/logs`

Request:

```json
{
  "date": "2026-03-29",
  "completed": true
}
```

Response (200):

```json
{
  "id": 10,
  "date": "2026-03-29",
  "completed": true
}
```

#### Update habit log by date

`PUT /habits/{habitId}/logs/{date}`

Example URL:

```text
PUT /habits/1/logs/2026-03-29
```

Request:

```json
{
  "completed": false
}
```

Response (200):

```json
{
  "id": 10,
  "date": "2026-03-29",
  "completed": false
}
```

#### Get logs by habit

`GET /habits/{habitId}/logs`

Response (200):

```json
[
  {
    "id": 10,
    "date": "2026-03-29",
    "completed": false
  },
  {
    "id": 9,
    "date": "2026-03-28",
    "completed": true
  }
]
```

### Streak APIs

#### Get streak by habit

`GET /streaks/{habitId}`

Response (200):

```json
{
  "currentStreak": 4,
  "longestStreak": 9
}
```

### Dashboard API

#### Get user dashboard

`GET /users/{userId}/dashboard`

Response (200):

```json
{
  "totalHabits": 3,
  "activeHabits": 3,
  "completedToday": 2,
  "currentStreaks": [
    {
      "currentStreak": 4,
      "longestStreak": 9
    },
    {
      "currentStreak": 1,
      "longestStreak": 5
    }
  ],
  "consistencyScore": 66
}
```

## Error Response Samples

Validation error (`400`):

```json
{
  "email": "Invalid email format",
  "name": "Name is required"
}
```

Custom business error (`400`):

```json
{
  "timestamp": "2026-03-29T12:10:45.100",
  "error": "Cannot log future date"
}
```

Generic server error (`500`):

```json
{
  "timestamp": "2026-03-29T12:11:05.004",
  "error": "Something went wrong"
}
```

## Screenshots

### User APIs

![Create User](Project%20Screenshot/Post%20User.png)
![Delete User](Project%20Screenshot/Delete%20user.png)

### Habit APIs

![Create Habit](Project%20Screenshot/Post%20habit.png)
![Get Habit](Project%20Screenshot/Get%20habit.png)
![Delete Habit](Project%20Screenshot/Delete%20habit.png)

### Habit Log APIs

![Create Habit Log](Project%20Screenshot/Post%20habit%20log.png)
![Update Habit Log](Project%20Screenshot/Put%20habit%20log.png)

### Streak and Dashboard

![Get Streak](Project%20Screenshot/Get%20streak.png)
![Get Dashboard](Project%20Screenshot/Get%20dashboard.png)

## Run Tests

```bash
./mvnw test
```

Windows PowerShell:

```powershell
.\mvnw.cmd test
```
