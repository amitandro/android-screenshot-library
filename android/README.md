# Mobile App - Android

Android application built with Kotlin and Jetpack Compose.

## Technologies

- **Kotlin 1.9**
- **Jetpack Compose** - Modern UI toolkit
- **Material 3** - Design system
- **Hilt** - Dependency injection
- **Retrofit** - HTTP client
- **Coroutines** - Async programming
- **DataStore** - Preferences storage
- **Navigation Compose** - Navigation

## Requirements

- Android Studio Arctic Fox+
- Android SDK 26+ (Android 8.0)
- Kotlin 1.9+

## Setup

1. Open project in Android Studio
2. Sync Gradle files
3. Configure backend URL in `app/build.gradle.kts`:

```kotlin
buildConfigField("String", "BASE_URL", "\"http://10.0.2.2:8080/api/\"")
```

Note: `10.0.2.2` is localhost for Android emulator.

4. Run on emulator or device

## Architecture

```
app/src/main/java/com/app/mobile/
├── MobileApplication.kt    # Hilt Application
├── MainActivity.kt         # Single Activity
├── data/
│   ├── api/               # Retrofit services
│   ├── model/             # Data classes
│   └── repository/        # Data layer
├── di/                    # Hilt modules
└── ui/
    ├── MobileApp.kt       # Navigation host
    ├── screens/           # Screen composables
    ├── components/        # Reusable composables
    └── theme/             # Material theme
```

## Features

- User authentication (login/register)
- Task list with statistics
- Create, edit, delete tasks
- Change task status
- Pull to refresh
- Material 3 theming

## Build

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease
```

## Testing

```bash
./gradlew test           # Unit tests
./gradlew connectedTest  # Instrumented tests
```
