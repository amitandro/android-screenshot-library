# Mobile App Backend - Spring Boot

REST API backend for the Mobile Task Manager application.

## Technologies

- **Java 17**
- **Spring Boot 3.2**
- **Spring Security** with JWT
- **Spring Data JPA**
- **H2 Database** (development)
- **PostgreSQL** (production ready)
- **Lombok**
- **SpringDoc OpenAPI**

## Quick Start

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run
```

Server runs at: http://localhost:8080

## API Documentation

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## Database

### H2 Console (Development)
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:mobileappdb`
- Username: `sa`
- Password: (empty)

### PostgreSQL (Production)
Update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/mobileapp
    username: your_username
    password: your_password
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
```

## Configuration

Key settings in `application.yml`:

```yaml
jwt:
  secret: your-secret-key  # Change in production!
  expiration: 86400000     # 24 hours

server:
  port: 8080
```

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT

### Users (Requires Authentication)
- `GET /api/users/me` - Get current user
- `PATCH /api/users/me` - Update profile

### Tasks (Requires Authentication)
- `GET /api/tasks` - List tasks (paginated)
- `POST /api/tasks` - Create task
- `GET /api/tasks/{id}` - Get task
- `PUT /api/tasks/{id}` - Update task
- `DELETE /api/tasks/{id}` - Delete task
- `PATCH /api/tasks/{id}/status` - Update status
- `GET /api/tasks/stats` - Get statistics

## Security

- JWT tokens for authentication
- BCrypt password hashing
- CORS enabled for mobile clients
- Request validation
