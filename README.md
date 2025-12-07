# Screenshot Library - Cross-Platform Solution

A comprehensive screenshot capture library for Android and iOS with a centralized Spring Boot backend for screenshot management and analytics.

## 📋 Overview

This project provides a complete solution for programmatic screenshot capture on mobile platforms:

- **Android**: AIDL-based screenshot service using native capabilities
- **iOS**: SwiftUI-based screenshot capture using UIKit rendering
- **Backend**: Spring Boot REST API for screenshot metadata management

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────┐
│             Mobile Applications                  │
│  ┌──────────────┐       ┌──────────────┐        │
│  │   Android    │       │     iOS      │        │
│  │   (Kotlin)   │       │   (Swift)    │        │
│  └──────┬───────┘       └──────┬───────┘        │
│         │                      │                 │
│         └──────────┬───────────┘                 │
│                    │ REST API                    │
│                    ▼                             │
│         ┌──────────────────────┐                 │
│         │   Spring Boot        │                 │
│         │   Backend Server     │                 │
│         │   (Java 17)          │                 │
│         └──────────────────────┘                 │
│                    │                             │
│                    ▼                             │
│         ┌──────────────────────┐                 │
│         │   H2 / PostgreSQL    │                 │
│         │   Database           │                 │
│         └──────────────────────┘                 │
└─────────────────────────────────────────────────┘
```

## 📁 Project Structure

```
.
├── android/              # Android application
│   ├── app/             # Demo app module
│   ├── asl-library/     # Screenshot library module
│   └── README.md
│
├── ios/                 # iOS application
│   ├── ScreenshotLibrary/
│   ├── Podfile
│   └── README.md
│
├── backend/             # Spring Boot backend
│   ├── src/
│   ├── pom.xml
│   └── README.md
│
└── README.md           # This file
```

## 🚀 Quick Start

### 1. Start the Backend

```bash
cd backend
mvn spring-boot:run
```

Backend will be available at `http://localhost:8080`

**API Documentation:** `http://localhost:8080/swagger-ui.html`

### 2. Run Android App

```bash
cd android
./gradlew installDebug
```

**Note:** Start the native service via ADB first (see Android README)

### 3. Run iOS App

```bash
cd ios
pod install
open ScreenshotLibrary.xcworkspace
```

Build and run from Xcode.

## 📱 Platform Details

### Android

- **Language:** Kotlin
- **Min SDK:** 24 (Android 7.0)
- **Architecture:** AIDL service with native screenshot capture
- **Networking:** Retrofit + OkHttp
- **UI:** Material Design Components

**Key Features:**
- Root-less screenshot capture via ADB-started native service
- AIDL-based RPC interface
- Persistent service across app restarts
- Automatic storage management

[Full Android Documentation →](android/README.md)

### iOS

- **Language:** Swift
- **Min iOS:** 15.0
- **Architecture:** MVVM with SwiftUI
- **Networking:** URLSession
- **UI:** SwiftUI

**Key Features:**
- Native UIKit screenshot rendering
- SwiftUI modern interface
- Photo library integration
- Async/await networking

[Full iOS Documentation →](ios/README.md)

### Backend

- **Language:** Java 17
- **Framework:** Spring Boot 3.2.0
- **Database:** H2 (dev) / PostgreSQL (prod)
- **API:** RESTful with OpenAPI/Swagger
- **ORM:** Spring Data JPA

**Key Features:**
- RESTful API for screenshot management
- Device and platform tracking
- Date-range queries
- Statistics and analytics
- Comprehensive validation and error handling

[Full Backend Documentation →](backend/README.md)

## 🔌 API Reference

### Upload Screenshot

```http
POST /api/screenshots/upload
Content-Type: application/json

{
  "deviceId": "device-123",
  "platform": "android",
  "timestamp": 1701964800000,
  "filePath": "/path/to/screenshot.png",
  "notes": "Optional notes",
  "deviceModel": "Pixel 7",
  "osVersion": "Android 14"
}
```

### Get All Screenshots

```http
GET /api/screenshots
```

### Get by Platform

```http
GET /api/screenshots/platform/android
GET /api/screenshots/platform/ios
```

### Get by Device

```http
GET /api/screenshots/device/{deviceId}
```

### Platform Statistics

```http
GET /api/screenshots/stats/platform/android
```

Full API documentation available at `/swagger-ui.html` when backend is running.

## 🛠️ Technology Stack

