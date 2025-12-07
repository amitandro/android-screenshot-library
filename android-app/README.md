# Mobile App - Android

Native Android application built with Kotlin that connects to the Spring Boot backend API.

## Features

- ✅ User authentication (Login/Register)
- ✅ JWT token management
- ✅ View all posts
- ✅ Create new posts
- ✅ Material Design UI
- ✅ Pull-to-refresh
- ✅ Offline token storage
- ✅ RESTful API integration

## Technology Stack

- **Language**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Architecture**: MVVM-like pattern
- **Networking**: Retrofit 2 + OkHttp
- **Async**: Kotlin Coroutines
- **UI**: Material Components, ViewBinding
- **Storage**: SharedPreferences

## Project Structure

```
android-app/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/mobile/app/
│   │   │   │   ├── data/          # Repository layer
│   │   │   │   ├── model/         # Data models
│   │   │   │   ├── network/       # API service & clients
│   │   │   │   ├── ui/            # Activities & Adapters
│   │   │   │   ├── util/          # Utilities (TokenManager)
│   │   │   │   └── MobileApplication.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/        # XML layouts
│   │   │   │   ├── values/        # Strings, colors, themes
│   │   │   │   └── xml/           # Backup rules
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle
│   └── proguard-rules.pro
├── gradle/
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## Setup Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK with API Level 34
- Gradle 8.2+

### Installation

1. Open the project in Android Studio:
   ```bash
   cd android-app
   ```

2. Sync Gradle files (Android Studio will prompt you)

3. Configure backend URL:
   - Open `app/build.gradle`
   - Update the `API_BASE_URL` in `buildConfigField`:
   ```gradle
   buildConfigField "String", "API_BASE_URL", "\"http://YOUR_SERVER_IP:8080/api/\""
   ```

   For local development:
   - **Emulator**: Use `http://10.0.2.2:8080/api/`
   - **Physical device**: Use your computer's IP address (e.g., `http://192.168.1.100:8080/api/`)

4. Build and run the app:
   - Click the Run button in Android Studio
   - Or use command line:
   ```bash
   ./gradlew assembleDebug
   ./gradlew installDebug
   ```

## API Integration

The app connects to the Spring Boot backend and uses the following endpoints:

### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - Login user

### Users
- `GET /users` - Get all users
- `GET /users/me` - Get current user profile

### Posts
- `GET /posts` - Get all posts
- `POST /posts` - Create new post
- `PUT /posts/{id}` - Update post
- `DELETE /posts/{id}` - Delete post

## Running on Emulator

1. Create an AVD (Android Virtual Device) in Android Studio
2. Make sure the backend is running on `http://localhost:8080`
3. The app will automatically use `http://10.0.2.2:8080/api/` to connect to localhost

## Running on Physical Device

1. Enable USB debugging on your device
2. Connect device via USB
3. Update `API_BASE_URL` to use your computer's local IP address
4. Run the app from Android Studio

## Features Walkthrough

### 1. Authentication Flow
- App starts with login screen
- Users can register new account or login with existing credentials
- JWT token is stored securely in SharedPreferences
- Token is automatically included in all API requests

### 2. Posts List
- View all posts in a scrollable list
- Pull-to-refresh to reload posts
- Click FAB (+) button to create new post

### 3. Create Post
- Enter title and content
- Posts are automatically associated with logged-in user

### 4. Profile & Logout
- View username in toolbar menu
- Logout clears all stored credentials

## Build Variants

### Debug (Default)
- Uses H2 database on backend
- Enables HTTP logging
- Connected to dev backend

### Release
- ProGuard enabled for code obfuscation
- Points to production backend
- Optimized builds

## Security Features

- JWT token authentication
- Secure token storage
- HTTPS support (configure in production)
- No sensitive data in logs (release build)

## Troubleshooting

### Cannot connect to backend
- Check backend is running
- Verify `API_BASE_URL` is correct
- For emulator, use `10.0.2.2` instead of `localhost`
- Check internet permission in AndroidManifest.xml

### Build errors
- Sync Gradle files
- Invalidate caches and restart (File > Invalidate Caches)
- Clean and rebuild project

### Token expired
- Login again to get new token
- Tokens expire after 24 hours by default

## Dependencies

Key libraries used:
- **Retrofit**: `2.9.0` - REST API client
- **OkHttp**: `4.12.0` - HTTP client
- **Gson**: `2.10.1` - JSON parsing
- **Coroutines**: `1.7.3` - Async operations
- **Material Components**: `1.11.0` - UI components

## License

Apache 2.0
