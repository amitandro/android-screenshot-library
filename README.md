# Mobile Application Project

A full-stack mobile application project with Android, iOS, and Spring Boot backend.

## Project Structure

```
.
├── android/          # Android application (Kotlin)
├── ios/              # iOS application (Swift)
└── backend/          # Spring Boot REST API backend
```

## Prerequisites

### Backend
- Java 17 or higher
- Maven 3.6+
- PostgreSQL (for production) or H2 (for development)

### Android
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24+
- Kotlin 1.9.20+

### iOS
- Xcode 15.0 or later
- macOS with iOS SDK 15.0+
- Swift 5.0+

## Getting Started

### Backend Setup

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

The backend will be available at `http://localhost:8080`

4. Test the health endpoint:
```bash
curl http://localhost:8080/api/health
```

### Android Setup

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to the `android` directory
4. Wait for Gradle sync to complete
5. Run the app on an emulator or physical device

**Note**: Update the `BASE_URL` in `ApiService.kt` if your backend is running on a different IP address. For Android emulator, use `10.0.2.2` instead of `localhost`.

### iOS Setup

1. Open Xcode
2. Open `ios/MobileApp/MobileApp.xcodeproj`
3. Select a simulator or connected device
4. Build and run (⌘R)

**Note**: Update the `baseURL` in `ApiService.swift` if your backend is running on a different IP address. For iOS simulator, `localhost` works fine.

## API Endpoints

### Health Check
- **GET** `/api/health`
- Returns: `{ "status": "UP", "message": "Backend is running" }`

## Development

### Backend Features
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security (configured)
- H2 Database (development)
- PostgreSQL support (production)
- JWT authentication support
- CORS configured for mobile apps

### Android Features
- Kotlin
- Material Design Components
- Retrofit for API calls
- Coroutines for async operations
- ViewBinding and DataBinding
- Navigation Component

### iOS Features
- Swift 5.0+
- UIKit
- Swift Concurrency (async/await)
- URLSession for networking
- Modern iOS architecture

## Configuration

### Backend Configuration
Edit `backend/src/main/resources/application.yml` to configure:
- Database connection
- Server port
- Logging levels
- Security settings

### Android Configuration
- Update `app/build.gradle.kts` for dependencies
- Modify `AndroidManifest.xml` for permissions
- Update API base URL in `ApiService.kt`

### iOS Configuration
- Update `Info.plist` for app settings
- Modify `ApiService.swift` for API base URL
- Configure build settings in Xcode project

## Building for Production

### Backend
```bash
cd backend
mvn clean package
java -jar target/mobile-backend-1.0.0-SNAPSHOT.jar
```

### Android
1. Build release APK:
```bash
cd android
./gradlew assembleRelease
```

2. Build release AAB:
```bash
./gradlew bundleRelease
```

### iOS
1. Archive in Xcode: Product → Archive
2. Distribute via App Store Connect or TestFlight

## Testing

### Backend Tests
```bash
cd backend
mvn test
```

### Android Tests
```bash
cd android
./gradlew test
./gradlew connectedAndroidTest
```

### iOS Tests
Run tests in Xcode: ⌘U

## Contributing

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Submit a pull request

## License

[Add your license here]

## Support

For issues and questions, please open an issue in the repository.
