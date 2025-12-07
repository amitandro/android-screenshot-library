# Android Screenshot Library

Native Android application for capturing screenshots without root access.

## Features

- Screenshot capture using AIDL service
- Modern Jetpack Compose UI
- Retrofit-based API integration
- Material Design 3

## Requirements

- Android Studio Arctic Fox or later
- Android SDK API 34
- Minimum SDK: API 24 (Android 7.0)
- JDK 17

## Building

```bash
./gradlew build
```

## Running

```bash
./gradlew installDebug
```

## Project Structure

```
app/
├── src/
│   ├── main/
│   │   ├── aidl/              # AIDL interface definitions
│   │   ├── java/
│   │   │   ├── com.asl.screenshot/  # Main application code
│   │   │   └── pl.polidea.asl/      # Screenshot service
│   │   ├── res/               # Resources
│   │   └── AndroidManifest.xml
│   └── test/                  # Unit tests
└── build.gradle
```

## Configuration

### API Endpoint

To configure the backend API endpoint, update the base URL in your API client implementation.

### Permissions

The app requires the following permissions:
- `INTERNET` - For API communication
- `WRITE_EXTERNAL_STORAGE` - For saving screenshots
- `READ_EXTERNAL_STORAGE` - For reading screenshots

## Usage

1. Launch the app
2. Tap "Take Screenshot" button
3. Screenshot will be captured and can be uploaded to the backend

## Architecture

- **MVVM Pattern**: Model-View-ViewModel architecture
- **Jetpack Compose**: Modern declarative UI
- **Coroutines**: Asynchronous programming
- **Retrofit**: HTTP client
- **AIDL**: Inter-process communication for screenshot service

## Testing

Run unit tests:
```bash
./gradlew test
```

Run instrumented tests:
```bash
./gradlew connectedAndroidTest
```
