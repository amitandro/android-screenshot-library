# Mobile App - iOS

Native iOS application built with Swift and UIKit that connects to the Spring Boot backend API.

## Features

- ✅ User authentication (Login/Register)
- ✅ JWT token management
- ✅ View all posts
- ✅ Create new posts
- ✅ Modern iOS UI with UIKit
- ✅ Pull-to-refresh
- ✅ Offline token storage (UserDefaults)
- ✅ RESTful API integration
- ✅ Async/Await networking

## Technology Stack

- **Language**: Swift 5.9+
- **UI Framework**: UIKit (Programmatic UI)
- **iOS Version**: iOS 13.0+
- **Architecture**: MVC pattern
- **Networking**: URLSession with async/await
- **Storage**: UserDefaults
- **Concurrency**: Swift Concurrency (async/await, Task)

## Project Structure

```
ios-app/
├── MobileApp/
│   ├── MobileApp/
│   │   ├── Models/               # Data models
│   │   │   ├── User.swift
│   │   │   ├── Post.swift
│   │   │   └── AuthModels.swift
│   │   ├── ViewControllers/      # View controllers
│   │   │   ├── LoginViewController.swift
│   │   │   ├── RegisterViewController.swift
│   │   │   ├── PostsViewController.swift
│   │   │   └── CreatePostViewController.swift
│   │   ├── Views/                # Custom views
│   │   │   └── PostCell.swift
│   │   ├── Services/             # API services
│   │   │   └── APIService.swift
│   │   ├── Utils/                # Utilities
│   │   │   ├── TokenManager.swift
│   │   │   └── Config.swift
│   │   ├── AppDelegate.swift
│   │   ├── SceneDelegate.swift
│   │   └── Info.plist
│   └── MobileApp.xcodeproj/
└── README.md
```

## Setup Instructions

### Prerequisites

- Xcode 15.0 or later
- macOS Ventura (13.0) or later
- iOS Simulator or physical iOS device
- CocoaPods or Swift Package Manager (optional, not required for this project)

### Installation

1. Open the project in Xcode:
   ```bash
   cd ios-app/MobileApp
   open MobileApp.xcodeproj
   ```

2. Configure backend URL:
   - Open `MobileApp/Utils/Config.swift`
   - Update the `baseURL` constant:
   ```swift
   static let baseURL = "http://YOUR_SERVER_IP:8080/api/"
   ```

   For local development:
   - **iOS Simulator**: Use `http://localhost:8080/api/`
   - **Physical device**: Use your computer's IP address (e.g., `http://192.168.1.100:8080/api/`)

3. Select a target device (Simulator or physical device)

4. Build and run the app:
   - Press `Cmd + R` or click the Run button in Xcode

## API Integration

The app connects to the Spring Boot backend and uses the following endpoints:

### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - Login user

### Users
- `GET /users` - Get all users
- `GET /users/me` - Get current user profile

### Posts
- `GET /posts` - Get all posts
- `POST /posts` - Create new post
- `PUT /posts/{id}` - Update post
- `DELETE /posts/{id}` - Delete post

## Running on Simulator

1. Select an iOS Simulator from the device list in Xcode
2. Make sure the backend is running on `http://localhost:8080`
3. Press `Cmd + R` to build and run
4. The app will automatically connect to `localhost`

## Running on Physical Device

1. Connect your iPhone/iPad via USB or Wi-Fi
2. Select your device from the device list in Xcode
3. Update `Config.baseURL` to use your computer's local IP address
4. You may need to configure code signing in Xcode:
   - Select the project in the navigator
   - Select the target
   - Go to "Signing & Capabilities"
   - Select your team or create a free Apple ID
5. Press `Cmd + R` to build and run

## Features Walkthrough

### 1. Authentication Flow
- App starts with login screen if not logged in
- Users can register new account or login with existing credentials
- JWT token is stored securely in UserDefaults
- Token is automatically included in all API requests via Authorization header

### 2. Posts List
- View all posts in a scrollable table view
- Pull-to-refresh to reload posts
- Tap "+" button to create new post
- Custom card-style cells with modern design

### 3. Create Post
- Modal presentation for creating posts
- Enter title and content
- Posts are automatically associated with logged-in user
- Real-time validation

### 4. Profile & Logout
- Logout from navigation bar
- Confirmation alert before logout
- Clears all stored credentials

## Code Architecture

### Models
- `User`, `Post` - Core data models
- `LoginRequest`, `RegisterRequest` - Request DTOs
- `AuthResponse` - Authentication response
- `ApiResponse<T>` - Generic API response wrapper

### Services
- `APIService` - Singleton service handling all API calls
- Uses Swift's async/await for clean asynchronous code
- Error handling with custom `APIError` enum

### Utils
- `TokenManager` - Singleton for secure token storage
- `Config` - Configuration constants

### View Controllers
- `LoginViewController` - User login
- `RegisterViewController` - User registration
- `PostsViewController` - Posts list with table view
- `CreatePostViewController` - Create new post

## Security Features

- JWT token authentication
- Secure token storage in UserDefaults
- HTTPS support (configure in production)
- App Transport Security configuration for development

## Troubleshooting

### Cannot connect to backend
- Check backend is running on the configured URL
- Verify `Config.baseURL` is correct
- For simulator, ensure `localhost` is used
- For device, ensure both device and computer are on the same network
- Check `Info.plist` has `NSAppTransportSecurity` configured for HTTP (development only)

### Build errors
- Clean build folder: `Cmd + Shift + K`
- Restart Xcode
- Delete derived data
- Check Swift version compatibility

### Code signing issues
- Add your Apple ID in Xcode preferences
- Use automatic code signing
- Or use a free developer account

### Token expired
- Login again to get new token
- Tokens expire after 24 hours by default

## Development Tips

1. **Debugging Network Calls**
   - Set breakpoints in `APIService`
   - Check Xcode console for network logs
   - Use Charles Proxy or similar tools

2. **UI Debugging**
   - Use Debug View Hierarchy in Xcode
   - Enable Auto Layout constraint debugging
   - Use Memory Graph Debugger

3. **Testing on Different Devices**
   - Test on various simulator sizes
   - Test on both iPhone and iPad
   - Test different iOS versions

## Future Enhancements

- [ ] Keychain storage for tokens (more secure than UserDefaults)
- [ ] SwiftUI version of the app
- [ ] Offline mode with local caching
- [ ] Push notifications
- [ ] Image upload support
- [ ] Dark mode optimization
- [ ] iPad-specific layouts
- [ ] Unit and UI tests

## Dependencies

This project uses no external dependencies - only native iOS frameworks:
- **UIKit** - User interface
- **Foundation** - Core utilities
- **Swift Concurrency** - Async/await

## License

Apache 2.0
