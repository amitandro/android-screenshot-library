# Mobile Task Manager - Full Stack Application

A complete task management application with **Spring Boot backend**, **Android (Kotlin)**, and **iOS (Swift)** mobile applications.

## 📁 Project Structure

```
├── backend/                 # Spring Boot REST API
│   ├── src/main/java/      # Java source files
│   └── pom.xml             # Maven configuration
│
├── android/                 # Android Application (Kotlin + Jetpack Compose)
│   ├── app/src/main/       # Android source files
│   └── build.gradle.kts    # Gradle configuration
│
├── ios/                     # iOS Application (Swift + SwiftUI)
│   └── MobileApp/          # Xcode project
│
└── README.md               # This file
```

## 🚀 Features

### Backend (Spring Boot)
- **User Authentication** - JWT-based authentication
- **User Registration** - Create new accounts
- **Task Management** - Full CRUD operations
- **Task Statistics** - Track task progress
- **RESTful API** - Well-documented endpoints
- **Swagger UI** - Interactive API documentation
- **H2 Database** - In-memory database for development

### Android App (Kotlin)
- **Modern UI** - Jetpack Compose with Material 3
- **MVVM Architecture** - Clean separation of concerns
- **Dependency Injection** - Hilt/Dagger
- **Network Layer** - Retrofit with OkHttp
- **Secure Storage** - DataStore for token storage
- **Navigation** - Jetpack Navigation Compose

### iOS App (Swift)
- **SwiftUI** - Modern declarative UI
- **MVVM Architecture** - Clean code organization
- **Async/Await** - Modern Swift concurrency
- **UserDefaults** - Secure token storage
- **Native Design** - iOS Human Interface Guidelines

---

## 🛠 Backend Setup

### Prerequisites
- Java 17+
- Maven 3.6+

### Running the Backend

```bash
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The server will start at `http://localhost:8080`

### API Documentation

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs
- **H2 Console**: http://localhost:8080/h2-console

### API Endpoints

#### Authentication
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

#### Users
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users/me` | Get current user profile |
| PATCH | `/api/users/me` | Update user profile |

#### Tasks
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks (paginated) |
| GET | `/api/tasks/{id}` | Get specific task |
| GET | `/api/tasks/status/{status}` | Get tasks by status |
| GET | `/api/tasks/overdue` | Get overdue tasks |
| GET | `/api/tasks/stats` | Get task statistics |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete task |

---

## 📱 Android Setup

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 26+
- Kotlin 1.9+

### Running the Android App

1. Open the `android` folder in Android Studio
2. Wait for Gradle sync to complete
3. Update `BASE_URL` in `app/build.gradle.kts` if needed
4. Run on emulator or device

### Configuration

For emulator, the backend URL is configured as `http://10.0.2.2:8080/api/` (localhost equivalent for Android emulator).

For physical devices, update the `BASE_URL` in `build.gradle.kts`:

```kotlin
buildConfigField("String", "BASE_URL", "\"http://YOUR_IP:8080/api/\"")
```

### Project Structure

```
android/app/src/main/java/com/app/mobile/
├── MobileApplication.kt     # Application class
├── MainActivity.kt          # Main Activity
├── data/
│   ├── api/                 # Retrofit API interfaces
│   ├── model/               # Data models
│   └── repository/          # Data repositories
├── di/                      # Hilt dependency injection
└── ui/
    ├── screens/             # Composable screens
    ├── components/          # Reusable UI components
    └── theme/               # Material theme
```

---

## 🍎 iOS Setup

### Prerequisites
- Xcode 15+
- iOS 17+ deployment target
- macOS Ventura or later

### Running the iOS App

1. Open `ios/MobileApp/MobileApp.xcodeproj` in Xcode
2. Update the `baseURL` in `NetworkService.swift` if needed
3. Select a simulator or device
4. Press Run (⌘+R)

### Configuration

For simulator, the backend URL is configured as `http://localhost:8080/api`.

For physical devices, update the `baseURL` in `Services/NetworkService.swift`:

```swift
#if targetEnvironment(simulator)
private let baseURL = "http://localhost:8080/api"
#else
private let baseURL = "http://YOUR_IP:8080/api"
#endif
```

### Project Structure

```
ios/MobileApp/MobileApp/
├── MobileAppApp.swift       # App entry point
├── ContentView.swift        # Root view
├── Models/
│   ├── User.swift           # User models
│   └── Task.swift           # Task models
├── Services/
│   ├── NetworkService.swift # API client
│   ├── AuthManager.swift    # Authentication
│   └── TaskService.swift    # Task operations
└── Views/
    ├── LoginView.swift      # Login screen
    ├── RegisterView.swift   # Registration screen
    ├── MainTabView.swift    # Tab navigation
    ├── TaskListView.swift   # Task list
    ├── TaskDetailView.swift # Task details
    ├── CreateTaskView.swift # Create task
    └── ProfileView.swift    # User profile
```

---

## 🔐 Authentication Flow

1. User registers with username, email, and password
2. User logs in with credentials
3. Backend returns JWT token
4. Mobile apps store token securely
5. Token is included in Authorization header for all API requests
6. Token expires after 24 hours

---

## 📊 Data Models

### User
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "fullName": "John Doe",
  "profileImageUrl": null,
  "roles": ["USER"],
  "createdAt": "2024-01-01T00:00:00",
  "updatedAt": null
}
```

### Task
```json
{
  "id": 1,
  "title": "Complete project",
  "description": "Finish the mobile app",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "dueDate": "2024-12-31T23:59:59",
  "createdAt": "2024-01-01T00:00:00",
  "updatedAt": null,
  "completedAt": null,
  "userId": 1
}
```

### Task Status
- `PENDING` - Not started
- `IN_PROGRESS` - Currently working
- `COMPLETED` - Finished
- `CANCELLED` - No longer needed

### Task Priority
- `LOW` - Can wait
- `MEDIUM` - Normal priority
- `HIGH` - Important
- `URGENT` - Critical

---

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
```

### iOS Tests
Open Xcode and press ⌘+U to run tests.

---

## 🔧 Configuration

### Backend (application.yml)
- Database configuration
- JWT secret and expiration
- Server port
- Logging levels

### Android (build.gradle.kts)
- API base URL
- Min/Target SDK versions
- Dependencies

### iOS (Info.plist)
- App transport security settings
- Bundle identifier
- Version information

---

## 📝 License

This project is for educational purposes.

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Submit a pull request

---

## 📧 Support

For questions or issues, please open a GitHub issue.
