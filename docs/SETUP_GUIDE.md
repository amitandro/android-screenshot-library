# Complete Setup Guide

This guide will walk you through setting up the entire Screenshot Library project from scratch.

## Prerequisites

Before you begin, ensure you have the following installed:

### For Android Development
- ✅ Java Development Kit (JDK) 17
- ✅ Android Studio (Arctic Fox or later)
- ✅ Android SDK (API 34)
- ✅ Gradle 8.0+

### For iOS Development
- ✅ macOS (required for iOS development)
- ✅ Xcode 14+
- ✅ CocoaPods
- ✅ iOS Simulator or physical device

### For Backend Development
- ✅ Java Development Kit (JDK) 17
- ✅ Maven 3.8+
- ✅ Your favorite Java IDE (IntelliJ IDEA, Eclipse, VS Code)

### Optional Tools
- ✅ Git
- ✅ Postman or cURL (for API testing)
- ✅ Docker (for containerized deployment)

---

## Step 1: Clone the Repository

```bash
git clone <repository-url>
cd screenshot-library
```

---

## Step 2: Backend Setup

### 2.1 Navigate to Backend Directory
```bash
cd backend
```

### 2.2 Install Dependencies
```bash
mvn clean install
```

### 2.3 Run the Application
```bash
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 2.4 Verify Backend is Running

Open your browser and navigate to:
- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console

**H2 Console Login:**
- JDBC URL: `jdbc:h2:mem:screenshotdb`
- Username: `sa`
- Password: (leave empty)

### 2.5 Test API Endpoint

```bash
curl http://localhost:8080/api/screenshots
```

Expected response: `[]` (empty array, since no screenshots are uploaded yet)

---

## Step 3: Android Setup

### 3.1 Navigate to Android Directory
```bash
cd ../android
```

### 3.2 Open in Android Studio

1. Launch Android Studio
2. Select "Open an Existing Project"
3. Navigate to the `android` directory
4. Click "OK"

### 3.3 Sync Gradle

Android Studio will automatically prompt you to sync Gradle. Click "Sync Now"

### 3.4 Configure Backend URL

If testing on an emulator, the backend URL is already configured correctly (`http://10.0.2.2:8080/`).

If testing on a physical device:
1. Find your computer's IP address
   ```bash
   # On macOS/Linux
   ifconfig | grep "inet "
   
   # On Windows
   ipconfig
   ```
2. Update the base URL in your API client to `http://YOUR_IP:8080/`

### 3.5 Build the Project

```bash
./gradlew build
```

### 3.6 Run on Emulator or Device

1. Create an AVD (Android Virtual Device) or connect a physical device
2. Click the "Run" button in Android Studio
3. Select your target device

### 3.7 Grant Permissions

When the app launches, grant the necessary permissions:
- Storage permissions (for saving screenshots)

### 3.8 Test Screenshot Functionality

1. Tap the "Take Screenshot" button
2. You should see a success message with the screenshot path

---

## Step 4: iOS Setup

### 4.1 Navigate to iOS Directory
```bash
cd ../ios
```

### 4.2 Install CocoaPods Dependencies
```bash
pod install
```

### 4.3 Open Workspace in Xcode

```bash
open ScreenshotLibrary.xcworkspace
```

**Important:** Always open the `.xcworkspace` file, not the `.xcodeproj` file when using CocoaPods.

### 4.4 Configure Backend URL

If testing on a simulator, update the backend URL in `Services/ScreenshotService.swift`:

```swift
let url = URL(string: "http://localhost:8080/api/screenshots/upload")
```

If testing on a physical device, use your computer's IP address:
```swift
let url = URL(string: "http://YOUR_IP:8080/api/screenshots/upload")
```

### 4.5 Select Target Device

In Xcode:
1. Select a simulator (iPhone 14, iPhone 15, etc.) from the device dropdown
2. Or connect a physical iOS device

### 4.6 Build and Run

1. Click the "Run" button (▶️) in Xcode
2. Wait for the build to complete
3. The app will launch on the simulator/device

### 4.7 Test Screenshot Functionality

1. Tap the "Take Screenshot" button
2. You should see a success message with the screenshot path

---

## Step 5: Verify End-to-End Functionality

### 5.1 Upload Screenshot from Android

1. Open the Android app
2. Tap "Take Screenshot"
3. The screenshot should be captured and saved

### 5.2 Upload Screenshot from iOS

1. Open the iOS app
2. Tap "Take Screenshot"
3. The screenshot should be captured and saved

### 5.3 Verify in Backend

Check the screenshots directory:
```bash
cd backend
ls -la screenshots/
```

