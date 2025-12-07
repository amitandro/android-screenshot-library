package pl.polidea.asl.demo.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ScreenshotApi {
    
    @POST("api/screenshots/upload")
    suspend fun uploadScreenshot(@Body request: ScreenshotUploadRequest): ScreenshotUploadResponse
    
    @GET("api/screenshots")
    suspend fun getAllScreenshots(): List<ScreenshotMetadata>
}

data class ScreenshotUploadRequest(
    val deviceId: String,
    val platform: String,
    val timestamp: Long,
    val filePath: String
)

data class ScreenshotUploadResponse(
    val id: Long,
    val message: String,
    val url: String?
)

data class ScreenshotMetadata(
    val id: Long,
    val deviceId: String,
    val platform: String,
    val timestamp: Long,
    val filePath: String,
    val uploadedAt: String
)
