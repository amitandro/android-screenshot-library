# Mobile App Backend - Spring Boot

A RESTful API backend service for mobile applications (Android & iOS) built with Spring Boot, Spring Security, and JWT authentication.

## Features

- ✅ RESTful API endpoints
- ✅ JWT-based authentication
- ✅ Spring Security integration
- ✅ JPA/Hibernate with H2 (dev) and MySQL (prod) support
- ✅ User management
- ✅ Post management (CRUD operations)
- ✅ Role-based access control
- ✅ Swagger/OpenAPI documentation
- ✅ Exception handling
- ✅ CORS configuration for mobile apps

## Technology Stack

- **Java**: 17
- **Spring Boot**: 3.2.0
- **Spring Security**: JWT authentication
- **Spring Data JPA**: Database operations
- **H2 Database**: Development
- **MySQL**: Production
- **Lombok**: Reduce boilerplate code
- **SpringDoc OpenAPI**: API documentation
- **Maven**: Build tool

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/mobile/app/
│   │   │   ├── config/           # Configuration classes
│   │   │   ├── controller/       # REST controllers
│   │   │   ├── dto/              # Data Transfer Objects
│   │   │   ├── entity/           # JPA entities
│   │   │   ├── exception/        # Custom exceptions
│   │   │   ├── repository/       # Data repositories
│   │   │   ├── security/         # Security components
│   │   │   ├── service/          # Business logic
│   │   │   └── MobileBackendApplication.java
│   │   └── resources/
│   │       ├── application.yml
│   │       └── application-prod.yml
│   └── test/
└── pom.xml
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL (for production)

### Installation

1. Clone the repository
2. Navigate to the backend directory:
   ```bash
   cd backend
   ```

3. Build the project:
   ```bash
   mvn clean install
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The server will start on `http://localhost:8080`

### Running with Production Profile

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

Make sure to configure MySQL database and update credentials in `application-prod.yml` or via environment variables:
- `DB_USERNAME`
- `DB_PASSWORD`

## API Documentation

Once the application is running, access the Swagger UI at:
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **API Docs**: http://localhost:8080/api/v3/api-docs

### H2 Console (Development Only)

Access H2 console at: http://localhost:8080/api/h2-console
- JDBC URL: `jdbc:h2:mem:mobiledb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Users
- `GET /api/users` - Get all users (authenticated)
- `GET /api/users/{id}` - Get user by ID (authenticated)
- `GET /api/users/me` - Get current user profile (authenticated)

### Posts
- `POST /api/posts` - Create new post (authenticated)
- `GET /api/posts` - Get all posts (authenticated)
- `GET /api/posts/published` - Get published posts (authenticated)
- `GET /api/posts/{id}` - Get post by ID (authenticated)
- `GET /api/posts/user/{userId}` - Get posts by user (authenticated)
- `PUT /api/posts/{id}` - Update post (authenticated, owner only)
- `DELETE /api/posts/{id}` - Delete post (authenticated, owner only)

## Authentication

The API uses JWT (JSON Web Token) for authentication. After logging in or registering, you'll receive a token that must be included in subsequent requests.

### Example Login Request

```json
POST /api/auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "password123"
}
```

### Example Response

```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "userId": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "role": "USER"
  }
}
```

### Using the Token

Include the token in the Authorization header:

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
```

## Configuration

### JWT Configuration

Edit `application.yml` to customize JWT settings:

```yaml
jwt:
  secret: your-secret-key-here
  expiration: 86400000  # 24 hours
```

### Database Configuration

**Development (H2):**
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:mobiledb
    username: sa
    password:
```

**Production (MySQL):**
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/mobiledb
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
```

## Testing

Run tests with:
```bash
mvn test
```

## Building for Production

```bash
mvn clean package -Pprod
```

The JAR file will be created in the `target/` directory.

## Running the JAR

```bash
java -jar target/mobile-backend-1.0.0.jar
```

## License

Apache 2.0
