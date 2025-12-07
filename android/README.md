# Android Screenshot Library

Android application demonstrating the Android Screenshot Library (ASL) with backend integration.

## Features

- AIDL-based screenshot service
- Screenshot capture via native service
- Backend integration for screenshot upload
- Material Design UI
- Retrofit for API communication
- Kotlin-based implementation

## Architecture

### Modules

1. **app** - Demo application
2. **asl-library** - Screenshot library module

### Key Components

- `IScreenshotProvider.aidl` - AIDL interface for screenshot service
- `ScreenshotService.kt` - Service implementation for screenshot capture
- `MainActivity.kt` - Main UI with screenshot functionality
- `ApiClient.kt` - Retrofit client for backend communication

## Requirements

- Android SDK 24 (Android 7.0) or higher
- Android Studio Arctic Fox or later
- JDK 17
- Gradle 8.1+

## Setup

### 1. Clone and Open Project

```bash
cd android
```

Open the project in Android Studio.

### 2. Sync Gradle

Android Studio will automatically sync Gradle dependencies.

### 3. Configure Backend URL

Update the base URL in `ApiClient.kt`:

```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/" // For emulator
// or
private const val BASE_URL = "http://your-server-ip:8080/" // For physical device
```

### 4. Build and Run

- Click "Run" in Android Studio, or
- Use command line:

```bash
./gradlew installDebug
```

## Starting the Native Service

The screenshot functionality requires a native service running via ADB:

### Prerequisites

- Android Debug Bridge (ADB) from Android SDK
- Device connected via USB with USB debugging enabled

### Steps

1. Set `ANDROID_HOME` environment variable
2. Connect your device
3. Run the initialization script:

```bash
# For Unix/Linux/Mac
./run.sh

# For Windows (PowerShell)
./run.ps1

# For Windows (Command Prompt)
run.bat
```

4. The native service will run until device reboot

## Usage

1. Launch the app
2. Check service status (displayed at top)
3. Tap "Take Screenshot" to capture screen
4. Tap "Upload to Backend" to send to server
5. View results in backend API

## Permissions

The app requires the following permissions:

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
```

## API Integration

### Upload Screenshot

```kotlin
val request = ScreenshotUploadRequest(
    deviceId = android.os.Build.MODEL,
    platform = "android",
    timestamp = System.currentTimeMillis(),
    filePath = path
)

val response = ApiClient.screenshotApi.uploadScreenshot(request)
```

## Project Structure

```
android/
├── app/                          # Demo application
│   ├── src/main/
│   │   ├── java/pl/polidea/asl/demo/
│   │   │   ├── MainActivity.kt   # Main activity
│   │   │   └── api/              # API clients
│   │   ├── res/                  # Resources
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── asl-library/                  # Screenshot library module
│   ├── src/main/
│   │   ├── aidl/                 # AIDL interfaces
│   │   └── java/pl/polidea/asl/
│   │       └── ScreenshotService.kt
│   └── build.gradle
├── build.gradle                  # Root build file
└── settings.gradle
```

## Troubleshooting

### Service Not Available

- Ensure native service is started via ADB
- Check device is connected: `adb devices`
- Restart native service after device reboot

### Screenshot Capture Fails

- Check storage permissions
- Verify SD card/external storage is available
- Check logcat: `adb logcat -s ScreenshotService`

### Backend Connection Fails

- Verify backend is running on port 8080
- Check network connectivity
- For emulator, use `10.0.2.2` instead of `localhost`
- For physical device, ensure same network as server

## Building Release APK

```bash
./gradlew assembleRelease
```

The APK will be in `app/build/outputs/apk/release/`

## License

MIT License