Or query the API:
```bash
curl http://localhost:8080/api/screenshots
```

You should see your uploaded screenshots in the response.

### 5.4 View in Browser

Open the Swagger UI:
```
http://localhost:8080/swagger-ui.html
```

Try the "GET /api/screenshots" endpoint to see all uploaded screenshots.

---

## Step 6: Additional Configuration (Optional)

### 6.1 Configure Storage Path

Edit `backend/src/main/resources/application.yml`:

```yaml
app:
  screenshot:
    storage-path: /path/to/your/screenshots
```

### 6.2 Enable Production Database

Replace H2 with PostgreSQL:

1. Add PostgreSQL dependency to `pom.xml`:
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

2. Update `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/screenshotdb
    username: your_username
    password: your_password
  jpa:
    database-platform: org.hibernate.dialect.PostgreSQLDialect
```

### 6.3 Configure CORS for Specific Origins

Edit `backend/src/main/java/com/asl/screenshot/config/WebConfig.java`:

```java
@Override
public void addCorsMappings(CorsRegistry registry) {
    registry.addMapping("/api/**")
            .allowedOrigins("https://yourdomain.com")
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowedHeaders("*")
            .maxAge(3600);
}
```

---

## Troubleshooting

### Backend Issues

**Problem:** Port 8080 already in use
```
Error starting ApplicationContext. To display the conditions report re-run your application with 'debug' enabled.
```

**Solution:** Change the port in `application.yml`:
```yaml
server:
  port: 8081
```

---

**Problem:** Maven build fails
```
[ERROR] Failed to execute goal
```

**Solution:** 
1. Clean Maven cache: `mvn clean`
2. Update dependencies: `mvn dependency:resolve`
3. Verify JDK 17 is installed: `java -version`

---

### Android Issues

**Problem:** Gradle sync fails

**Solution:**
1. File → Invalidate Caches → Invalidate and Restart
2. Delete `.gradle` folder and sync again
3. Update Gradle wrapper: `./gradlew wrapper --gradle-version 8.0`

---

**Problem:** Can't connect to backend from emulator

**Solution:**
- Use `10.0.2.2` instead of `localhost`
- Ensure backend is running
- Check firewall settings

---

**Problem:** AIDL compilation errors

**Solution:**
1. Clean project: Build → Clean Project
2. Rebuild project: Build → Rebuild Project
3. Verify `aidl` is enabled in `build.gradle`:
```gradle
buildFeatures {
    aidl true
}
```

---

### iOS Issues

**Problem:** Pod install fails
```
[!] Unable to find a specification for...
```

**Solution:**
```bash
pod repo update
pod install --repo-update
```

---

**Problem:** "No such module" error in Xcode

**Solution:**
1. Clean build folder: Cmd + Shift + K
2. Delete Derived Data:
   ```bash
   rm -rf ~/Library/Developer/Xcode/DerivedData
   ```
3. Re-install pods:
   ```bash
   pod deintegrate
   pod install
   ```

---

**Problem:** Can't connect to backend from simulator

**Solution:**
- Use `localhost` or your Mac's IP address
- Ensure backend is running
- Check `Info.plist` for App Transport Security settings:
```xml
<key>NSAppTransportSecurity</key>
<dict>
    <key>NSAllowsArbitraryLoads</key>
    <true/>
</dict>
```

---

## Next Steps

1. **Read the Documentation**
   - [API Specification](api/API_SPECIFICATION.md)
   - [Integration Guide](api/INTEGRATION_GUIDE.md)
   - [Architecture Documentation](ARCHITECTURE.md)

2. **Customize the Application**
   - Add your own branding
   - Implement additional features
   - Configure for your use case

3. **Deploy to Production**
   - Set up CI/CD pipelines
   - Configure production database
   - Enable HTTPS
   - Add authentication

4. **Contribute**
   - Report bugs
   - Submit feature requests
   - Create pull requests

---

## Getting Help

If you encounter issues not covered in this guide:

1. Check existing documentation
2. Search GitHub issues
3. Create a new issue with:
   - Detailed description of the problem
   - Steps to reproduce
   - Environment details (OS, versions, etc.)
   - Error messages and logs

---

## Success Criteria

You've successfully set up the project when:

✅ Backend starts without errors on port 8080
✅ Swagger UI is accessible
✅ Android app builds and runs
✅ iOS app builds and runs
✅ Screenshots can be captured on both platforms
✅ API endpoints respond correctly
✅ Screenshots appear in the database

Congratulations! You're now ready to use and develop the Screenshot Library.