| Component | Technology |
|-----------|------------|
| Android App | Kotlin, Jetpack, Material Design, Retrofit |
| iOS App | Swift, SwiftUI, URLSession, Combine |
| Backend | Spring Boot, Spring Data JPA, Maven |
| Database | H2, PostgreSQL |
| API Docs | SpringDoc OpenAPI (Swagger) |
| Build Tools | Gradle (Android), Xcode (iOS), Maven (Backend) |

## 📋 Requirements

### Android
- Android Studio Arctic Fox+
- JDK 17
- Android SDK 24+
- Gradle 8.1+

### iOS
- Xcode 14+
- iOS 15.0+
- CocoaPods
- macOS (for development)

### Backend
- Java 17+
- Maven 3.6+

## 🔧 Configuration

### Backend Configuration

Edit `backend/src/main/resources/application.yml`:

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:h2:mem:screenshotdb  # Change for production
    
screenshot:
  storage:
    location: ./screenshots
```

### Android Configuration

Edit `android/app/src/main/java/pl/polidea/asl/demo/api/ApiClient.kt`:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/" // Emulator
// or
private const val BASE_URL = "http://YOUR_IP:8080/" // Physical device
```

### iOS Configuration

Edit `ios/ScreenshotLibrary/APIClient.swift`:

```swift
private let baseURL = "http://localhost:8080" // Simulator
// or
private let baseURL = "http://YOUR_IP:8080" // Physical device
```

## 🧪 Testing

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

```bash
cd ios
xcodebuild test -workspace ScreenshotLibrary.xcworkspace -scheme ScreenshotLibrary
```

## 📦 Building for Production

### Android

```bash
cd android
./gradlew assembleRelease
```

### iOS

1. Open Xcode
2. Select "Generic iOS Device"
3. Product → Archive
4. Distribute App

### Backend

```bash
cd backend
mvn clean package -DskipTests
java -jar target/screenshot-backend-1.0.0.jar
```

## 🐳 Docker Support

### Backend Docker

```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/screenshot-backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

```bash
cd backend
mvn clean package
docker build -t screenshot-backend .
docker run -p 8080:8080 screenshot-backend
```

## 📖 Documentation

- [Project Home](ProjectHome.md) - Original ASL documentation
- [Usage Guide](Usage.md) - How to use the library
- [Developer Guide](DeveloperGuide.md) - Integration instructions
- [User Guide](UserGuide.md) - End-user documentation

## 🔐 Security Considerations

- **Android:** Requires ADB access for native service initialization
- **iOS:** Requires photo library permissions
- **Backend:** Configure CORS appropriately for production
- **Network:** Use HTTPS in production environments
- **Authentication:** Add JWT/OAuth for production use

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

MIT License - see individual component READMEs for details

## 🆘 Troubleshooting

### Android Issues

**Service not available:**
- Restart native service via ADB
- Check `adb devices` shows your device
- Verify USB debugging is enabled

**Network errors:**
- Use `10.0.2.2` for emulator (not `localhost`)
- Check backend is running on port 8080
- Verify internet permission in manifest

### iOS Issues

**Screenshot not saving:**
- Check photo library permissions
- Verify Info.plist has usage descriptions

**Network errors:**
- Use device IP (not localhost) for physical devices
- Check backend accessibility
- Verify CORS configuration

### Backend Issues

**Port already in use:**
- Change port in `application.yml`
- Kill process using port 8080: `lsof -ti:8080 | xargs kill`

**Database errors:**
- Check H2 console at `/h2-console`
- Verify JDBC URL is correct

## 📞 Support

For issues and questions:
1. Check the component-specific README files
2. Review API documentation at `/swagger-ui.html`
3. Check application logs
4. Submit an issue on GitHub

## 🎯 Use Cases

- **Mobile Testing:** Automated screenshot capture for test suites
- **Bug Reporting:** Attach screenshots to bug reports automatically
- **Analytics:** Track screen usage patterns across platforms
- **Documentation:** Auto-generate app screenshots for docs
- **Monitoring:** Periodic screenshot capture for monitoring

## 🚀 Future Enhancements

- [ ] Actual file upload (currently metadata only)
- [ ] Cloud storage integration (S3, GCS)
- [ ] Screenshot comparison/diff tools
- [ ] OCR text extraction
- [ ] Multi-device session management
- [ ] Real-time screenshot streaming
- [ ] Authentication & authorization
- [ ] React/Vue web dashboard

---

**Built with ❤️ for mobile developers**
