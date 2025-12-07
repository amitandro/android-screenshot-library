# Quick Start Guide

Get the Screenshot Library up and running in 10 minutes!

## Prerequisites

- **Java 17+** (for backend)
- **Maven 3.6+** (for backend)
- **Android Studio** (for Android app)
- **Xcode 14+** (for iOS app, macOS only)

## Step 1: Start the Backend (5 minutes)

```bash
# Navigate to backend directory
cd backend

# Build and run
mvn spring-boot:run
```

✅ Backend will start on `http://localhost:8080`

### Verify Backend is Running

Open browser: `http://localhost:8080/swagger-ui.html`

You should see the API documentation interface.

## Step 2: Run Android App (3 minutes)

```bash
# Navigate to Android directory
cd android

# Install dependencies and build
./gradlew build
```

### Open in Android Studio

1. Open Android Studio
2. File → Open → Select `android` folder
3. Wait for Gradle sync
4. Click Run ▶️
5. Select emulator or connected device

### Configure for Physical Device

If using a physical device (not emulator), update the API URL:

**File:** `android/app/src/main/java/pl/polidea/asl/demo/api/ApiClient.kt`

```kotlin
// Change from:
private const val BASE_URL = "http://10.0.2.2:8080/"

// To (replace YOUR_IP with your computer's IP):
private const val BASE_URL = "http://YOUR_IP:8080/"
```

### Find Your IP Address

**macOS/Linux:**
```bash
ifconfig | grep "inet "
```

**Windows:**
```bash
ipconfig
```

## Step 3: Run iOS App (2 minutes, macOS only)

```bash
# Navigate to iOS directory
cd ios

# Install CocoaPods dependencies
pod install

# Open workspace
open ScreenshotLibrary.xcworkspace
```

### In Xcode

1. Select a simulator or device
2. Click Run ▶️

### Configure for Physical Device

**File:** `ios/ScreenshotLibrary/APIClient.swift`

```swift
// Change from:
private let baseURL = "http://localhost:8080"

// To:
private let baseURL = "http://YOUR_IP:8080"
```

## Test the Complete Flow

### On Android

1. App should show "Screenshot service is NOT available" (expected)
2. Tap "Take Screenshot" - it will create a placeholder screenshot
3. Tap "Upload to Backend"
4. Check backend logs for upload confirmation

### On iOS

1. Tap "Take Screenshot"
2. Screenshot preview appears
3. Tap "Upload to Backend"
4. Success message appears

### Verify in Backend

**View all screenshots:**
```bash
curl http://localhost:8080/api/screenshots
```

**Or visit in browser:**
```
http://localhost:8080/swagger-ui.html
```

Try the GET /api/screenshots endpoint.

## Common Issues & Solutions

### Backend Won't Start

**Issue:** Port 8080 already in use

**Solution:**
```bash
# Find process using port 8080
lsof -ti:8080 | xargs kill

# Or change port in application.yml
server:
  port: 8081
```

### Android App Can't Connect to Backend

**Issue:** Network error or connection refused

**Solutions:**
1. For emulator, use `10.0.2.2` not `localhost`
2. For physical device, use your computer's IP address
3. Ensure backend is running
4. Check firewall allows port 8080
5. Verify both devices on same WiFi network (for physical device)

### iOS App Can't Connect to Backend

**Issue:** Network error

**Solutions:**
1. For simulator, use `localhost`
2. For physical device, use your computer's IP
3. Disable App Transport Security for development (already configured)
4. Check backend is accessible from device

### Gradle Build Fails (Android)

**Issue:** Dependency resolution errors

**Solution:**
```bash
# Clear Gradle cache
cd android
./gradlew clean
rm -rf ~/.gradle/caches/

# Rebuild
./gradlew build
```

### CocoaPods Error (iOS)

**Issue:** Pod install fails

**Solutions:**
```bash
# Update CocoaPods
sudo gem install cocoapods

# Clear cache
pod cache clean --all

# Reinstall
cd ios
pod install
```

## Next Steps

### Explore the API

Visit `http://localhost:8080/swagger-ui.html` and try:

- Upload screenshots
- Filter by platform
- Filter by device ID
- View statistics

### Android Screenshots

For actual screenshot capture (not placeholder):

1. Start native service via ADB (see [Android README](android/README.md))
2. Requires USB debugging enabled
3. Service runs until device reboot

### Customize

- **Android:** Modify `MainActivity.kt` and layouts
- **iOS:** Edit `ContentView.swift` 
- **Backend:** Add features in `ScreenshotService.java`

### Production Setup

- Switch to PostgreSQL (see [Backend README](backend/README.md))
- Add authentication (JWT recommended)
- Enable HTTPS
- Deploy to cloud platform

## Docker Quick Start (Alternative)

If you have Docker installed:

```bash
# Start backend with PostgreSQL
docker-compose up -d

# Backend available at http://localhost:8080
# PostgreSQL at localhost:5432
# PgAdmin at http://localhost:5050
```

Default PgAdmin credentials:
- Email: admin@screenshot.com
- Password: admin

## Resources

- [Main README](README.md) - Complete documentation
- [Architecture](ARCHITECTURE.md) - System design
- [Contributing](CONTRIBUTING.md) - Contribution guidelines
- [Android README](android/README.md) - Android details
- [iOS README](ios/README.md) - iOS details
- [Backend README](backend/README.md) - Backend details

## Getting Help

1. Check component-specific READMEs
2. Review [ARCHITECTURE.md](ARCHITECTURE.md)
3. Check API docs at `/swagger-ui.html`
4. Search existing issues
5. Create a new issue with details

---

**Congratulations! You now have a working screenshot library system! 🎉**
