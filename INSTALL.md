# Installation Guide

Complete installation instructions for all components of the Screenshot Library.

## Table of Contents

1. [System Requirements](#system-requirements)
2. [Backend Setup](#backend-setup)
3. [Android Setup](#android-setup)
4. [iOS Setup](#ios-setup)
5. [Docker Setup](#docker-setup)
6. [Verification](#verification)
7. [Troubleshooting](#troubleshooting)

## System Requirements

### For Backend Development
- **Java:** JDK 17 or higher
- **Maven:** 3.6 or higher
- **Database:** H2 (included) or PostgreSQL 12+ (optional)
- **Memory:** 2GB RAM minimum
- **Disk:** 500MB free space

### For Android Development
- **Android Studio:** Arctic Fox (2020.3.1) or later
- **JDK:** 17 or higher
- **Android SDK:** API Level 24+ (Android 7.0+)
- **Gradle:** 8.1+ (included in wrapper)
- **Memory:** 8GB RAM recommended
- **Disk:** 4GB free space

### For iOS Development
- **macOS:** 12.0 (Monterey) or later
- **Xcode:** 14.0 or later
- **CocoaPods:** Latest version
- **Memory:** 8GB RAM recommended
- **Disk:** 10GB free space (for Xcode)

### For Docker Deployment
- **Docker:** 20.10 or later
- **Docker Compose:** 2.0 or later
- **Memory:** 4GB RAM allocated to Docker
- **Disk:** 2GB free space

## Backend Setup

### 1. Install Java 17

**macOS (using Homebrew):**
```bash
brew install openjdk@17
```

**Ubuntu/Debian:**
```bash
sudo apt update
sudo apt install openjdk-17-jdk
```

**Windows:**
Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/)

### 2. Install Maven

**macOS:**
```bash
brew install maven
```

**Ubuntu/Debian:**
```bash
sudo apt install maven
```

**Windows:**
Download from [Apache Maven](https://maven.apache.org/download.cgi)

### 3. Verify Installation

```bash
java -version
# Should show: openjdk version "17.x.x"

mvn -version
# Should show: Apache Maven 3.x.x
```

### 4. Build and Run Backend

```bash
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

**Alternative using Maven wrapper:**
```bash
./mvnw spring-boot:run
```

### 5. Verify Backend is Running

Open browser and navigate to:
- API: http://localhost:8080/api/screenshots
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

## Android Setup

### 1. Install Android Studio

Download from: https://developer.android.com/studio

### 2. Install Required SDKs

Open Android Studio → Tools → SDK Manager

Install:
- Android SDK Platform 34
- Android SDK Build-Tools 34.0.0
- Android SDK Platform-Tools
- Android Emulator (if you want to use emulator)

### 3. Configure Android SDK Path

**macOS/Linux:**
```bash
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/platform-tools
```

**Windows:**
Add to System Environment Variables:
```
ANDROID_HOME=C:\Users\YourName\AppData\Local\Android\Sdk
```

### 4. Open Project

1. Launch Android Studio
2. File → Open
3. Navigate to `android` folder
4. Select and open
5. Wait for Gradle sync to complete

### 5. Update API URL (if needed)

If using physical device:

**File:** `android/app/src/main/java/pl/polidea/asl/demo/api/ApiClient.kt`

```kotlin
private const val BASE_URL = "http://YOUR_COMPUTER_IP:8080/"
```

### 6. Build and Run

- Click the green "Run" button
- Select a device (emulator or physical)
- App will install and launch

**Command Line Build:**
```bash
cd android
./gradlew assembleDebug
./gradlew installDebug
```

## iOS Setup

### 1. Install Xcode

From Mac App Store or Apple Developer website

### 2. Install Command Line Tools

```bash
xcode-select --install
```

### 3. Install CocoaPods

```bash
sudo gem install cocoapods
```

**Verify installation:**
```bash
pod --version
```

### 4. Install Dependencies

```bash
cd ios
pod install
```

This creates `ScreenshotLibrary.xcworkspace`

### 5. Open Project

```bash
open ScreenshotLibrary.xcworkspace
```

⚠️ **Important:** Always open the `.xcworkspace` file, not the `.xcodeproj`

### 6. Update API URL (if needed)

If using physical device:

**File:** `ios/ScreenshotLibrary/APIClient.swift`

```swift
private let baseURL = "http://YOUR_COMPUTER_IP:8080"
```

### 7. Configure Signing

1. Select project in navigator
2. Select "ScreenshotLibrary" target
3. Signing & Capabilities tab
4. Select your Team
5. Xcode will create provisioning profile

### 8. Build and Run

- Select a simulator or connected device
- Click the "Play" button (▶️)
- Or use: Product → Run (⌘R)

## Docker Setup

### 1. Install Docker

**macOS:**
```bash
brew install --cask docker
```

**Ubuntu:**
```bash
sudo apt-get update
sudo apt-get install docker-ce docker-ce-cli containerd.io
sudo apt-get install docker-compose-plugin
```

**Windows:**
Download Docker Desktop from https://www.docker.com/products/docker-desktop

### 2. Start Docker

```bash
# macOS/Linux
sudo systemctl start docker

# Or start Docker Desktop application
```

### 3. Build Backend Image

```bash
cd backend
mvn clean package -DskipTests
docker build -t screenshot-backend .
```

### 4. Run with Docker Compose

From project root:

```bash
docker-compose up -d
```

This starts:
- Backend API on port 8080
- PostgreSQL on port 5432
- PgAdmin on port 5050

### 5. Verify Docker Deployment

```bash
# Check running containers
docker-compose ps

# View logs
docker-compose logs -f backend

# Access services
# Backend: http://localhost:8080
# PgAdmin: http://localhost:5050
```

**PgAdmin Login:**
- Email: admin@screenshot.com
- Password: admin

## Verification

### Backend Verification

1. **Check application is running:**
   ```bash
   curl http://localhost:8080/api/screenshots
   ```
   Should return: `[]` (empty array)

2. **Check Swagger UI:**
   Open: http://localhost:8080/swagger-ui.html

3. **Test upload endpoint:**
   ```bash
   curl -X POST http://localhost:8080/api/screenshots/upload \
     -H "Content-Type: application/json" \
     -d '{
       "deviceId": "test-device",
       "platform": "android",
       "timestamp": 1701964800000,
       "filePath": "/test/path.png"
     }'
   ```

### Android Verification

1. Launch app
2. Check status message appears
3. Tap "Take Screenshot" button
4. Toast message should appear
5. Check logcat for any errors:
   ```bash
   adb logcat -s ScreenshotService:* MainActivity:*
   ```

### iOS Verification

1. Launch app
2. Tap "Take Screenshot"
3. Screenshot preview should appear
4. Check Xcode console for logs
5. No errors should appear

### End-to-End Verification

1. Start backend
2. Launch mobile app
3. Take screenshot
4. Upload to backend
5. Verify in backend:
   ```bash
   curl http://localhost:8080/api/screenshots
   ```
6. Should see your uploaded screenshot metadata

## Troubleshooting

### Backend Issues

**Port 8080 already in use:**
```bash
# Find and kill process
lsof -ti:8080 | xargs kill -9

# Or change port in application.yml
server:
  port: 8081
```

**Java version issues:**
```bash
# Check Java version
java -version

# Set JAVA_HOME (macOS/Linux)
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

**Maven build fails:**
```bash
# Clear Maven cache
rm -rf ~/.m2/repository

# Rebuild
mvn clean install -U
```

### Android Issues

**Gradle sync fails:**
```bash
# Clear Gradle cache
cd android
./gradlew clean
rm -rf ~/.gradle/caches
./gradlew build --refresh-dependencies
```

**SDK not found:**
- Android Studio → Preferences → Appearance & Behavior → System Settings → Android SDK
- Verify SDK location
- Install missing components

**ADB not found:**
```bash
# Add to PATH (macOS/Linux)
export PATH=$PATH:$ANDROID_HOME/platform-tools

# Verify
adb version
```

**App won't install:**
```bash
# Uninstall old version
adb uninstall pl.polidea.asl.demo

# Reinstall
./gradlew installDebug
```

### iOS Issues

**CocoaPods errors:**
```bash
# Update CocoaPods
sudo gem update cocoapods

# Clear cache
pod cache clean --all

# Reinstall
cd ios
rm -rf Pods
rm Podfile.lock
pod install
```

**Signing errors:**
1. Xcode → Preferences → Accounts
2. Add your Apple ID
3. Download Manual Profiles
4. Select team in project settings

**Simulator not found:**
```bash
# List available simulators
xcrun simctl list devices

# Reset simulator
xcrun simctl erase all
```

**Build fails:**
```bash
# Clean build folder
Product → Clean Build Folder (⇧⌘K)

# Delete derived data
rm -rf ~/Library/Developer/Xcode/DerivedData/*
```

### Docker Issues

**Cannot connect to Docker daemon:**
```bash
# Start Docker service
sudo systemctl start docker

# Or start Docker Desktop
```

**Port conflicts:**
```bash
# Check what's using the port
lsof -i :8080

# Stop and remove containers
docker-compose down

# Change ports in docker-compose.yml
```

**Container won't start:**
```bash
# View logs
docker-compose logs backend

# Rebuild containers
docker-compose up --build
```

### Network Issues

**Mobile app can't reach backend:**

1. **Same network:** Ensure device and computer on same WiFi
2. **Firewall:** Allow port 8080
   ```bash
   # macOS
   sudo /usr/libexec/ApplicationFirewall/socketfilterfw --add /path/to/java
   
   # Ubuntu
   sudo ufw allow 8080
   ```
3. **Find your IP:**
   ```bash
   # macOS/Linux
   ifconfig | grep "inet "
   
   # Windows
   ipconfig
   ```
4. **Update mobile app URL** to use your IP instead of localhost

## Post-Installation

### Recommended Next Steps

1. ✅ Verify all components work independently
2. ✅ Test end-to-end flow
3. ✅ Review API documentation
4. ✅ Read architecture documentation
5. ✅ Customize for your needs

### Development Workflow

1. Start backend: `mvn spring-boot:run`
2. Open Android Studio and run app
3. Open Xcode and run app
4. Use Swagger UI for API testing
5. Check logs for debugging

### Production Deployment

Before deploying to production:

1. ✅ Switch to PostgreSQL database
2. ✅ Enable HTTPS
3. ✅ Add authentication
4. ✅ Configure environment variables
5. ✅ Set up monitoring
6. ✅ Enable logging
7. ✅ Configure backups

---

## Getting Help

If you encounter issues:

1. Check this troubleshooting guide
2. Review component-specific README files
3. Check application logs
4. Search existing issues
5. Create a new issue with:
   - Error message
   - Steps to reproduce
   - System information
   - Relevant logs

## Additional Resources

- [Quick Start Guide](QUICKSTART.md)
- [Main README](README.md)
- [Architecture Guide](ARCHITECTURE.md)
- [Android README](android/README.md)
- [iOS README](ios/README.md)
- [Backend README](backend/README.md)

---

**Installation complete! Ready to start developing! 🚀**
