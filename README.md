# Mobile and Backend Project

This project contains a complete mobile and backend solution with:
- **Android** application (Kotlin)
- **iOS** application (Swift)
- **Spring Boot** backend API (Java)

## Project Structure

```
.
├── android/          # Android application
├── ios/              # iOS application
├── backend/          # Spring Boot backend API
└── README.md         # This file
```

## Prerequisites

### Android Development
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK (API level 24+)

### iOS Development
- Xcode 15.0 or later
- macOS (required for iOS development)
- CocoaPods (optional, if using pods)

### Backend Development
- JDK 17 or later
- Maven 3.6+ or Gradle 7.0+
- PostgreSQL (optional, H2 is used by default for development)

## Getting Started

### Backend (Spring Boot)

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

The API will be available at `http://localhost:8080/api/health`

### Android

1. Open Android Studio
2. Open the `android` directory as a project
3. Sync Gradle files
4. Run the app on an emulator or device

### iOS

1. Open Xcode
2. Open `ios/MobileApp/MobileApp.xcodeproj`
3. Select a simulator or device
4. Build and run (⌘R)

## API Endpoints

- `GET /api/health` - Health check endpoint

## Configuration

### Backend
Edit `backend/src/main/resources/application.properties` to configure:
- Server port
- Database connection
- CORS settings

### Android
Edit `android/app/build.gradle` to configure:
- App version
- Dependencies
- Build settings

### iOS
Edit `ios/MobileApp/MobileApp/Info.plist` to configure:
- App settings
- Permissions
- Network security

## Development

### Adding New Features

1. **Backend**: Add controllers, services, and repositories in the `backend/src/main/java/com/example/backend` package
2. **Android**: Add activities, fragments, and view models in the `android/app/src/main/java/com/example/mobile` package
3. **iOS**: Add view controllers and models in the `ios/MobileApp/MobileApp` directory

## Testing

### Backend
```bash
cd backend
mvn test
```

### Android
Run tests from Android Studio or:
```bash
cd android
./gradlew test
```

### iOS
Run tests from Xcode (⌘U) or:
```bash
cd ios
xcodebuild test -scheme MobileApp
```

## License

This project is provided as-is for development purposes.
