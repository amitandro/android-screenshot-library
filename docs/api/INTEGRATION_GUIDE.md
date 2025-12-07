# Integration Guide

This guide explains how to integrate the Screenshot Library API with Android and iOS applications.

## Table of Contents
1. [Android Integration](#android-integration)
2. [iOS Integration](#ios-integration)
3. [Common Scenarios](#common-scenarios)
4. [Best Practices](#best-practices)

---

## Android Integration

### 1. Setup Dependencies

Add Retrofit dependencies in `app/build.gradle`:

```gradle
dependencies {
    implementation 'com.squareup.retrofit2:retrofit:2.9.0'
    implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
    implementation 'com.squareup.okhttp3:logging-interceptor:4.11.0'
}
```

### 2. Create API Interface

```kotlin
interface ScreenshotApi {
    @Multipart
    @POST("api/screenshots/upload")
    suspend fun uploadScreenshot(
        @Part file: MultipartBody.Part,
        @Part("deviceType") deviceType: RequestBody,
        @Part("deviceModel") deviceModel: RequestBody,
        @Part("description") description: RequestBody?
    ): Response<UploadResponse>
    
    @GET("api/screenshots")
    suspend fun getAllScreenshots(): Response<List<Screenshot>>
    
    @GET("api/screenshots/{id}")
    suspend fun getScreenshotById(@Path("id") id: String): Response<Screenshot>
    
    @DELETE("api/screenshots/{id}")
    suspend fun deleteScreenshot(@Path("id") id: String): Response<DeleteResponse>
}
```

### 3. Create Retrofit Instance

```kotlin
object ApiClient {
    private const val BASE_URL = "http://10.0.2.2:8080/" // For Android Emulator
    // Use "http://localhost:8080/" for physical device on same network
    
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()
    
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    val screenshotApi: ScreenshotApi = retrofit.create(ScreenshotApi::class.java)
}
```

### 4. Upload Screenshot

```kotlin
suspend fun uploadScreenshot(screenshotPath: String) {
    try {
        val file = File(screenshotPath)
        val requestFile = file.asRequestBody("image/png".toMediaTypeOrNull())
        val filePart = MultipartBody.Part.createFormData("file", file.name, requestFile)
        
        val deviceType = "ANDROID".toRequestBody("text/plain".toMediaTypeOrNull())
        val deviceModel = Build.MODEL.toRequestBody("text/plain".toMediaTypeOrNull())
        
        val response = ApiClient.screenshotApi.uploadScreenshot(
            file = filePart,
            deviceType = deviceType,
            deviceModel = deviceModel,
            description = null
        )
        
        if (response.isSuccessful) {
            Log.d("Upload", "Success: ${response.body()}")
        } else {
            Log.e("Upload", "Error: ${response.errorBody()?.string()}")
        }
    } catch (e: Exception) {
        Log.e("Upload", "Exception: ${e.message}")
    }
}
```

### 5. Data Models

```kotlin
data class UploadResponse(
    val success: Boolean,
    val message: String,
    val screenshotId: String?,
    val filename: String?
)

data class Screenshot(
    val id: String,
    val filename: String,
    val filePath: String,
    val fileSize: Long,
    val deviceType: String,
    val deviceModel: String,
    val timestamp: String,
    val description: String?,
    val createdAt: String
)

data class DeleteResponse(
    val success: Boolean,
    val message: String
)
```

---

## iOS Integration

### 1. Setup Dependencies

Add Alamofire in `Podfile`:

```ruby
pod 'Alamofire', '~> 5.8'
```

Run:
```bash
pod install
```

### 2. Create API Service

```swift
import Alamofire
import Foundation

class ScreenshotAPIService {
    static let shared = ScreenshotAPIService()
    
    private let baseURL = "http://localhost:8080"
    
    func uploadScreenshot(
        imageData: Data,
        deviceType: String,
        deviceModel: String,
        description: String? = nil,
        completion: @escaping (Result<UploadResponse, Error>) -> Void
    ) {
        let url = "\(baseURL)/api/screenshots/upload"
        
        AF.upload(
            multipartFormData: { multipartFormData in
                multipartFormData.append(
                    imageData,
                    withName: "file",
                    fileName: "screenshot.png",
                    mimeType: "image/png"
                )
                multipartFormData.append(
                    Data(deviceType.utf8),
                    withName: "deviceType"
                )
                multipartFormData.append(
                    Data(deviceModel.utf8),
                    withName: "deviceModel"
                )
                if let desc = description {
                    multipartFormData.append(
                        Data(desc.utf8),
                        withName: "description"
                    )
                }
            },
            to: url,
            method: .post
        )
        .responseDecodable(of: UploadResponse.self) { response in
            switch response.result {
            case .success(let uploadResponse):
                completion(.success(uploadResponse))
            case .failure(let error):
                completion(.failure(error))
            }
        }
    }
    
    func getAllScreenshots(completion: @escaping (Result<[Screenshot], Error>) -> Void) {
        let url = "\(baseURL)/api/screenshots"
        
        AF.request(url, method: .get)
            .responseDecodable(of: [Screenshot].self) { response in
                switch response.result {
                case .success(let screenshots):
                    completion(.success(screenshots))
                case .failure(let error):
                    completion(.failure(error))
                }
            }
    }
    
    func deleteScreenshot(id: String, completion: @escaping (Result<DeleteResponse, Error>) -> Void) {
        let url = "\(baseURL)/api/screenshots/\(id)"
        
        AF.request(url, method: .delete)
            .responseDecodable(of: DeleteResponse.self) { response in
                switch response.result {
                case .success(let deleteResponse):
                    completion(.success(deleteResponse))
                case .failure(let error):
                    completion(.failure(error))
                }
            }
    }
}
```

### 3. Data Models

```swift
struct UploadResponse: Codable {
    let success: Bool
    let message: String
    let screenshotId: String?
    let filename: String?
}

struct Screenshot: Codable {
    let id: String
    let filename: String
    let filePath: String
    let fileSize: Int64
    let deviceType: String
    let deviceModel: String
    let timestamp: String
    let description: String?
    let createdAt: String
}

struct DeleteResponse: Codable {
    let success: Bool
    let message: String
}
```

### 4. Usage Example

```swift
// Upload screenshot
if let imageData = image.pngData() {
    ScreenshotAPIService.shared.uploadScreenshot(
        imageData: imageData,
        deviceType: "IOS",
        deviceModel: UIDevice.current.model,
        description: "Settings screen"
    ) { result in
        switch result {
        case .success(let response):
            print("Uploaded: \(response.screenshotId ?? "unknown")")
        case .failure(let error):
            print("Error: \(error.localizedDescription)")
        }
    }
}

// Get all screenshots
ScreenshotAPIService.shared.getAllScreenshots { result in
    switch result {
    case .success(let screenshots):
        print("Found \(screenshots.count) screenshots")
    case .failure(let error):
        print("Error: \(error.localizedDescription)")
    }
}
```

---

## Common Scenarios

### Scenario 1: Capture and Upload Screenshot

**Android:**
```kotlin
viewModelScope.launch {
    // Capture screenshot using service
    val screenshotPath = screenshotProvider?.takeScreenshot()
    
    // Upload to backend
    if (screenshotPath != null) {
        uploadScreenshot(screenshotPath)
    }
}
```

**iOS:**
```swift
screenshotService.captureScreenshot { result in
    switch result {
    case .success(let path):
        // Read image data
        if let imageData = try? Data(contentsOf: URL(fileURLWithPath: path)) {
            // Upload to backend
            ScreenshotAPIService.shared.uploadScreenshot(
                imageData: imageData,
                deviceType: "IOS",
                deviceModel: UIDevice.current.model
            ) { uploadResult in
                // Handle result
            }
        }
    case .failure(let error):
        print("Capture failed: \(error)")
    }
}
```

### Scenario 2: List Recent Screenshots

**Android:**
```kotlin
viewModelScope.launch {
    try {
        val response = ApiClient.screenshotApi.getAllScreenshots()
        if (response.isSuccessful) {
            val screenshots = response.body()
            // Update UI
        }
    } catch (e: Exception) {
        // Handle error
    }
}
```

**iOS:**
```swift
ScreenshotAPIService.shared.getAllScreenshots { result in
    switch result {
    case .success(let screenshots):
        // Update UI
        DispatchQueue.main.async {
            self.screenshots = screenshots
        }
    case .failure(let error):
        // Handle error
    }
}
```

---

## Best Practices

### 1. Error Handling

Always implement proper error handling:

```kotlin
// Android
try {
    val response = api.uploadScreenshot(...)
    when {
        response.isSuccessful -> // Handle success
        response.code() == 400 -> // Bad request
        response.code() == 500 -> // Server error
        else -> // Other errors
    }
} catch (e: IOException) {
    // Network error
} catch (e: Exception) {
    // Other exceptions
}
```

### 2. Network Connectivity Check

```kotlin
// Android
fun isNetworkAvailable(context: Context): Boolean {
    val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = connectivityManager.activeNetwork ?: return false
    val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
    return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}
```

### 3. Compression

Compress images before uploading to reduce bandwidth:

```kotlin
// Android
fun compressImage(imagePath: String): ByteArray {
    val bitmap = BitmapFactory.decodeFile(imagePath)
    val outputStream = ByteArrayOutputStream()
    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
    return outputStream.toByteArray()
}
```

### 4. Retry Logic

Implement retry logic for failed uploads:

```kotlin
// Android with Retrofit
val okHttpClient = OkHttpClient.Builder()
    .addInterceptor(RetryInterceptor(maxRetries = 3))
    .build()
```

### 5. Background Upload

Use WorkManager (Android) or Background Tasks (iOS) for reliable uploads:

```kotlin
// Android WorkManager
class UploadWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val screenshotPath = inputData.getString("screenshot_path") ?: return Result.failure()
        
        return try {
            uploadScreenshot(screenshotPath)
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
```

### 6. Caching

Implement caching to reduce API calls:

```kotlin
// Android with Room
@Entity(tableName = "screenshots")
data class ScreenshotEntity(
    @PrimaryKey val id: String,
    val filename: String,
    val timestamp: Long,
    // other fields
)
```

---

## Security Considerations

1. **Use HTTPS in production**
2. **Implement authentication** (OAuth2, JWT)
3. **Validate file types** on client side
4. **Limit file sizes** before upload
5. **Handle sensitive data** appropriately
6. **Use certificate pinning** for additional security

---

## Troubleshooting

### Android Emulator Can't Connect to Backend

Use `10.0.2.2` instead of `localhost`:
```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/"
```

### iOS Simulator Can't Connect to Backend

Ensure backend is running and use `localhost` or your Mac's IP address.

### CORS Errors

Verify CORS is properly configured in the backend `WebConfig.java`.

### Large File Upload Timeout

Increase timeout values:
```kotlin
// Android
.connectTimeout(60, TimeUnit.SECONDS)
.readTimeout(60, TimeUnit.SECONDS)
.writeTimeout(60, TimeUnit.SECONDS)
```
