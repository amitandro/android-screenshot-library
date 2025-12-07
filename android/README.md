# Android Mobile App

Android application built with Kotlin for the mobile backend project.

## Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or higher
- Android SDK (API level 24 or higher)
- Gradle 8.0 or higher

## Getting Started

1. Open the project in Android Studio:
   ```bash
   cd android
   ```
   Then open the `android` folder in Android Studio.

2. Sync Gradle files (Android Studio will do this automatically)

3. Update the backend URL in `app/src/main/java/com/example/mobileapp/network/ApiService.kt`:
   - For Android Emulator: `http://10.0.2.2:8080/`
   - For Physical Device: Use your computer's IP address (e.g., `http://192.168.1.100:8080/`)

4. Run the app on an emulator or physical device

## Project Structure

```
android/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mobileapp/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   └── network/
│   │   │   │       └── ApiService.kt
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   ├── values/
│   │   │   │   └── ...
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## Dependencies

- **Kotlin**: Modern Android development language
- **Retrofit**: HTTP client for API calls
- **OkHttp**: HTTP client library
- **Material Components**: Material Design components
- **Navigation Component**: Navigation between screens
- **Lifecycle Components**: Lifecycle-aware components
- **Coroutines**: Asynchronous programming

## Building

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

## Testing

```bash
./gradlew test
```

## Configuration

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34

## Backend Integration

The app is configured to connect to the Spring Boot backend. Make sure the backend is running before testing API calls.
