package com.example.mobileapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("api/v1/health")
    suspend fun getHealth(): Map<String, String>

    @GET("api/v1/hello")
    suspend fun getHello(): Map<String, String>

    companion object {
        private const val BASE_URL = "http://10.0.2.2:8080/" // Android emulator localhost

        fun create(): ApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(ApiService::class.java)
        }
    }
}
