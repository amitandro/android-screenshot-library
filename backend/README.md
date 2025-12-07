# Screenshot Library Backend

Spring Boot REST API for managing screenshots from Android and iOS devices.

## Features

- RESTful API endpoints
- File upload and storage
- H2 in-memory database
- Swagger/OpenAPI documentation
- CORS support for mobile clients
- Device type filtering
- Screenshot metadata management

## Requirements

- JDK 17 or later
- Maven 3.8+

## Building

```bash
mvn clean install
```

## Running

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

Once running, access the Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

API docs JSON available at:
```
http://localhost:8080/api-docs
```

## Configuration

Edit `src/main/resources/application.yml`:

```yaml
server:
  port: 8080

app:
  screenshot:
    storage-path: ./screenshots
    allowed-extensions: png,jpg,jpeg
```

## Database

The application uses H2 in-memory database by default.

### H2 Console

Access the H2 console at:
```
http://localhost:8080/h2-console
```

Connection details:
- JDBC URL: `jdbc:h2:mem:screenshotdb`
- Username: `sa`
- Password: (empty)

## API Endpoints

### Upload Screenshot
```
POST /api/screenshots/upload
Content-Type: multipart/form-data

Parameters:
- file: MultipartFile (required)
- deviceType: String (required) - ANDROID or IOS
- deviceModel: String (required)
- description: String (optional)
```

### Get All Screenshots
```
GET /api/screenshots
```

### Get Screenshot by ID
```
GET /api/screenshots/{id}
```

### Download Screenshot File
```
GET /api/screenshots/{id}/file
```

### Get Screenshots by Device Type
```
GET /api/screenshots/device/{deviceType}
```

### Get Recent Screenshots
```
GET /api/screenshots/recent
```

### Delete Screenshot
```
DELETE /api/screenshots/{id}
```

## Project Structure

```
src/
├── main/
│   ├── java/com/asl/screenshot/
│   │   ├── controller/        # REST controllers
│   │   ├── service/          # Business logic
│   │   ├── repository/       # Data access layer
│   │   ├── model/            # Entity models
│   │   └── config/           # Configuration classes
│   └── resources/
│       └── application.yml   # Application configuration
└── test/                     # Unit and integration tests
```

## Testing

Run tests:
```bash
mvn test
```

Run with coverage:
```bash
mvn clean test jacoco:report
```

## Docker Support

Build Docker image:
```bash
docker build -t screenshot-backend .
```

Run with Docker:
```bash
docker run -p 8080:8080 screenshot-backend
```

## Production Deployment

For production use:

1. Switch to a persistent database (PostgreSQL, MySQL)
2. Configure file storage (S3, local filesystem)
3. Enable HTTPS
4. Add authentication/authorization
5. Configure logging and monitoring

Example PostgreSQL configuration:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/screenshotdb
    username: your_username
    password: your_password
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
```

## Monitoring

Health check endpoint:
```
GET /actuator/health
```

## Security Considerations

- Add Spring Security for authentication
- Implement rate limiting
- Validate file types and sizes
- Sanitize file names
- Use environment variables for sensitive data
