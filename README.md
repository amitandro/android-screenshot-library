# Mobile Application - Full Stack Project

A complete full-stack mobile application with **Android**, **iOS**, and **Spring Boot backend**. This project demonstrates a modern mobile app architecture with native clients and a RESTful API backend.

## 📱 Project Overview

This repository contains three main components:
1. **Backend** - Spring Boot REST API with JWT authentication
2. **Android App** - Native Android application (Kotlin)
3. **iOS App** - Native iOS application (Swift)

## 🏗️ Architecture

```
┌─────────────────────────────────────────────┐
│                                             │
│         Mobile Clients (iOS & Android)      │
│                                             │
│  ┌──────────────┐      ┌──────────────┐   │
│  │              │      │              │   │
│  │    iOS App   │      │  Android App │   │
│  │   (Swift)    │      │   (Kotlin)   │   │
│  │              │      │              │   │
│  └──────┬───────┘      └──────┬───────┘   │
│         │                     │            │
└─────────┼─────────────────────┼────────────┘
          │                     │
          │   REST API (JSON)   │
          │                     │
          └─────────┬───────────┘
                    │
          ┌─────────▼─────────┐
          │                   │
          │   Spring Boot     │
          │     Backend       │
          │                   │
          │  ┌─────────────┐  │
          │  │   H2/MySQL  │  │
          │  │   Database  │  │
          │  └─────────────┘  │
          │                   │
          └───────────────────┘
```

## 🚀 Features

### Backend (Spring Boot)
- ✅ RESTful API
- ✅ JWT authentication & authorization
- ✅ User management (register, login, profile)
- ✅ Post management (CRUD operations)
- ✅ Role-based access control
- ✅ H2 (dev) and MySQL (prod) support
- ✅ Swagger/OpenAPI documentation
- ✅ Global exception handling
- ✅ CORS configuration for mobile apps

### Android App
- ✅ Native Kotlin application
- ✅ Material Design UI
- ✅ JWT token management
- ✅ Retrofit for networking
- ✅ Kotlin Coroutines for async operations
- ✅ ViewBinding
- ✅ Pull-to-refresh
- ✅ RecyclerView with modern adapters

### iOS App
- ✅ Native Swift application
- ✅ UIKit with programmatic UI
- ✅ JWT token management
- ✅ URLSession with async/await
- ✅ Modern Swift concurrency
- ✅ Pull-to-refresh
- ✅ UITableView with custom cells

## 📋 Prerequisites

### Backend
- Java 17 or higher
- Maven 3.6+
- MySQL (optional, for production)

### Android
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK with API Level 34
- Gradle 8.2+

### iOS
- macOS Ventura (13.0) or later
- Xcode 15.0 or later
- iOS 13.0+ (Simulator or device)

## 🛠️ Quick Start Guide

### 1. Backend Setup

```bash
# Navigate to backend directory
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**API Documentation**: http://localhost:8080/api/swagger-ui.html

### 2. Android App Setup

```bash
# Navigate to Android directory
cd android-app

# Open in Android Studio
# File > Open > select android-app directory

# Update API URL in app/build.gradle
# For emulator: http://10.0.2.2:8080/api/
# For device: http://YOUR_COMPUTER_IP:8080/api/

# Build and run
./gradlew assembleDebug
./gradlew installDebug
```

### 3. iOS App Setup

```bash
# Navigate to iOS directory
cd ios-app/MobileApp

# Open in Xcode
open MobileApp.xcodeproj

# Update API URL in MobileApp/Utils/Config.swift
# For simulator: http://localhost:8080/api/
# For device: http://YOUR_COMPUTER_IP:8080/api/

# Build and run (Cmd + R)
```

## 📁 Project Structure

```
/workspace/
├── backend/                 # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/mobile/app/
│   │   │   │       ├── config/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       ├── security/
│   │   │   │       ├── service/
│   │   │   │       └── exception/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   └── README.md
│
├── android-app/             # Android Application
│   ├── app/
│   │   ├── src/
│   │   │   └── main/
│   │   │       ├── java/com/mobile/app/
│   │   │       │   ├── data/
│   │   │       │   ├── model/
│   │   │       │   ├── network/
│   │   │       │   ├── ui/
│   │   │       │   └── util/
│   │   │       ├── res/
│   │   │       └── AndroidManifest.xml
│   │   └── build.gradle
│   ├── build.gradle
│   ├── settings.gradle
│   └── README.md
│
└── ios-app/                 # iOS Application
    └── MobileApp/
        ├── MobileApp/
        │   ├── Models/
        │   ├── ViewControllers/
        │   ├── Views/
        │   ├── Services/
        │   ├── Utils/
        │   ├── AppDelegate.swift
        │   └── SceneDelegate.swift
        ├── MobileApp.xcodeproj/
        └── README.md
