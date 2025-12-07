# iOS Mobile App

iOS application built with Swift and UIKit.

## Prerequisites

- Xcode 15.0 or later
- iOS 15.0 or later
- macOS 12.0 or later (for development)

## Getting Started

### Setup

1. Open `MobileApp.xcodeproj` in Xcode
2. Select your development team in Signing & Capabilities
3. Build and run the application

### Running the App

1. Open the project in Xcode
2. Select a simulator or connected device
3. Press `Cmd + R` to build and run

### Project Structure

```
ios/
├── MobileApp/
│   ├── MobileApp/
│   │   ├── AppDelegate.swift
│   │   ├── SceneDelegate.swift
│   │   ├── ViewController.swift
│   │   ├── Models/          # Data models
│   │   ├── Views/           # Custom views
│   │   ├── ViewModels/      # ViewModels (if using MVVM)
│   │   ├── Services/        # API services
│   │   ├── Network/         # Networking layer
│   │   ├── Resources/       # Assets, storyboards
│   │   └── Info.plist
│   └── MobileApp.xcodeproj
└── Package.swift            # Swift Package Manager
```

## Configuration

### API Base URL

Update the API base URL in your network service configuration:
- For Simulator: `http://localhost:8080/api`
- For Physical Device: Update to your computer's IP address

## Dependencies

The project uses Swift Package Manager for dependency management. Add dependencies in Xcode:
- File → Add Packages...

Common dependencies you might want to add:
- **Alamofire**: HTTP networking
- **SwiftyJSON**: JSON parsing
- **Kingfisher**: Image loading and caching

## Building

```bash
# Using xcodebuild
xcodebuild -project MobileApp.xcodeproj -scheme MobileApp -configuration Debug

# Or use Xcode GUI
# Product → Build (Cmd + B)
```

## Testing

```bash
# Run tests
xcodebuild test -project MobileApp.xcodeproj -scheme MobileApp -destination 'platform=iOS Simulator,name=iPhone 15'
```
