# Mobile App - Android (MVVM Architecture)

Android application built with Kotlin, Jetpack Compose, and Clean Architecture with MVVM pattern.

## 🏗 Architecture

This project follows **Clean Architecture** with **MVVM** (Model-View-ViewModel) pattern:

```
┌─────────────────────────────────────────────────────────┐
│                    Presentation Layer                    │
│  ┌─────────────────┐    ┌─────────────────────────────┐│
│  │     Views       │◄───│        ViewModels           ││
│  │  (Composables)  │    │  (StateFlow + Events)       ││
│  └─────────────────┘    └─────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────┐
│                      Domain Layer                        │
│  ┌─────────────────┐    ┌─────────────────────────────┐│
│  │   Use Cases     │    │    Domain Models            ││
│  │  (Business      │    │    Repository Interfaces    ││
│  │   Logic)        │    │                             ││
│  └─────────────────┘    └─────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────┐
│                       Data Layer                         │
│  ┌─────────────────┐    ┌─────────────────────────────┐│
│  │  Repositories   │    │     Data Sources            ││
│  │  (Impl)         │    │  (API, DataStore)           ││
│  └─────────────────┘    └─────────────────────────────┘│
└─────────────────────────────────────────────────────────┘
```

## 📁 Project Structure

```
app/src/main/java/com/app/mobile/
│
├── data/                           # Data Layer
│   ├── api/                        # Retrofit API service
│   │   └── ApiService.kt
│   ├── model/                      # DTOs (Data Transfer Objects)
│   │   ├── UserDto.kt
│   │   └── TaskDto.kt
│   └── repository/                 # Repository implementations
│       ├── AuthRepositoryImpl.kt
│       └── TaskRepositoryImpl.kt
│
├── domain/                         # Domain Layer (Pure Kotlin)
│   ├── model/                      # Domain models
│   │   ├── User.kt
│   │   └── Task.kt
│   ├── repository/                 # Repository interfaces
│   │   ├── AuthRepository.kt
│   │   └── TaskRepository.kt
│   └── usecase/                    # Use cases (Business logic)
│       ├── auth/
│       │   ├── LoginUseCase.kt
│       │   ├── RegisterUseCase.kt
│       │   ├── LogoutUseCase.kt
│       │   └── GetAuthStateUseCase.kt
│       └── task/
│           ├── GetTasksUseCase.kt
│           ├── GetTaskUseCase.kt
│           ├── GetTaskStatsUseCase.kt
│           ├── CreateTaskUseCase.kt
│           ├── UpdateTaskStatusUseCase.kt
│           └── DeleteTaskUseCase.kt
│
├── di/                             # Dependency Injection
│   ├── AppModule.kt                # Network & API providers
│   └── RepositoryModule.kt         # Repository bindings
│
├── ui/                             # Presentation Layer
│   ├── MobileApp.kt                # Navigation host
│   ├── MainViewModel.kt            # App-level ViewModel
│   ├── navigation/
│   │   └── AppNavigation.kt        # Route definitions
│   ├── screens/
│   │   ├── auth/
│   │   │   ├── LoginScreen.kt      # View
│   │   │   ├── RegisterScreen.kt   # View
│   │   │   └── AuthViewModel.kt    # ViewModel
│   │   ├── home/
│   │   │   ├── HomeScreen.kt       # View
│   │   │   └── HomeViewModel.kt    # ViewModel
│   │   └── task/
│   │       ├── CreateTaskScreen.kt # View
│   │       ├── TaskDetailScreen.kt # View
│   │       └── TaskViewModel.kt    # ViewModel
│   ├── components/                 # Reusable UI components
│   │   └── TaskCard.kt
│   └── theme/                      # Material theme
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
│
└── util/                           # Utilities
```

## 🎯 MVVM Implementation

### ViewModel Pattern

Each ViewModel follows a **unidirectional data flow** pattern:

```kotlin
// 1. UI State - Immutable data class representing screen state
data class HomeUiState(
    val isLoading: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val error: String? = null
)

// 2. Events - Sealed class representing user actions
sealed class HomeEvent {
    object LoadTasks : HomeEvent()
    data class UpdateTaskStatus(val taskId: Long, val status: TaskStatus) : HomeEvent()
}

// 3. ViewModel - Processes events and updates state
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadTasks -> loadTasks()
            // ...
        }
    }
}

// 4. View (Composable) - Observes state and sends events
@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    
    // Render UI based on state
    // Send events to ViewModel
    Button(onClick = { viewModel.onEvent(HomeEvent.LoadTasks) })
}
```

### Use Cases

Use cases encapsulate business logic and validation:

```kotlin
class CreateTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(
        title: String,
        description: String?,
        priority: TaskPriority
    ): Result<Task> {
        // Validate input
        if (title.isBlank()) {
            return Result.failure(IllegalArgumentException("Title cannot be empty"))
        }
        // Execute business logic
        return taskRepository.createTask(title, description, priority)
    }
}
```

### Repository Pattern

Repositories abstract data sources:

```kotlin
// Interface in domain layer
interface TaskRepository {
    suspend fun getTasks(): Result<List<Task>>
    suspend fun createTask(...): Result<Task>
}

// Implementation in data layer
class TaskRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : TaskRepository {
    override suspend fun getTasks(): Result<List<Task>> {
        // Implementation with API calls
    }
}
```

## 🛠 Technologies

| Category | Technology |
|----------|------------|
| Language | Kotlin 1.9 |
| UI | Jetpack Compose + Material 3 |
| Architecture | Clean Architecture + MVVM |
| DI | Hilt |
| Networking | Retrofit + OkHttp |
| Async | Kotlin Coroutines + Flow |
| State | StateFlow |
| Storage | DataStore Preferences |
| Navigation | Navigation Compose |

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox+
- Android SDK 26+ (Android 8.0)
- Kotlin 1.9+

### Setup

1. Open project in Android Studio
2. Sync Gradle files
3. Configure backend URL in `app/build.gradle.kts`:

```kotlin
buildConfigField("String", "BASE_URL", "\"http://10.0.2.2:8080/api/\"")
```

4. Run on emulator or device

### Build Commands

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test
```

## 📋 Features

- ✅ User authentication (Login/Register)
- ✅ JWT token management
- ✅ Task CRUD operations
- ✅ Task status management
- ✅ Task statistics dashboard
- ✅ Pull to refresh
- ✅ Material 3 theming

## 🧪 Testing

```bash
# Unit tests
./gradlew test

# Instrumented tests
./gradlew connectedTest
```

## 📚 Key Principles

1. **Separation of Concerns** - Each layer has distinct responsibility
2. **Dependency Inversion** - Domain layer doesn't depend on data layer
3. **Single Source of Truth** - StateFlow as single source for UI state
4. **Unidirectional Data Flow** - Events → ViewModel → State → UI
5. **Testability** - Use cases and ViewModels easily unit testable
