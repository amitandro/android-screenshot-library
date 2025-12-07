package com.asl.screenshot

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.asl.screenshot.ui.theme.AndroidScreenshotLibraryTheme
import pl.polidea.asl.IScreenshotProvider
import pl.polidea.asl.ScreenshotService

class MainActivity : ComponentActivity() {
    private val TAG = "MainActivity"
    private var screenshotProvider: IScreenshotProvider? = null
    private var isServiceBound = false
    
    private val aslServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            screenshotProvider = IScreenshotProvider.Stub.asInterface(binder)
            isServiceBound = true
            Log.d(TAG, "Screenshot service connected")
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            screenshotProvider = null
            isServiceBound = false
            Log.d(TAG, "Screenshot service disconnected")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Bind to the screenshot service
        bindScreenshotService()
        
        setContent {
            AndroidScreenshotLibraryTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ScreenshotScreen(
                        onTakeScreenshot = { takeScreenshot() }
                    )
                }
            }
        }
    }
    
    private fun bindScreenshotService() {
        val intent = Intent()
        intent.setClass(this, ScreenshotService::class.java)
        bindService(intent, aslServiceConnection, Context.BIND_AUTO_CREATE)
    }
    
    private fun takeScreenshot(): String {
        return try {
            if (screenshotProvider?.isAvailable() == true) {
                val path = screenshotProvider?.takeScreenshot()
                Log.d(TAG, "Screenshot saved to: $path")
                path ?: "Error: Screenshot path is null"
            } else {
                "Native service not available"
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error taking screenshot", e)
            "Error: ${e.message}"
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        if (isServiceBound) {
            unbindService(aslServiceConnection)
            isServiceBound = false
        }
    }
}

@Composable
fun ScreenshotScreen(onTakeScreenshot: () -> String) {
    var screenshotResult by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Android Screenshot Library",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )
        
        Button(
            onClick = {
                screenshotResult = onTakeScreenshot()
            },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Take Screenshot")
        }
        
        screenshotResult?.let { result ->
            Text(
                text = result,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}
