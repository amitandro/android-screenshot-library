# Mobile App with Spring Boot Backend

This project contains a complete mobile application setup with Android, iOS, and Spring Boot backend components.

## Project Structure

```
.
├── android/          # Android application (Kotlin)
├── ios/              # iOS application (Swift)
├── backend/          # Spring Boot REST API (Java)
└── README.md         # This file
```

## Prerequisites

### Backend (Spring Boot)
- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Android
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK (API 24+)
- Gradle 8.2+

### iOS
- Xcode 14.0 or later
- macOS (required for iOS development)
- CocoaPods (optional, if using pod dependencies)

## Setup Instructions

### 1. Backend Setup (Spring Boot)

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

   The backend will start on `http://localhost:8080`

4. Test the API:
   ```bash
   curl http://localhost:8080/api/health
   curl http://localhost:8080/api/hello
   ```

### 2. Android Setup

1. Open Android Studio

2. Select "Open an Existing Project"

3. Navigate to and select the `android` directory

4. Wait for Gradle sync to complete

5. Update the API base URL in `app/src/main/java/com/example/mobileapp/network/ApiService.kt`:
   - For Android Emulator: `http://10.0.2.2:8080` (already configured)
   - For Physical Device: Replace with your computer's IP address (e.g., `http://192.168.1.100:8080`)

6. Run the app on an emulator or physical device

### 3. iOS Setup

1. Open Xcode

2. Open the project:
   - File → Open
   - Navigate to `ios/MobileApp/MobileApp.xcodeproj`

3. Update the API base URL in `MobileApp/ApiService.swift`:
   - For iOS Simulator: `http://localhost:8080` (already configured)
   - For Physical Device: Replace with your computer's IP address (e.g., `http://192.168.1.100:8080`)

4. Select a simulator or connected device

5. Build and run (⌘R)

## API Endpoints

The Spring Boot backend provides the following endpoints:

- `GET /api/health` - Health check endpoint
  ```json
  {
    "status": "UP",
    "message": "Backend API is running"
  }
  ```

- `GET /api/hello` - Hello endpoint
  ```json
  {
    "message": "Hello from Spring Boot Backend!"
  }
  ```

## Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.properties` to configure:
- Server port (default: 8080)
- Database settings
- CORS settings
- Logging levels

### Android Configuration

- Minimum SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Language: Kotlin
- Build tool: Gradle

### iOS Configuration

- Minimum iOS Version: 14.0
- Language: Swift 5.0
- Deployment Target: iOS 14.0+

## Development

### Adding New API Endpoints

1. Add controller methods in `backend/src/main/java/com/example/backend/controller/ApiController.java`
2. Update the API service interfaces in both Android and iOS projects
3. Implement the API calls in the mobile apps

### Database Setup

The backend is configured to use H2 in-memory database by default. To use PostgreSQL:

1. Update `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/yourdb
   spring.datasource.username=youruser
   spring.datasource.password=yourpassword
   ```

2. Ensure PostgreSQL is running and the database exists

## Troubleshooting

### Android
- **Connection refused**: Ensure the backend is running and the IP address is correct
- **Build errors**: Clean and rebuild the project (Build → Clean Project)

### iOS
- **Connection refused**: For physical devices, ensure both devices are on the same network
- **Build errors**: Clean build folder (Product → Clean Build Folder, Shift+⌘+K)

### Backend
- **Port already in use**: Change the port in `application.properties` or stop the process using port 8080
- **Database errors**: Check database connection settings in `application.properties`

## Next Steps

- Add authentication (JWT tokens)
- Implement data models and repositories
- Add unit and integration tests
- Set up CI/CD pipeline
- Add error handling and logging
- Implement offline support in mobile apps

## License

This project is provided as-is for development purposes.
