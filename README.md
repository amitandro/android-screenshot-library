# Mobile Application Project

A full-stack mobile application project with Android, iOS, and Spring Boot backend.

## Project Structure

```
.
├── android/          # Android application (Kotlin)
├── ios/              # iOS application (Swift)
├── backend/          # Spring Boot backend API (Java)
└── README.md         # This file
```

## Overview

This project consists of three main components:

1. **Android App** - Native Android application built with Kotlin
2. **iOS App** - Native iOS application built with Swift
3. **Backend API** - Spring Boot REST API server

## Prerequisites

### For Android Development
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or higher
- Android SDK (API level 24 or higher)

### For iOS Development
- Xcode 15.0 or later
- macOS 12.0 or later
- iOS 15.0 or later

### For Backend Development
- Java 17 or higher
- Maven 3.6 or higher
- PostgreSQL (for production) or H2 (for development)

## Quick Start

### 1. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

The backend will be available at `http://localhost:8080`

### 2. Run Android App

```bash
cd android
# Open in Android Studio and run
```

**Note**: Update the backend URL in `android/app/src/main/java/com/example/mobileapp/network/ApiService.kt`:
- For Android Emulator: `http://10.0.2.2:8080/`
- For Physical Device: Use your computer's IP address (e.g., `http://192.168.1.100:8080/`)

### 3. Run iOS App

```bash
cd ios
open MobileApp.xcodeproj
# Build and run in Xcode
```

**Note**: Update the backend URL in `ios/MobileApp/Network/ApiService.swift`:
- For iOS Simulator: `http://localhost:8080/`
- For Physical Device: Use your computer's IP address (e.g., `http://192.168.1.100:8080/`)

## API Endpoints

The backend provides the following endpoints:

- `GET /api/v1/health` - Health check endpoint
- `GET /api/v1/hello` - Hello world endpoint

## Development

### Backend

See [backend/README.md](backend/README.md) for detailed backend documentation.

### Android

See [android/README.md](android/README.md) for detailed Android documentation.

### iOS

See [ios/README.md](ios/README.md) for detailed iOS documentation.

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: H2 (dev), PostgreSQL (prod)
- **Security**: Spring Security

### Android
- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Networking**: Retrofit 2.9.0
- **Architecture**: MVVM (ready for implementation)

### iOS
- **Language**: Swift 5.0
- **Min iOS**: 15.0
- **Networking**: URLSession with async/await
- **UI**: Storyboard-based

## Configuration

### Backend Configuration

- Development: `backend/src/main/resources/application.properties`
- Production: `backend/src/main/resources/application-prod.properties`

### Network Configuration

Both mobile apps need to be configured with the correct backend URL:

1. **Android**: Edit `android/app/src/main/java/com/example/mobileapp/network/ApiService.kt`
2. **iOS**: Edit `ios/MobileApp/Network/ApiService.swift`

## Building

### Backend
```bash
cd backend
mvn clean package
```

### Android
```bash
cd android
./gradlew assembleDebug
```

### iOS
Open in Xcode and use Product → Archive

## Testing

### Backend
```bash
cd backend
mvn test
```

### Android
```bash
cd android
./gradlew test
```

### iOS
Run tests in Xcode (⌘U)

## Contributing

1. Create a feature branch
2. Make your changes
3. Test thoroughly
4. Submit a pull request

## License

[Add your license here]

## Support

For issues and questions, please open an issue in the repository.
