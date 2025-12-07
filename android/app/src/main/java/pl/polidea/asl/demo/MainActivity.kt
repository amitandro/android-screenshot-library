package pl.polidea.asl.demo

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textview.MaterialTextView
import pl.polidea.asl.IScreenshotProvider
import pl.polidea.asl.demo.api.ApiClient
import pl.polidea.asl.demo.api.ScreenshotUploadRequest
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

class MainActivity : AppCompatActivity() {
    
    private var screenshotProvider: IScreenshotProvider? = null
    private lateinit var statusText: MaterialTextView
    private lateinit var takeScreenshotButton: MaterialButton
    private lateinit var uploadButton: MaterialButton
    private var lastScreenshotPath: String? = null
    
    private val aslServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            screenshotProvider = IScreenshotProvider.Stub.asInterface(binder)
            updateStatus()
        }
        
        override fun onServiceDisconnected(name: ComponentName?) {
            screenshotProvider = null
            updateStatus()
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        statusText = findViewById(R.id.statusText)
        takeScreenshotButton = findViewById(R.id.takeScreenshotButton)
        uploadButton = findViewById(R.id.uploadButton)
        
        takeScreenshotButton.setOnClickListener {
            takeScreenshot()
        }
        
        uploadButton.setOnClickListener {
            uploadLastScreenshot()
        }
        
        bindToScreenshotService()
    }
    
    private fun bindToScreenshotService() {
        val intent = Intent(this, pl.polidea.asl.ScreenshotService::class.java)
        bindService(intent, aslServiceConnection, Context.BIND_AUTO_CREATE)
    }
    
    private fun updateStatus() {
        val isAvailable = try {
            screenshotProvider?.isAvailable ?: false
        } catch (e: Exception) {
            false
        }
        
        statusText.text = if (isAvailable) {
            "Screenshot service is available"
        } else {
            "Screenshot service is NOT available. Please start the native service."
        }
        
        takeScreenshotButton.isEnabled = isAvailable
    }
    
    private fun takeScreenshot() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val path = screenshotProvider?.takeScreenshot()
                lastScreenshotPath = path
                
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Screenshot saved to: $path",
                        Toast.LENGTH_LONG
                    ).show()
                    uploadButton.isEnabled = true
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error taking screenshot: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
    
    private fun uploadLastScreenshot() {
        val path = lastScreenshotPath ?: return
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val file = File(path)
                if (!file.exists()) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@MainActivity,
                            "Screenshot file not found",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    return@launch
                }
                
                val request = ScreenshotUploadRequest(
                    deviceId = android.os.Build.MODEL,
                    platform = "android",
                    timestamp = System.currentTimeMillis(),
                    filePath = path
                )
                
                val response = ApiClient.screenshotApi.uploadScreenshot(request)
                
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Screenshot uploaded successfully!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error uploading: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        unbindService(aslServiceConnection)
    }
}
