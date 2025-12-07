# iOS Application

Native iOS application built with Swift and UIKit.

## Features

- Swift 5.0+
- UIKit
- Swift Concurrency (async/await)
- URLSession for networking
- Modern iOS architecture
- Scene-based lifecycle

## Requirements

- Xcode 15.0 or later
- macOS with iOS SDK 15.0+
- Swift 5.0+
- iOS 15.0+ deployment target

## Setup

1. Open `MobileApp.xcodeproj` in Xcode
2. Select a simulator or connected device
3. Build and run (⌘R)

## Configuration

### API Base URL

Update the `baseURL` in `MobileApp/Network/ApiService.swift`:

- **iOS Simulator**: Use `http://localhost:8080/api/`
- **Physical Device**: Use your computer's IP address, e.g., `http://192.168.1.100:8080/api/`

### Network Security

The app allows arbitrary loads in `Info.plist` for development. For production, configure proper App Transport Security settings.

## Building

### Debug Build
- In Xcode: Product → Build (⌘B)

### Release Build
- In Xcode: Product → Archive

## Project Structure

```
MobileApp/
├── MobileApp/
│   ├── AppDelegate.swift
│   ├── SceneDelegate.swift
│   ├── ViewController.swift
│   ├── Network/
│   │   └── ApiService.swift
│   ├── Assets.xcassets/
│   ├── Base.lproj/
│   └── Info.plist
└── MobileApp.xcodeproj/
```

## Testing

Run tests in Xcode: Product → Test (⌘U)

## Deployment

1. Archive: Product → Archive
2. Distribute via App Store Connect or TestFlight
