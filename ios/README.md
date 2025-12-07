# iOS Mobile App

iOS application built with Swift for the mobile backend project.

## Prerequisites

- Xcode 15.0 or later
- iOS 15.0 or later
- macOS 12.0 or later (for development)

## Getting Started

1. Open the project in Xcode:
   ```bash
   cd ios
   open MobileApp.xcodeproj
   ```

2. Update the backend URL in `MobileApp/Network/ApiService.swift`:
   - For iOS Simulator: `http://localhost:8080/`
   - For Physical Device: Use your computer's IP address (e.g., `http://192.168.1.100:8080/`)

3. Select a simulator or connected device

4. Build and run the app (⌘R)

## Project Structure

```
ios/
├── MobileApp/
│   ├── AppDelegate.swift
│   ├── SceneDelegate.swift
│   ├── ViewController.swift
│   ├── Network/
│   │   └── ApiService.swift
│   ├── Base.lproj/
│   │   ├── Main.storyboard
│   │   └── LaunchScreen.storyboard
│   ├── Assets.xcassets/
│   └── Info.plist
└── MobileApp.xcodeproj/
```

## Features

- **Swift 5.0**: Modern iOS development
- **URLSession**: Native networking for API calls
- **Async/Await**: Modern asynchronous programming
- **Storyboard UI**: Interface Builder support

## Configuration

- **Deployment Target**: iOS 15.0
- **Swift Version**: 5.0
- **Bundle Identifier**: com.example.MobileApp

## Backend Integration

The app is configured to connect to the Spring Boot backend. Make sure the backend is running before testing API calls.

### Network Configuration

The app includes App Transport Security (ATS) settings to allow HTTP connections for development. For production, you should:

1. Use HTTPS
2. Update `Info.plist` to remove `NSAllowsArbitraryLoads`
3. Configure proper ATS exceptions if needed

## Building

### Debug Build
- In Xcode: Product → Build (⌘B)

### Release Build
- In Xcode: Product → Archive

## Testing

The project is set up for unit tests and UI tests. Add your test files in the appropriate test targets.
