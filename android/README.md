# Android Application

Native Android application built with Kotlin.

## Features

- Kotlin
- Material Design Components
- Retrofit for REST API calls
- Coroutines for asynchronous operations
- ViewBinding and DataBinding
- Navigation Component
- MVVM architecture ready

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 24+
- Kotlin 1.9.20+
- Gradle 8.2+

## Setup

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to this directory
4. Wait for Gradle sync to complete
5. Run the app on an emulator or device

## Configuration

### API Base URL

Update the `BASE_URL` in `app/src/main/java/com/example/mobileapp/network/ApiService.kt`:

- **Android Emulator**: Use `http://10.0.2.2:8080/api/`
- **Physical Device**: Use your computer's IP address, e.g., `http://192.168.1.100:8080/api/`

### Network Security

The app allows cleartext traffic for development. For production, configure proper network security in `AndroidManifest.xml`.

## Building

### Debug Build
```bash
./gradlew assembleDebug
```

### Release Build
```bash
./gradlew assembleRelease
```

### Release Bundle (AAB)
```bash
./gradlew bundleRelease
```

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/mobileapp/
│   │   │   ├── MainActivity.kt
│   │   │   └── network/
│   │   │       └── ApiService.kt
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── values/
│   │   │   └── ...
│   │   └── AndroidManifest.xml
│   └── test/
└── build.gradle.kts
```

## Dependencies

- AndroidX Core KTX
- AppCompat
- Material Design Components
- Retrofit & Gson
- Coroutines
- Lifecycle Components
- Navigation Component

## Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```