```

## 🔐 Authentication Flow

1. **User Registration/Login**
   - User enters credentials on mobile app
   - App sends POST request to `/api/auth/login` or `/api/auth/register`
   - Backend validates and returns JWT token

2. **Token Storage**
   - Android: SharedPreferences
   - iOS: UserDefaults
   - Token is stored securely on device

3. **Authenticated Requests**
   - All subsequent API calls include `Authorization: Bearer <token>` header
   - Backend validates token on each request
   - Token expires after 24 hours (configurable)

## 🔌 API Endpoints

### Authentication
```
POST /api/auth/register - Register new user
POST /api/auth/login    - Login user
```

### Users
```
GET  /api/users         - Get all users
GET  /api/users/{id}    - Get user by ID
GET  /api/users/me      - Get current user profile
```

### Posts
```
GET    /api/posts           - Get all posts
GET    /api/posts/published - Get published posts
GET    /api/posts/{id}      - Get post by ID
GET    /api/posts/user/{id} - Get user's posts
POST   /api/posts           - Create new post
PUT    /api/posts/{id}      - Update post
DELETE /api/posts/{id}      - Delete post
```

## 🧪 Testing the Application

### 1. Start the Backend
```bash
cd backend
mvn spring-boot:run
```

### 2. Test API with Swagger
- Open browser: http://localhost:8080/api/swagger-ui.html
- Try the authentication and CRUD endpoints

### 3. Run Mobile Apps
- **Android**: Launch from Android Studio
- **iOS**: Launch from Xcode

### 4. Test Flow
1. Register a new user
2. Login with credentials
3. Create posts
4. View posts list
5. Logout

## 🌐 Network Configuration

### Development (Same Machine)
- **Backend**: `localhost:8080`
- **Android Emulator**: `10.0.2.2:8080` (special alias for host)
- **iOS Simulator**: `localhost:8080`

### Development (Physical Device)
1. Find your computer's IP address:
   - **macOS**: `ifconfig | grep inet`
   - **Windows**: `ipconfig`
   - **Linux**: `ip addr show`

2. Update mobile apps to use your IP:
   - Android: Update `API_BASE_URL` in `app/build.gradle`
   - iOS: Update `baseURL` in `Config.swift`
   - Example: `http://192.168.1.100:8080/api/`

3. Ensure firewall allows connections on port 8080

## 📚 Additional Documentation

- [Backend README](backend/README.md) - Detailed backend documentation
- [Android README](android-app/README.md) - Detailed Android app documentation
- [iOS README](ios-app/README.md) - Detailed iOS app documentation

## 🔧 Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Security**: Spring Security + JWT
- **Database**: H2 (dev), MySQL (prod)
- **Build Tool**: Maven
- **Documentation**: SpringDoc OpenAPI

### Android
- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Networking**: Retrofit 2 + OkHttp
- **Async**: Kotlin Coroutines
- **UI**: Material Design Components

### iOS
- **Language**: Swift 5.9+
- **Min Version**: iOS 13.0
- **UI**: UIKit (Programmatic)
- **Networking**: URLSession
- **Async**: Swift Concurrency (async/await)

## 🐛 Troubleshooting

### Backend Issues
- **Port already in use**: Change port in `application.yml`
- **Database errors**: Check H2 console at `/api/h2-console`
- **JWT errors**: Verify secret key in `application.yml`

### Android Issues
- **Network error**: Verify `API_BASE_URL` configuration
- **Build errors**: Clean project and sync Gradle
- **SSL errors**: Check `android:usesCleartextTraffic="true"` in manifest

### iOS Issues
- **Cannot connect**: Verify `Config.baseURL` setting
- **Build errors**: Clean build folder (Cmd + Shift + K)
- **Code signing**: Configure team in Xcode project settings

### Common Issues
- **Token expired**: Login again to get new token
- **CORS errors**: Backend has CORS enabled for all origins in dev mode
- **Network timeout**: Increase timeout in client configurations

## 📊 Database Schema

### Users Table
```sql
- id (PRIMARY KEY)
- username (UNIQUE)
- email (UNIQUE)
- password (encrypted)
- full_name
- phone_number
- role (USER/ADMIN/MODERATOR)
- active (BOOLEAN)
- created_at
- updated_at
```

### Posts Table
```sql
- id (PRIMARY KEY)
- title
- content
- user_id (FOREIGN KEY)
- published (BOOLEAN)
- created_at
- updated_at
```

## 🚀 Deployment

### Backend Deployment
1. Build production JAR:
   ```bash
   mvn clean package -Pprod
   ```

2. Configure MySQL database
3. Update `application-prod.yml`
4. Run:
   ```bash
   java -jar target/mobile-backend-1.0.0.jar --spring.profiles.active=prod
   ```

### Android Deployment
1. Update release configuration in `app/build.gradle`
2. Configure signing key
3. Build release APK:
   ```bash
   ./gradlew assembleRelease
   ```

### iOS Deployment
1. Configure code signing
2. Archive in Xcode (Product > Archive)
3. Submit to App Store or distribute via TestFlight

## 📝 License

Apache License 2.0 - See LICENSE file for details

## 👥 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📧 Support

For issues and questions:
- Create an issue in the repository
- Check existing documentation
- Review troubleshooting section

## 🎯 Future Enhancements

- [ ] Push notifications
- [ ] Image upload and storage
- [ ] Social media authentication
- [ ] Comment system for posts
- [ ] User profiles with avatars
- [ ] Search and filtering
- [ ] Pagination for posts
- [ ] Offline mode with local caching
- [ ] Real-time updates with WebSockets
- [ ] Admin dashboard
- [ ] Analytics and metrics

---

**Happy Coding! 🚀**
