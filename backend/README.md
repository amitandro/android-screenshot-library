# Mobile Backend API

Spring Boot backend service for Android and iOS mobile applications.

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL (for production) or H2 (for development)

## Getting Started

### Running the Application

```bash
# Navigate to backend directory
cd backend

# Run with Maven
mvn spring-boot:run

# Or build and run JAR
mvn clean package
java -jar target/mobile-backend-1.0.0.jar
```

The API will be available at `http://localhost:8080/api`

### Health Check

```bash
curl http://localhost:8080/api/health
```

### H2 Console (Development)

Access the H2 database console at: `http://localhost:8080/api/h2-console`

## API Endpoints

- `GET /api/health` - Health check endpoint

## Configuration

Edit `src/main/resources/application.yml` to configure:
- Database connection
- Server port
- JWT settings
- Logging levels

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/example/mobilebackend/
│   │   │   ├── controller/     # REST controllers
│   │   │   ├── service/         # Business logic
│   │   │   ├── repository/     # Data access layer
│   │   │   ├── model/          # Entity models
│   │   │   ├── dto/            # Data transfer objects
│   │   │   ├── config/         # Configuration classes
│   │   │   └── security/       # Security configuration
│   │   └── resources/
│   │       └── application.yml # Application configuration
│   └── test/                   # Test files
└── pom.xml                     # Maven dependencies
```
