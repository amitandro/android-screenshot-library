# iOS Screenshot Library

This iOS application demonstrates screenshot capture functionality with backend integration.

## Features

- Native iOS screenshot capture using UIKit
- SwiftUI-based user interface
- Backend integration for screenshot upload
- Modern iOS architecture with MVVM pattern

## Requirements

- iOS 15.0+
- Xcode 14.0+
- Swift 5.7+
- CocoaPods

## Setup

1. Install dependencies:
```bash
cd ios
pod install
```

2. Open the workspace:
```bash
open ScreenshotLibrary.xcworkspace
```

3. Build and run the project in Xcode

## Architecture

- **ContentView.swift**: Main UI view
- **ScreenshotManager.swift**: Screenshot capture logic
- **APIClient.swift**: Network communication with backend
- **Models.swift**: Data models for API requests/responses

## Usage

1. Launch the app
2. Tap "Take Screenshot" to capture the current screen
3. Tap "Upload to Backend" to send the screenshot to the server

## API Integration

The app communicates with the Spring Boot backend at `http://localhost:8080/api/screenshots/`

For production, update the `baseURL` in `APIClient.swift`.
