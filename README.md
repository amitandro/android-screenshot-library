# Screenshot Library - Multi-Platform

A comprehensive screenshot capture library with native support for Android and iOS platforms, backed by a Spring Boot REST API.

## Project Structure

```
.
├── android/           # Android application and library
├── ios/              # iOS application and library
├── backend/          # Spring Boot REST API backend
└── docs/             # Documentation (existing markdown files)
```

## Features

### Android
- Native screenshot capture without root access
- AIDL-based service architecture
- Modern Jetpack Compose UI
- Integration with backend API

### iOS
- SwiftUI-based interface
- Native screenshot capture using UIKit
- Seamless backend integration
- Photo library integration

### Backend (Spring Boot)
- RESTful API for screenshot management
- File upload and storage
- Device type filtering
- H2 in-memory database
- Swagger/OpenAPI documentation
- CORS enabled for mobile clients

## Getting Started

### Prerequisites

- **Android Development:**
  - Android Studio Arctic Fox or later
  - JDK 17
  - Android SDK API 34
  - Gradle 8.0+

- **iOS Development:**
  - Xcode 14 or later
  - iOS 15.0+
  - CocoaPods

- **Backend Development:**
  - JDK 17
  - Maven 3.8+

### Building the Android App

```bash
cd android
./gradlew build
./gradlew installDebug
```

### Building the iOS App

```bash
cd ios
pod install
# Open ScreenshotLibrary.xcworkspace in Xcode and build
```

### Running the Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### API Documentation

Once the backend is running, access the Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

## API Endpoints

### Screenshot Management

- `POST /api/screenshots/upload` - Upload a screenshot
- `GET /api/screenshots` - Get all screenshots
- `GET /api/screenshots/{id}` - Get screenshot by ID
- `GET /api/screenshots/{id}/file` - Download screenshot file
- `GET /api/screenshots/device/{deviceType}` - Get screenshots by device type
- `GET /api/screenshots/recent` - Get recent screenshots
- `DELETE /api/screenshots/{id}` - Delete screenshot

## Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.yml` to configure:
- Server port
- Database settings
- File storage path
- Maximum upload size

### Android Configuration

Edit `android/app/build.gradle` to configure:
- API base URL
- Build variants
- Dependencies

### iOS Configuration

Edit the `ScreenshotService.swift` to configure:
- API base URL
- Network settings

## Architecture

### Android Architecture
- **AIDL Service**: Background service for screenshot capture
- **Jetpack Compose**: Modern declarative UI
- **Retrofit**: HTTP client for API communication
- **Coroutines**: Asynchronous operations

### iOS Architecture
- **SwiftUI**: Declarative UI framework
- **Combine**: Reactive programming
- **URLSession**: Network requests
- **UIKit**: Screenshot capture

### Backend Architecture
- **Spring Boot 3.2**: Application framework
- **Spring Data JPA**: Data persistence
- **H2 Database**: In-memory database
- **Hibernate**: ORM
- **SpringDoc**: API documentation

## Testing

### Android Tests
```bash
cd android
./gradlew test
./gradlew connectedAndroidTest
```

### Backend Tests
```bash
cd backend
mvn test
```

## Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License.

## Documentation

For detailed documentation, see:
- [Project Home](ProjectHome.md)
- [User Guide](UserGuide.md)
- [Developer Guide](DeveloperGuide.md)
- [Usage](Usage.md)

## Support

For issues and questions, please use the GitHub issue tracker.
