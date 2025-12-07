# Architecture Documentation

## System Overview

The Screenshot Library is a cross-platform solution consisting of three main components:

1. **Android Application** - Native Android screenshot capture
2. **iOS Application** - Native iOS screenshot capture  
3. **Backend Server** - Centralized screenshot management

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                    Client Layer                              │
│  ┌──────────────────────┐    ┌──────────────────────┐       │
│  │   Android Client     │    │    iOS Client        │       │
│  │   ┌──────────────┐   │    │   ┌──────────────┐   │       │
│  │   │ MainActivity │   │    │   │ ContentView  │   │       │
│  │   └──────┬───────┘   │    │   └──────┬───────┘   │       │
│  │          │           │    │          │           │       │
│  │   ┌──────▼───────┐   │    │   ┌──────▼───────┐   │       │
│  │   │ Screenshot   │   │    │   │ Screenshot   │   │       │
│  │   │ Service      │   │    │   │ Manager      │   │       │
│  │   └──────┬───────┘   │    │   └──────┬───────┘   │       │
│  │          │           │    │          │           │       │
│  │   ┌──────▼───────┐   │    │   ┌──────▼───────┐   │       │
│  │   │ API Client   │   │    │   │ API Client   │   │       │
│  │   └──────┬───────┘   │    │   └──────┬───────┘   │       │
│  └──────────┼───────────┘    └──────────┼───────────┘       │
└─────────────┼──────────────────────────┼───────────────────┘
              │                          │
              └────────────┬─────────────┘
                          │ HTTP/REST
                          │
┌─────────────────────────▼─────────────────────────────────┐
│                   API Gateway Layer                        │
│              ┌─────────────────────────┐                   │
│              │  ScreenshotController   │                   │
│              └───────────┬─────────────┘                   │
└──────────────────────────┼─────────────────────────────────┘
                          │
┌─────────────────────────▼─────────────────────────────────┐
│                  Business Logic Layer                      │
│              ┌─────────────────────────┐                   │
│              │  ScreenshotService      │                   │
│              └───────────┬─────────────┘                   │
└──────────────────────────┼─────────────────────────────────┘
                          │
┌─────────────────────────▼─────────────────────────────────┐
│                  Data Access Layer                         │
│              ┌─────────────────────────┐                   │
│              │ ScreenshotRepository    │                   │
│              └───────────┬─────────────┘                   │
└──────────────────────────┼─────────────────────────────────┘
                          │
┌─────────────────────────▼─────────────────────────────────┐
│                   Persistence Layer                        │
│              ┌─────────────────────────┐                   │
│              │   H2 / PostgreSQL       │                   │
│              └─────────────────────────┘                   │
└───────────────────────────────────────────────────────────┘
```

## Android Architecture

### Component Overview

```
android/
├── app/                           # Application module
│   ├── MainActivity               # UI layer
│   ├── api/
│   │   ├── ApiClient             # Network configuration
│   │   └── ScreenshotApi         # API interface
│   └── AndroidManifest.xml       # App configuration
│
└── asl-library/                   # Library module
    ├── IScreenshotProvider.aidl   # Service interface
    └── ScreenshotService          # Service implementation
```

### Design Patterns

- **AIDL (Android Interface Definition Language)**: For IPC between app and service
- **Service Pattern**: Background screenshot service
- **Repository Pattern**: API client abstraction
- **Singleton Pattern**: ApiClient instance

### Data Flow

1. User taps "Take Screenshot"
2. MainActivity calls ScreenshotService via AIDL
3. Service captures screen using native methods
4. Screenshot saved to external storage
5. Path returned to MainActivity
6. User taps "Upload"
7. ApiClient sends metadata to backend
8. Response displayed to user

## iOS Architecture

### Component Overview

```
ios/
├── ScreenshotLibraryApp.swift     # App entry point
├── ContentView.swift              # Main UI (SwiftUI)
├── ScreenshotManager.swift        # Business logic
├── APIClient.swift                # Network layer
└── Models.swift                   # Data models
```

### Design Patterns

- **MVVM**: ScreenshotManager as ViewModel
- **Observer Pattern**: @StateObject and @Published
- **Singleton Pattern**: APIClient
- **Result Pattern**: Success/Failure handling

### Data Flow

1. User taps "Take Screenshot"
2. ContentView calls ScreenshotManager
3. Manager uses UIGraphicsImageRenderer
4. Screenshot saved to Documents
5. Image displayed in UI
6. User taps "Upload"
7. APIClient sends metadata to backend
8. Completion handler updates UI

## Backend Architecture

### Layered Architecture

```
backend/
├── controller/              # REST endpoints
│   └── ScreenshotController
├── service/                 # Business logic
│   └── ScreenshotService
├── repository/              # Data access
│   └── ScreenshotRepository
├── model/                   # Entities
│   └── Screenshot
├── dto/                     # Data transfer objects
├── exception/               # Error handling
└── config/                  # Configuration
```

### Design Patterns

- **MVC Pattern**: Controllers handle HTTP, Services handle logic
- **Repository Pattern**: JPA repositories for data access
- **DTO Pattern**: Separate request/response objects
- **Dependency Injection**: Spring's IoC container
- **Singleton Pattern**: Spring beans
- **Builder Pattern**: Lombok @Builder

### Request Flow

```
HTTP Request
    │
    ▼
