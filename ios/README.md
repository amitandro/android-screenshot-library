# Mobile App - iOS

iOS application built with Swift and SwiftUI.

## Technologies

- **Swift 5.9**
- **SwiftUI** - Declarative UI
- **Async/Await** - Modern concurrency
- **URLSession** - Networking
- **UserDefaults** - Token storage
- **Combine** - Reactive programming

## Requirements

- Xcode 15+
- iOS 17.0+
- macOS Ventura+

## Setup

1. Open `MobileApp.xcodeproj` in Xcode
2. Configure backend URL in `Services/NetworkService.swift`:

```swift
#if targetEnvironment(simulator)
private let baseURL = "http://localhost:8080/api"
#else
private let baseURL = "http://YOUR_SERVER_IP:8080/api"
#endif
```

3. Select simulator or device
4. Press Run (⌘+R)

## Architecture

```
MobileApp/
├── MobileAppApp.swift      # App entry point
├── ContentView.swift       # Root view
├── Models/
│   ├── User.swift          # User models
│   └── Task.swift          # Task models
├── Services/
│   ├── NetworkService.swift   # API client
│   ├── AuthManager.swift      # Auth state
│   └── TaskService.swift      # Task operations
└── Views/
    ├── LoginView.swift        # Login
    ├── RegisterView.swift     # Register
    ├── MainTabView.swift      # Tab bar
    ├── TaskListView.swift     # Task list
    ├── TaskDetailView.swift   # Task detail
    ├── CreateTaskView.swift   # Create task
    └── ProfileView.swift      # Profile
```

## Features

- User authentication (login/register)
- Task list with statistics
- Create, edit, delete tasks
- Swipe actions
- Pull to refresh
- Native iOS design

## Build

1. Select target device/simulator
2. Product → Build (⌘+B)
3. Product → Run (⌘+R)

## Testing

1. Product → Test (⌘+U)

## App Transport Security

For development with HTTP, the app allows cleartext traffic. For production, use HTTPS.
