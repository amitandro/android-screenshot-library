package com.example.mobileapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileapp.databinding.ActivityMainBinding
import com.example.mobileapp.network.ApiService
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val apiService = ApiService.create()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnTestApi.setOnClickListener {
            testApiConnection()
        }
    }
    
    private fun testApiConnection() {
        lifecycleScope.launch {
            try {
                val response = apiService.getHealth()
                binding.tvResponse.text = "Status: ${response.status}\nMessage: ${response.message}"
                Toast.makeText(this@MainActivity, "API Connected!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                binding.tvResponse.text = "Error: ${e.message}"
                Toast.makeText(this@MainActivity, "Connection Failed", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
