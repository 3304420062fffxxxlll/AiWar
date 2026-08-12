# AI CodeWar Backend MVP

This is the Java backend MVP for the AI programming strategy game login module.

## Tech Stack

- Java 17
- Spring Boot 3.3.5
- Spring Security
- JWT
- MyBatis-Plus
- MySQL 8
- Maven

## Project Features

- User registration
- User login
- Guest login
- JWT authentication
- `/api/auth/me` current-user endpoint
- CORS for the Next.js frontend at `http://localhost:3000`
- MySQL schema initialization
- Docker Compose for local MySQL

## Directory Structure

```txt
ai-codewar-backend-mvp
├── pom.xml
├── docker-compose.yml
├── Dockerfile
├── README.md
└── src
    └── main
        ├── java/com/codewar/arena
        │   ├── common
        │   ├── config
        │   ├── controller
        │   ├── dto
        │   ├── entity
        │   ├── enums
        │   ├── exception
        │   ├── mapper
        │   ├── security
        │   └── service
        └── resources
            ├── application.yml
            └── db
                ├── schema.sql
                └── init.sql
```

## Quick Start

### 1. Start MySQL

```bash
docker compose up -d mysql
```

This will start MySQL and create the `codewar_arena` database. The seed file is intentionally empty; create users through the register API or frontend page.

Default database settings in `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/codewar_arena
    username: root
    password: 123456
```

### 2. Run Backend

```bash
mvn spring-boot:run
```

The backend will start at:

```txt
http://localhost:8080
```

### 3. Health Check

```bash
curl http://localhost:8080/api/health
```

Expected response:

```json
{
  "success": true,
  "message": "success",
  "data": {
    "status": "UP",
    "service": "ai-codewar-backend-mvp"
  }
}
```

## API Endpoints

### Register

```http
POST /api/auth/register
Content-Type: application/json
```

Request:

```json
{
  "username": "player001",
  "email": "player001@example.com",
  "password": "123456"
}
```

### Login

```http
POST /api/auth/login
Content-Type: application/json
```

Request:

```json
{
  "email": "player001@example.com",
  "password": "123456",
  "remember": true
}
```

### Guest Login

```http
POST /api/auth/guest
```

### Get Current User

```http
GET /api/auth/me
Authorization: Bearer <accessToken>
```

### Logout

```http
POST /api/auth/logout
Authorization: Bearer <accessToken>
```

Since JWT is stateless, logout only returns success. The frontend should remove the local token.

## Frontend Integration

In the generated Next.js login project, replace the mock auth file with real requests.

Example login request:

```ts
export async function loginApi(email: string, password: string, remember: boolean) {
  const res = await fetch("http://localhost:8080/api/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ email, password, remember }),
  });

  const result = await res.json();
  if (!result.success) {
    throw new Error(result.message || "Login failed");
  }

  localStorage.setItem("accessToken", result.data.accessToken);
  return result.data;
}
```

Example authenticated request:

```ts
export async function getCurrentUser() {
  const token = localStorage.getItem("accessToken");

  const res = await fetch("http://localhost:8080/api/auth/me", {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  return res.json();
}
```

## Security Notes

For production:

1. Change `app.jwt.secret` in `application.yml`.
2. Do not expose database passwords in the code repository.
3. Use environment variables for database and JWT configuration.
4. Enable HTTPS.
5. Add refresh-token logic if long-term login is required.
6. Add rate limiting for login and registration endpoints.
7. Add email verification before allowing ranked arena access.

## API Response Format

All API responses use this format:

```json
{
  "success": true,
  "message": "success",
  "data": {},
  "timestamp": "2026-05-24T12:00:00"
}
```
