package com.example.mobileapp.network

import com.example.mobileapp.model.HealthResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    
    @GET("health")
    suspend fun getHealth(): Response<HealthResponse>
    
    // Add more endpoints here as you develop the API
}
