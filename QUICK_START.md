# Quick Start Guide - 5 Minutes

Get the entire system running in 5 minutes! ⚡

## Prerequisites Check

- [ ] Java 17 installed (`java -version`)
- [ ] Maven installed (`mvn -version`)
- [ ] Android Studio installed (for Android app)
- [ ] Xcode installed (for iOS app, macOS only)

## 1. Start Backend (1 minute)

```bash
cd backend
mvn spring-boot:run
```

✅ **Verify**: Open http://localhost:8080/api/swagger-ui.html

## 2. Run Android App (2 minutes)

```bash
cd android-app
# Open in Android Studio
# Click Run button (green triangle)
```

Or use command line:
```bash
./gradlew installDebug
```

**Config**: `app/build.gradle` → Use `http://10.0.2.2:8080/api/` for emulator

## 3. Run iOS App (2 minutes)

```bash
cd ios-app/MobileApp
open MobileApp.xcodeproj
# Press Cmd + R in Xcode
```

**Config**: `Utils/Config.swift` → Use `http://localhost:8080/api/` for simulator

## Test Flow (30 seconds)

1. **Register**: Create account with username/password
2. **Login**: Sign in with credentials
3. **Create Post**: Add a new post
4. **View Posts**: See all posts in the list
5. **Logout**: Sign out

## Quick URLs

| Component | URL |
|-----------|-----|
| Backend API | http://localhost:8080/api/ |
| Swagger Docs | http://localhost:8080/api/swagger-ui.html |
| H2 Console | http://localhost:8080/api/h2-console |

## Troubleshooting

### Backend not starting?
```bash
# Check if port 8080 is in use
lsof -i :8080  # macOS/Linux
netstat -ano | findstr :8080  # Windows

# Use different port
# Edit backend/src/main/resources/application.yml
# Change server.port to 8081
```

### Android can't connect?
- Emulator: Use `http://10.0.2.2:8080/api/`
- Device: Use `http://YOUR_COMPUTER_IP:8080/api/`
- Check `AndroidManifest.xml` has `android:usesCleartextTraffic="true"`

### iOS can't connect?
- Simulator: Use `http://localhost:8080/api/`
- Device: Use `http://YOUR_COMPUTER_IP:8080/api/`
- Check `Info.plist` has `NSAppTransportSecurity` configured

## Test Credentials

Create these for testing:

```
Username: testuser
Email: test@example.com
Password: password123
```

## API Quick Test

```bash
# Register user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com",
    "password": "password123"
  }'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'
```

## What's Next?

- 📖 Read [README.md](README.md) for detailed information
- 🛠️ Read [SETUP_GUIDE.md](SETUP_GUIDE.md) for complete setup
- 📱 Explore the mobile apps and create posts
- 🎨 Customize the UI and add features
- 🚀 Deploy to production

## Project Structure

```
workspace/
├── backend/          → Spring Boot API
├── android-app/      → Android (Kotlin)
├── ios-app/          → iOS (Swift)
├── README.md         → Main documentation
├── SETUP_GUIDE.md    → Detailed setup
└── QUICK_START.md    → This file
```

---

**Happy Coding! 🎉**

Need help? Check:
1. [Complete Setup Guide](SETUP_GUIDE.md)
2. [Main README](README.md)
3. Component-specific READMEs in each directory
