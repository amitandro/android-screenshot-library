# Architecture Documentation

## System Overview

The Screenshot Library is a multi-platform solution consisting of three main components:

1. **Android Application** - Native Android app for screenshot capture
2. **iOS Application** - Native iOS app for screenshot capture
3. **Spring Boot Backend** - RESTful API server for managing screenshots

```
┌─────────────────┐         ┌─────────────────┐
│                 │         │                 │
│  Android App    │         │   iOS App       │
│                 │         │                 │
│  - AIDL Service │         │  - UIKit        │
│  - Jetpack      │         │  - SwiftUI      │
│    Compose      │         │  - Combine      │
│  - Retrofit     │         │  - Alamofire    │
│                 │         │                 │
└────────┬────────┘         └────────┬────────┘
         │                           │
         │    HTTP/REST API          │
         │                           │
         └───────────┬───────────────┘
                     │
                     ▼
         ┌───────────────────────┐
         │                       │
         │  Spring Boot Backend  │
         │                       │
         │  - REST Controllers   │
         │  - Service Layer      │
         │  - JPA Repository     │
         │  - H2 Database        │
         │  - File Storage       │
         │                       │
         └───────────────────────┘
```

---

## Android Architecture

### Layer Structure

```
┌─────────────────────────────────────┐
│           Presentation Layer        │
│  - MainActivity (Compose)           │
│  - ViewModels                       │
│  - UI Components                    │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│           Domain Layer              │
│  - Use Cases                        │
│  - Business Logic                   │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│           Data Layer                │
│  - ScreenshotService (AIDL)         │
│  - API Client (Retrofit)            │
│  - Local Storage                    │
└─────────────────────────────────────┘
```

### Key Components

#### 1. AIDL Service
- **Purpose**: Inter-process communication for screenshot capture
- **Files**: 
  - `IScreenshotProvider.aidl` - Interface definition
  - `ScreenshotService.java` - Service implementation
- **Communication**: Bound service pattern

#### 2. UI Layer (Jetpack Compose)
- **MainActivity.kt**: Entry point and main screen
- **Composables**: Declarative UI components
- **State Management**: ViewModel + StateFlow

#### 3. Network Layer (Retrofit)
- **API Interface**: Defines endpoints
- **OkHttp Client**: HTTP client with interceptors
- **Gson Converter**: JSON serialization

### Data Flow

```
User Action → Compose UI → ViewModel → Service → AIDL → Screenshot
                                      ↓
                                  Retrofit API
                                      ↓
                                   Backend
```

---

## iOS Architecture

### Layer Structure

```
┌─────────────────────────────────────┐
│           View Layer                │
│  - ContentView (SwiftUI)            │
│  - Custom Views                     │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│        Service Layer                │
│  - ScreenshotService                │
│  - ScreenshotAPIService             │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│           Model Layer               │
│  - Screenshot Model                 │
│  - Response Models                  │
└─────────────────────────────────────┘
```

### Key Components

#### 1. Screenshot Capture
- **UIGraphicsImageRenderer**: Captures screen content
- **UIWindow**: Provides layer for rendering
- **FileManager**: Manages file storage

#### 2. UI Layer (SwiftUI)
- **ContentView**: Main interface
- **ObservableObject**: State management
- **@Published**: Reactive properties

#### 3. Network Layer (Alamofire)
- **ScreenshotAPIService**: API client
- **Multipart Upload**: File upload handling
- **Response Handlers**: Success/failure callbacks

### Data Flow

```
User Action → SwiftUI View → ScreenshotService → UIKit Capture
                                      ↓
                              API Service (Alamofire)
                                      ↓
                                   Backend
```

---

## Backend Architecture

### Spring Boot Layer Structure

```
┌─────────────────────────────────────┐
│        Controller Layer             │
│  - ScreenshotController             │
│  - Exception Handlers               │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│         Service Layer               │
│  - ScreenshotService                │
│  - Business Logic                   │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│      Repository Layer               │
│  - ScreenshotRepository             │
│  - JPA Implementation               │
└────────────────┬────────────────────┘
                 │
┌────────────────▼────────────────────┐
│        Database Layer               │
│  - H2 Database                      │
│  - File System Storage              │
└─────────────────────────────────────┘
```

### Key Components

#### 1. Controller Layer
- **REST Endpoints**: HTTP request handling
- **Validation**: Input validation
- **Response Formatting**: JSON responses
- **Exception Handling**: Error responses

#### 2. Service Layer
- **Business Logic**: Screenshot management
- **File Operations**: Save, retrieve, delete
- **Transaction Management**: Database operations

#### 3. Repository Layer
- **JPA Repository**: Database abstraction
- **Query Methods**: Custom queries
- **Entity Management**: CRUD operations

#### 4. Configuration
- **WebConfig**: CORS configuration
- **Application.yml**: Application settings
- **Bean Configuration**: Spring beans

### Request Flow

```
HTTP Request → Controller → Service → Repository → Database
                   ↓
              File System
                   ↓
             HTTP Response
```

---

## Data Models

### Database Schema

