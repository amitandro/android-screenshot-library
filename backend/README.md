# Mobile Backend API

Spring Boot backend service for Android and iOS mobile applications.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL (for production) or H2 (for development)

## Getting Started

### Development Mode

1. Clone the repository
2. Navigate to the backend directory:
   ```bash
   cd backend
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

4. The API will be available at `http://localhost:8080`

### API Endpoints

- `GET /api/v1/health` - Health check endpoint
- `GET /api/v1/hello` - Hello world endpoint

### Database

- **Development**: H2 in-memory database (accessible at `/h2-console`)
- **Production**: PostgreSQL (configure in `application-prod.properties`)

### Building

```bash
mvn clean package
```

### Running Tests

```bash
mvn test
```

## Configuration

- `application.properties` - Development configuration
- `application-prod.properties` - Production configuration

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/example/mobilebackend/
│   │   │   ├── MobileBackendApplication.java
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   └── model/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
└── pom.xml
```
