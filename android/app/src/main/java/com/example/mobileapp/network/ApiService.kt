package com.example.mobileapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class HealthResponse(
    val status: String,
    val message: String
)

interface ApiService {
    @GET("/api/health")
    suspend fun getHealth(): HealthResponse
    
    @GET("/api/hello")
    suspend fun getHello(): Map<String, String>
    
    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080" // Android emulator localhost
        
        fun create(): ApiService {
            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            
            return retrofit.create(ApiService::class.java)
        }
    }
}
