# Complete Setup Guide

This guide will walk you through setting up all three components of the mobile application from scratch.

## 📋 Table of Contents

1. [Prerequisites](#prerequisites)
2. [Backend Setup](#backend-setup)
3. [Android Setup](#android-setup)
4. [iOS Setup](#ios-setup)
5. [Testing the Complete System](#testing-the-complete-system)
6. [Common Issues](#common-issues)

## Prerequisites

### General Requirements
- Stable internet connection
- Git installed
- Terminal/Command prompt access

### Backend Requirements
- **Java 17**: Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- **Maven 3.6+**: Download from [Apache Maven](https://maven.apache.org/download.cgi)
- **IDE** (Optional): IntelliJ IDEA or Eclipse

### Android Requirements
- **Android Studio**: Download from [developer.android.com](https://developer.android.com/studio)
- **JDK 17**: Usually bundled with Android Studio
- **Android SDK**: Installed via Android Studio

### iOS Requirements (macOS only)
- **macOS**: Version 13.0 (Ventura) or later
- **Xcode**: Download from Mac App Store
- **Command Line Tools**: Install via Xcode preferences

## Backend Setup

### Step 1: Verify Java Installation

```bash
# Check Java version
java -version

# Should show: openjdk version "17.x.x" or similar
```

If not installed:
- **macOS**: `brew install openjdk@17`
- **Windows**: Download from Oracle website
- **Linux**: `sudo apt install openjdk-17-jdk`

### Step 2: Verify Maven Installation

```bash
# Check Maven version
mvn -version

# Should show: Apache Maven 3.x.x
```

If not installed:
- **macOS**: `brew install maven`
- **Windows**: Download and add to PATH
- **Linux**: `sudo apt install maven`

### Step 3: Setup Backend Project

```bash
# Navigate to backend directory
cd workspace/backend

# Clean and build the project
mvn clean install

# This will:
# - Download all dependencies
# - Compile the code
# - Run tests
# - Create JAR file
```

### Step 4: Run the Backend

```bash
# Start the application
mvn spring-boot:run

# Wait for message: "Started MobileBackendApplication"
```

### Step 5: Verify Backend is Running

Open browser and visit:
- **API**: http://localhost:8080/api/
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **H2 Console**: http://localhost:8080/api/h2-console

## Android Setup

### Step 1: Install Android Studio

1. Download from https://developer.android.com/studio
2. Install with default settings
3. Open Android Studio
4. Complete setup wizard (download SDK, etc.)

### Step 2: Open Android Project

1. Launch Android Studio
2. Click "Open"
3. Navigate to `workspace/android-app`
4. Click "OK"
5. Wait for Gradle sync to complete

### Step 3: Configure Backend URL

1. Open `app/build.gradle`
2. Find `buildConfigField "String", "API_BASE_URL"`
3. Update based on your setup:

**For Android Emulator:**
```gradle
buildConfigField "String", "API_BASE_URL", "\"http://10.0.2.2:8080/api/\""
```

**For Physical Device (on same network):**
```gradle
buildConfigField "String", "API_BASE_URL", "\"http://YOUR_COMPUTER_IP:8080/api/\""
```

### Step 4: Sync Gradle

1. Click "Sync Project with Gradle Files" (top toolbar)
2. Wait for sync to complete
3. Check "Build" tab for any errors

### Step 5: Create Emulator (if needed)

1. Tools > Device Manager
2. Click "Create Device"
3. Select device (e.g., Pixel 5)
4. Select system image (e.g., API 34)
5. Click "Finish"

### Step 6: Run the App

1. Select device/emulator from dropdown
2. Click Run button (green triangle) or press Shift + F10
3. Wait for app to build and install
4. App should launch automatically

## iOS Setup

### Step 1: Install Xcode

1. Open Mac App Store
2. Search for "Xcode"
3. Click "Get" or "Download"
4. Wait for installation (large download ~10-15 GB)
5. Open Xcode
6. Accept license agreement
7. Install additional components if prompted

### Step 2: Install Command Line Tools

```bash
# Install Command Line Tools
xcode-select --install

# Verify installation
xcode-select -p
# Should output: /Applications/Xcode.app/Contents/Developer
```

### Step 3: Open iOS Project

1. Launch Xcode
2. Click "Open a project or file"
3. Navigate to `workspace/ios-app/MobileApp`
4. Select `MobileApp.xcodeproj`
5. Click "Open"

### Step 4: Configure Backend URL

1. In Xcode, navigate to `MobileApp/Utils/Config.swift`
2. Update `baseURL`:

**For iOS Simulator:**
```swift
static let baseURL = "http://localhost:8080/api/"
```

**For Physical Device (on same network):**
```swift
static let baseURL = "http://YOUR_COMPUTER_IP:8080/api/"
```

### Step 5: Configure Code Signing (for Physical Device)

1. Select project in navigator
2. Select "MobileApp" target
3. Go to "Signing & Capabilities"
4. Check "Automatically manage signing"
5. Select your Team (or create free Apple ID)

### Step 6: Select Device/Simulator

1. Click on device selector (top left, next to Run button)
2. Choose a simulator (e.g., iPhone 15)
   - Or choose your connected physical device

### Step 7: Run the App

1. Press Cmd + R or click Run button
2. Wait for build to complete
3. Simulator will launch automatically
4. App should open on simulator

## Testing the Complete System

### Step 1: Verify Backend is Running

```bash
# In backend terminal, you should see:
# Started MobileBackendApplication in X.XXX seconds

# Test with curl:
curl http://localhost:8080/api/
```

### Step 2: Register a New User

**On Android/iOS:**
1. App opens to Login screen
2. Tap "Register" or "Don't have an account?"
3. Fill in details:
   - Username: `testuser`
   - Email: `test@example.com`
   - Password: `password123`
   - Full Name: `Test User` (optional)
4. Tap "Register"
5. Should navigate to Posts screen

**Verify in Backend:**
```bash
# Check logs for successful registration
# You should see SQL INSERT statement
```

### Step 3: Create a Post

1. On Posts screen, tap "+" or "Create Post" button
2. Enter:
   - Title: `My First Post`
   - Content: `This is a test post from mobile app`
3. Tap "Save" or "Create"
4. Should return to Posts screen
5. New post should appear in the list

### Step 4: Test Login

1. Logout from the app (menu > Logout)
2. Enter credentials:
   - Username: `testuser`
   - Password: `password123`
3. Tap "Login"
4. Should see Posts screen with your posts

### Step 5: Cross-Platform Verification

1. Create a post from Android
2. Open iOS app
3. Pull to refresh
4. Post should appear on iOS
5. Vice versa works too!

## Common Issues

### Backend Issues

#### Issue: Port 8080 already in use
**Solution:**
```bash
# Option 1: Kill process on port 8080
# macOS/Linux:
lsof -ti:8080 | xargs kill -9

# Windows:
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Option 2: Change port in application.yml
server:
  port: 8081
```

#### Issue: Maven build fails
**Solution:**
```bash
# Clear Maven cache
rm -rf ~/.m2/repository

# Rebuild
mvn clean install -U
```

#### Issue: Database connection error
**Solution:**
Check H2 console at http://localhost:8080/api/h2-console
- JDBC URL: `jdbc:h2:mem:mobiledb`
- Username: `sa`
- Password: (empty)

### Android Issues

#### Issue: Gradle sync failed
**Solution:**
1. File > Invalidate Caches > Invalidate and Restart
2. Delete `.gradle` folder in project
3. File > Sync Project with Gradle Files

#### Issue: Cannot connect to backend from emulator
**Solution:**
- Verify backend is running
- Use `10.0.2.2` instead of `localhost`
- Check firewall settings
- Verify `android:usesCleartextTraffic="true"` in AndroidManifest.xml

#### Issue: App crashes on startup
**Solution:**
1. Check Logcat in Android Studio
2. Look for exception stack traces
3. Common causes:
   - Network permission missing
   - Backend URL incorrect
   - Dependency conflicts

### iOS Issues

#### Issue: Build failed - code signing error
**Solution:**
1. Xcode > Preferences > Accounts
2. Add Apple ID
3. Project > Signing & Capabilities
4. Select Team
5. Enable "Automatically manage signing"

#### Issue: Cannot connect to localhost
**Solution:**
- For simulator: `localhost` should work
- For device: Use computer's IP address
- Check Info.plist for `NSAppTransportSecurity`
- Ensure device and computer on same network

#### Issue: Simulator not showing
**Solution:**
```bash
# Reset simulator
xcrun simctl erase all

# Or in Xcode:
# Window > Devices and Simulators
# Right-click simulator > Delete
# Create new simulator
```

### Network Issues

#### Issue: Physical device can't connect
**Solution:**
1. Find your computer's IP:
   ```bash
   # macOS/Linux
   ifconfig | grep inet
   
   # Windows
   ipconfig
   ```

2. Update mobile app configuration:
   - Android: `http://YOUR_IP:8080/api/`
   - iOS: `http://YOUR_IP:8080/api/`

3. Ensure both devices on same WiFi network

4. Check firewall:
   ```bash
   # macOS - allow port 8080
   sudo /usr/libexec/ApplicationFirewall/socketfilterfw --add $(which java)
   
   # Windows - add firewall rule for port 8080
   ```

## Getting Your Computer's IP Address

### macOS
```bash
ifconfig en0 | grep inet
# Look for: inet 192.168.x.x
```

### Windows
```bash
ipconfig
# Look for: IPv4 Address . . . : 192.168.x.x
```

### Linux
```bash
ip addr show
# Look for: inet 192.168.x.x
```

## Next Steps

1. **Explore the API**: Open Swagger UI and try endpoints
2. **Modify the Code**: Add new features or customize UI
3. **Deploy**: Follow deployment guides in respective READMEs
4. **Learn More**: Check out Spring Boot, Kotlin, and Swift documentation

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Android Developers](https://developer.android.com/)
- [iOS Developer](https://developer.apple.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Swift Documentation](https://swift.org/documentation/)

---

**Need Help?** Create an issue in the repository with detailed error messages and steps to reproduce.
