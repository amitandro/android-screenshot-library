# iOS Screenshot Library

Native iOS application for capturing and managing screenshots.

## Features

- Native screenshot capture using UIKit
- SwiftUI-based modern interface
- Backend API integration
- Photo library support

## Requirements

- Xcode 14 or later
- iOS 15.0+
- CocoaPods

## Installation

1. Install CocoaPods dependencies:
```bash
pod install
```

2. Open the workspace in Xcode:
```bash
open ScreenshotLibrary.xcworkspace
```

## Project Structure

```
ScreenshotLibrary/
├── ScreenshotLibrary/
│   ├── Views/              # SwiftUI views
│   ├── Services/           # Business logic and API services
│   ├── Models/             # Data models
│   └── Assets.xcassets/    # Images and colors
└── Podfile
```

## Configuration

### API Endpoint

Update the backend URL in `Services/ScreenshotService.swift`:
```swift
let url = URL(string: "http://localhost:8080/api/screenshots/upload")
```

### Info.plist

Required privacy descriptions:
- Photo Library Usage Description
- Camera Usage Description

## Usage

1. Build and run the app in Xcode
2. Tap "Take Screenshot" to capture the current screen
3. Screenshot is automatically saved to the device

## Architecture

- **SwiftUI**: Declarative UI framework
- **Combine**: Reactive programming
- **URLSession**: Network communication
- **MVVM Pattern**: Model-View-ViewModel architecture

## Dependencies

- **Alamofire**: HTTP networking
- **SwiftyJSON**: JSON parsing

## Building for Release

1. Archive the app: `Product > Archive`
2. Export for App Store or Ad Hoc distribution
3. Follow Apple's submission guidelines

## Testing

Run tests in Xcode:
```bash
Cmd + U
```

## Troubleshooting

### Common Issues

1. **Pod install fails**: Update CocoaPods: `sudo gem install cocoapods`
2. **Build errors**: Clean build folder: `Cmd + Shift + K`
3. **Network errors**: Check API endpoint and ensure backend is running