ScreenshotController (REST Layer)
    │ - Validates input
    │ - Maps DTO
    ▼
ScreenshotService (Business Layer)
    │ - Business logic
    │ - Transaction management
    ▼
ScreenshotRepository (Data Layer)
    │ - JPA operations
    ▼
Database (H2/PostgreSQL)
    │
    ▼
Response propagated back up
```

## API Communication

### REST API Design

**Endpoints:**
- `POST /api/screenshots/upload` - Upload metadata
- `GET /api/screenshots` - List all
- `GET /api/screenshots/{id}` - Get by ID
- `GET /api/screenshots/device/{deviceId}` - Filter by device
- `GET /api/screenshots/platform/{platform}` - Filter by platform
- `DELETE /api/screenshots/{id}` - Delete

**Data Format:** JSON

**Authentication:** None (add JWT/OAuth for production)

### Request/Response Flow

```
Mobile App                    Backend
    │                            │
    │  POST /api/screenshots     │
    │  {deviceId, platform, ...} │
    │───────────────────────────>│
    │                            │ Validate
    │                            │ Save to DB
    │                            │
    │  {id, message, url}        │
    │<───────────────────────────│
    │                            │
```

## Data Model

### Screenshot Entity

```java
@Entity
class Screenshot {
    Long id;              // Primary key
    String deviceId;      // Device identifier
    String platform;      // "android" or "ios"
    Long timestamp;       // Unix timestamp
    String filePath;      // Path on device
    LocalDateTime uploadedAt;  // Server timestamp
    String notes;         // Optional notes
    String deviceModel;   // Device model
    String osVersion;     // OS version
}
```

### Database Schema

```sql
CREATE TABLE screenshots (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id VARCHAR(255) NOT NULL,
    platform VARCHAR(50) NOT NULL,
    timestamp BIGINT NOT NULL,
    file_path VARCHAR(1000) NOT NULL,
    uploaded_at TIMESTAMP NOT NULL,
    notes VARCHAR(2000),
    device_model VARCHAR(255),
    os_version VARCHAR(255)
);

CREATE INDEX idx_device_id ON screenshots(device_id);
CREATE INDEX idx_platform ON screenshots(platform);
CREATE INDEX idx_uploaded_at ON screenshots(uploaded_at);
```

## Security Considerations

### Android
- ADB access required (development only)
- Storage permissions needed
- Network security config for cleartext HTTP (dev only)

### iOS
- Photo library permissions
- App Transport Security for HTTPS (production)
- Keychain for sensitive data

### Backend
- Input validation with Bean Validation
- SQL injection prevention via JPA
- CORS configuration
- Rate limiting (recommended for production)
- Authentication (recommended for production)

## Scalability

### Current Limitations
- In-memory H2 database
- No file storage (metadata only)
- Single server instance

### Production Recommendations

1. **Database**
   - PostgreSQL with connection pooling
   - Read replicas for scaling
   - Proper indexing

2. **File Storage**
   - AWS S3 / Google Cloud Storage
   - CDN for serving images
   - Presigned URLs for uploads

3. **Backend**
   - Load balancer (nginx/AWS ALB)
   - Multiple app instances
   - Redis for caching
   - Message queue for async processing

4. **Mobile**
   - Retry logic
   - Local queue for failed uploads
   - Background upload service

## Performance Optimization

### Android
- Use WorkManager for uploads
- Compress images before upload
- Cache API responses

### iOS
- Use URLSession background tasks
- Image compression
- Implement NSCache

### Backend
- Enable JPA second-level cache
- Use pagination for large results
- Implement database indexing
- Add response compression

## Monitoring & Logging

### Android
- Logcat for debugging
- Firebase Crashlytics (optional)
- Analytics events

### iOS
- OSLog for system logging
- Firebase Analytics (optional)
- Crash reporting

### Backend
- Structured logging with SLF4J
- Application metrics (Actuator)
- Database query logging
- API request/response logging

## Testing Strategy

### Android
- Unit tests: Service logic
- Integration tests: API client
- UI tests: Espresso

### iOS
- Unit tests: ScreenshotManager
- Integration tests: APIClient
- UI tests: XCTest

### Backend
- Unit tests: Service layer
- Integration tests: Controller + DB
- Contract tests: API specification

## Deployment

### Android
- Google Play Store
- Internal distribution (Firebase App Distribution)
- APK/AAB artifacts

### iOS
- Apple App Store
- TestFlight for beta
- IPA artifacts

### Backend
- Docker container
- Kubernetes deployment
- AWS/GCP/Azure
- Database migrations (Flyway/Liquibase)

---

This architecture is designed for:
- **Modularity**: Clear separation of concerns
- **Testability**: Each layer independently testable
- **Maintainability**: Standard patterns and practices
- **Scalability**: Can be extended for production use
