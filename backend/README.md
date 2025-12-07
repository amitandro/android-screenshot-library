# Screenshot Library Backend

Spring Boot backend service for managing screenshots from Android and iOS Screenshot Library applications.

## Features

- RESTful API for screenshot metadata management
- H2 in-memory database (easily switchable to PostgreSQL)
- Spring Data JPA for data persistence
- Input validation with Bean Validation
- Global exception handling
- Swagger/OpenAPI documentation
- CORS configuration for cross-origin requests
- Comprehensive unit tests

## Technology Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (dev) / PostgreSQL (prod)
- Maven
- Lombok
- SpringDoc OpenAPI (Swagger)

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Getting Started

### Build the project

```bash
cd backend
mvn clean install
```

### Run the application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Access Swagger UI

Once the application is running, access the API documentation at:

```
http://localhost:8080/swagger-ui.html
```

### Access H2 Console

For database inspection during development:

```
http://localhost:8080/h2-console
```

**Connection Details:**
- JDBC URL: `jdbc:h2:mem:screenshotdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Screenshot Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/screenshots/upload` | Upload new screenshot metadata |
| GET | `/api/screenshots` | Get all screenshots |
| GET | `/api/screenshots/{id}` | Get screenshot by ID |
| GET | `/api/screenshots/device/{deviceId}` | Get screenshots by device |
| GET | `/api/screenshots/platform/{platform}` | Get screenshots by platform |
| GET | `/api/screenshots/date-range` | Get screenshots by date range |
| DELETE | `/api/screenshots/{id}` | Delete screenshot |
| GET | `/api/screenshots/stats/platform/{platform}` | Get platform statistics |

### Example Request

**Upload Screenshot:**

```bash
curl -X POST http://localhost:8080/api/screenshots/upload \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "device-123",
    "platform": "android",
    "timestamp": 1701964800000,
    "filePath": "/sdcard/screenshots/screenshot_001.png",
    "notes": "Login screen",
    "deviceModel": "Pixel 7",
    "osVersion": "Android 14"
  }'
```

**Get All Screenshots:**

```bash
curl http://localhost:8080/api/screenshots
```

## Configuration

Edit `src/main/resources/application.yml` to configure:

- Database connection
- Server port
- File upload limits
- Logging levels

### Switch to PostgreSQL

1. Update `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/screenshotdb
    username: your_username
    password: your_password
  jpa:
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
```

2. Ensure PostgreSQL dependency is not in test scope in `pom.xml`

## Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/pl/polidea/asl/
│   │   │   ├── config/          # Configuration classes
│   │   │   ├── controller/      # REST controllers
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exception/       # Exception handling
│   │   │   ├── model/           # JPA entities
│   │   │   ├── repository/      # Data repositories
│   │   │   ├── service/         # Business logic
│   │   │   └── ScreenshotBackendApplication.java
│   │   └── resources/
│   │       └── application.yml  # Application configuration
│   └── test/                    # Unit tests
└── pom.xml                      # Maven dependencies
```

## Testing

Run tests with:

```bash
mvn test
```

## Building for Production

Create a production-ready JAR:

```bash
mvn clean package -DskipTests
```

Run the JAR:

```bash
java -jar target/screenshot-backend-1.0.0.jar
```

## Docker Support

Create `Dockerfile`:

```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/screenshot-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:

```bash
docker build -t screenshot-backend .
docker run -p 8080:8080 screenshot-backend
```

## License

MIT License
