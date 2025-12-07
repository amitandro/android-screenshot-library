# Android Mobile App

Android application built with Kotlin and modern Android development practices.

## Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or higher
- Android SDK (API 24 minimum, API 34 target)

## Getting Started

### Setup

1. Open the project in Android Studio
2. Sync Gradle files
3. Build and run the application

### Running the App

```bash
# Using Gradle
./gradlew installDebug

# Or use Android Studio's Run button
```

### Project Structure

```
android/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/mobileapp/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── network/        # API service classes
│   │   │   │   ├── model/          # Data models
│   │   │   │   ├── viewmodel/      # ViewModels
│   │   │   │   ├── repository/     # Data repositories
│   │   │   │   └── ui/             # UI components
│   │   │   ├── res/                # Resources
│   │   │   └── AndroidManifest.xml
│   │   └── test/                   # Unit tests
│   └── build.gradle.kts
├── build.gradle.kts
└── settings.gradle.kts
```

## Configuration

### API Base URL

The API base URL is configured in `app/build.gradle.kts`:
- For Android Emulator: `http://10.0.2.2:8080/api`
- For Physical Device: Update to your computer's IP address

## Dependencies

- **Retrofit**: HTTP client for API calls
- **Coroutines**: Asynchronous programming
- **ViewModel**: Lifecycle-aware data management
- **ViewBinding**: Type-safe view references

## Building

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```