```sql
CREATE TABLE screenshots (
    id VARCHAR(255) PRIMARY KEY,
    filename VARCHAR(255) NOT NULL,
    file_path VARCHAR(500) NOT NULL,
    file_size BIGINT NOT NULL,
    device_type VARCHAR(50) NOT NULL,
    device_model VARCHAR(100) NOT NULL,
    timestamp TIMESTAMP NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP NOT NULL
);
```

### Entity Relationships

Currently, the system uses a single entity model. Future enhancements could include:

```
User (1) ─── (N) Screenshot
Device (1) ─── (N) Screenshot
Project (1) ─── (N) Screenshot
```

---

## Security Architecture

### Current Security Measures

1. **Input Validation**
   - File type validation
   - File size limits
   - Request parameter validation

2. **CORS Configuration**
   - Configured for mobile clients
   - Allowed origins and methods

3. **File Storage**
   - Unique filenames (UUID)
   - Separate storage directory
   - Path traversal prevention

### Recommended for Production

1. **Authentication & Authorization**
   ```
   Client → JWT Token → Backend → Validate → Resource
   ```

2. **HTTPS/TLS**
   - Encrypt data in transit
   - Certificate management
   - Certificate pinning on mobile

3. **Rate Limiting**
   - API throttling
   - DDoS protection

4. **Data Encryption**
   - Encrypt screenshots at rest
   - Secure key management

---

## Scalability Considerations

### Current Architecture
- Single server deployment
- In-memory database
- Local file storage

### Production Recommendations

1. **Load Balancing**
   ```
   Client → Load Balancer → [Backend 1, Backend 2, Backend N]
   ```

2. **Database**
   - PostgreSQL/MySQL for persistence
   - Database replication
   - Connection pooling

3. **File Storage**
   - Amazon S3 / Google Cloud Storage
   - CDN for file delivery
   - Distributed storage

4. **Caching**
   - Redis for session management
   - Cache frequently accessed data
   - CDN caching

5. **Microservices (Future)**
   ```
   ┌──────────────┐
   │  API Gateway │
   └──────┬───────┘
          │
   ┌──────▼───────────────────┐
   │   Upload Service         │
   │   Retrieval Service      │
   │   Analytics Service      │
   │   Notification Service   │
   └──────────────────────────┘
   ```

---

## Monitoring & Observability

### Recommended Tools

1. **Application Monitoring**
   - Spring Boot Actuator
   - Prometheus metrics
   - Grafana dashboards

2. **Logging**
   - Centralized logging (ELK Stack)
   - Log levels and rotation
   - Correlation IDs

3. **Tracing**
   - Distributed tracing (Jaeger/Zipkin)
   - Request flow visualization

4. **Alerts**
   - Error rate monitoring
   - Performance degradation
   - Disk space alerts

---

## Deployment Architecture

### Development Environment
```
Developer Machine
├── Android Studio (Android App)
├── Xcode (iOS App)
└── IntelliJ IDEA (Backend)
```

### Production Environment (Recommended)
```
┌────────────────────────────────────┐
│         Cloud Provider             │
│  (AWS/GCP/Azure)                   │
│                                    │
│  ┌──────────────────────────────┐ │
│  │  Container Orchestration     │ │
│  │  (Kubernetes/ECS)            │ │
│  │                              │ │
│  │  ┌──────────┐  ┌──────────┐ │ │
│  │  │ Backend  │  │ Backend  │ │ │
│  │  │   Pod    │  │   Pod    │ │ │
│  │  └──────────┘  └──────────┘ │ │
│  └──────────────────────────────┘ │
│                                    │
│  ┌──────────────────────────────┐ │
│  │  Managed Database            │ │
│  │  (RDS/Cloud SQL)             │ │
│  └──────────────────────────────┘ │
│                                    │
│  ┌──────────────────────────────┐ │
│  │  Object Storage              │ │
│  │  (S3/Cloud Storage)          │ │
│  └──────────────────────────────┘ │
└────────────────────────────────────┘
```

---

## Technology Stack Summary

| Component | Technologies |
|-----------|-------------|
| **Android** | Kotlin, Jetpack Compose, AIDL, Retrofit, OkHttp, Coroutines, Material Design 3 |
| **iOS** | Swift, SwiftUI, UIKit, Combine, Alamofire, CocoaPods |
| **Backend** | Spring Boot 3.2, Java 17, Spring Data JPA, Hibernate, Maven, H2 Database |
| **API** | REST, JSON, Multipart Form Data, Swagger/OpenAPI |
| **Build Tools** | Gradle 8.0, Maven 3.8, CocoaPods |

---

## Future Enhancements

1. **User Management**
   - User registration and authentication
   - Role-based access control
   - Team collaboration features

2. **Advanced Features**
   - Screenshot comparison
   - Annotation tools
   - OCR for text extraction
   - AI-powered analysis

3. **Cross-Platform**
   - Web dashboard
   - Desktop applications
   - Browser extensions

4. **Analytics**
   - Usage statistics
   - Device analytics
   - Performance metrics

5. **Integration**
   - CI/CD pipeline integration
   - Bug tracking systems
   - Cloud storage providers
   - Messaging platforms
