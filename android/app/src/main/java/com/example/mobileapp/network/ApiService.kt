package com.example.mobileapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Body

interface ApiService {
    @GET("health")
    suspend fun checkHealth(): HealthResponse
    
    @GET("users/{id}")
    suspend fun getUser(@Path("id") id: Long): ApiResponse<User>
    
    @POST("users")
    suspend fun createUser(@Body userData: Map<String, String>): ApiResponse<User>
    
    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080/api/" // Use 10.0.2.2 for Android emulator
        
        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}

data class HealthResponse(
    val status: String,
    val message: String
)

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T?
)

data class User(
    val id: Long,
    val name: String,
    val email: String
)
