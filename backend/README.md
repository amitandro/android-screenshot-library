# Spring Boot Backend

REST API backend for mobile applications built with Spring Boot 3.2.0.

## Features

- RESTful API endpoints
- Spring Data JPA for database operations
- Spring Security for authentication and authorization
- JWT token support
- CORS configuration for mobile apps
- H2 database for development
- PostgreSQL support for production
- Health check endpoint
- Actuator for monitoring

## Quick Start

1. **Build the project:**
```bash
mvn clean install
```

2. **Run the application:**
```bash
mvn spring-boot:run
```

3. **Access the API:**
- API Base URL: `http://localhost:8080/api`
- Health Check: `http://localhost:8080/api/health`
- H2 Console: `http://localhost:8080/h2-console`

## Configuration

Edit `src/main/resources/application.yml` to configure:
- Database settings
- Server port
- Logging levels
- Security settings

## API Endpoints

### Health Check
- **GET** `/api/health`
- **Response:**
```json
{
  "status": "UP",
  "message": "Backend is running"
}
```

## Database

### Development (H2)
- URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)
- Console: `http://localhost:8080/h2-console`

### Production (PostgreSQL)
Update `application.yml` with your PostgreSQL connection details.

## Security

Spring Security is configured. Update security settings in `application.yml` or create a custom security configuration class.

## Building

```bash
mvn clean package
```

The JAR file will be created in `target/mobile-backend-1.0.0-SNAPSHOT.jar`

## Running the JAR

```bash
java -jar target/mobile-backend-1.0.0-SNAPSHOT.jar
```
