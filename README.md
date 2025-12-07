# Mobile Application Project

A full-stack mobile application project with Android, iOS, and Spring Boot backend.

## Project Structure

```
.
├── android/          # Android application (Kotlin)
├── ios/              # iOS application (Swift)
├── backend/          # Spring Boot REST API (Java)
└── README.md         # This file
```

## Prerequisites

### Backend
- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL (for production) or H2 (for development)

### Android
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or higher
- Android SDK (API 24 minimum, API 34 target)

### iOS
- Xcode 15.0 or later
- iOS 15.0 or later
- macOS 12.0 or later (for development)

## Quick Start

### 1. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

The API will be available at `http://localhost:8080/api`

### 2. Run Android App

```bash
cd android
# Open in Android Studio and run
# Or use Gradle
./gradlew installDebug
```

**Note**: For Android Emulator, the API URL is configured as `http://10.0.2.2:8080/api`. For physical devices, update the API base URL to your computer's IP address.

### 3. Run iOS App

1. Open `ios/MobileApp/MobileApp.xcodeproj` in Xcode
2. Select your development team in Signing & Capabilities
3. Press `Cmd + R` to build and run

**Note**: For iOS Simulator, use `http://localhost:8080/api`. For physical devices, update to your computer's IP address.

## API Endpoints

### Health Check
- **GET** `/api/health` - Check backend service status

Example response:
```json
{
  "status": "UP",
  "message": "Backend service is running"
}
```

## Development

### Backend Development

See [backend/README.md](backend/README.md) for detailed backend setup and development guide.

### Android Development

See [android/README.md](android/README.md) for detailed Android setup and development guide.

### iOS Development

See [ios/README.md](ios/README.md) for detailed iOS setup and development guide.

## Configuration

### API Base URLs

**Android** (configured in `android/app/build.gradle.kts`):
- Emulator: `http://10.0.2.2:8080/api`
- Physical Device: Update to your computer's IP (e.g., `http://192.168.1.100:8080/api`)

**iOS** (configure in network service):
- Simulator: `http://localhost:8080/api`
- Physical Device: Update to your computer's IP (e.g., `http://192.168.1.100:8080/api`)

### Backend Configuration

Edit `backend/src/main/resources/application.yml` to configure:
- Database connection
- Server port
- JWT settings
- CORS settings

## Technology Stack

### Backend
- **Spring Boot 3.2.0** - Java framework
- **Spring Data JPA** - Database access
- **Spring Security** - Authentication & authorization
- **H2/PostgreSQL** - Database
- **JWT** - Token-based authentication

### Android
- **Kotlin** - Programming language
- **Retrofit** - HTTP client
- **Coroutines** - Asynchronous programming
- **ViewModel** - Lifecycle-aware data management
- **ViewBinding** - Type-safe view references

### iOS
- **Swift 5.0** - Programming language
- **UIKit** - UI framework
- **URLSession** - Networking (can be extended with Alamofire)

## Project Status

✅ Backend structure created
✅ Android project structure created
✅ iOS project structure created
🔄 Ready for feature development

## Next Steps

1. Implement authentication endpoints in backend
2. Create data models and repositories
3. Implement API services in mobile apps
4. Add UI screens and navigation
5. Implement business logic
6. Add error handling and validation
7. Write unit and integration tests

## Contributing

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Submit a pull request

## License

[Add your license here]
