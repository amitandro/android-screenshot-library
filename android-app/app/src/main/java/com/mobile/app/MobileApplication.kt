package com.mobile.app

import android.app.Application
import com.mobile.app.data.Repository
import com.mobile.app.network.RetrofitClient
import com.mobile.app.util.TokenManager

class MobileApplication : Application() {
    
    lateinit var tokenManager: TokenManager
        private set
    
    lateinit var repository: Repository
        private set
    
    override fun onCreate() {
        super.onCreate()
        
        tokenManager = TokenManager(this)
        val apiService = RetrofitClient.create(tokenManager)
        repository = Repository(apiService)
    }
}
