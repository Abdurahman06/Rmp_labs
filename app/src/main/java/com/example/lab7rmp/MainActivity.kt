package com.example.lab7rmp

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab7rmp.ui.theme.Lab7rmpTheme

class MainActivity : ComponentActivity() {

    private var mService: BoundService? = null
    private var mBound = false

    /** Defines callbacks for service binding, passed to bindService()  */
    private val connection = object : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, service: IBinder) {
            val binder = service as BoundService.LocalBinder
            mService = binder.getService()
            mBound = true
            Toast.makeText(this@MainActivity, "Bound to Service", Toast.LENGTH_SHORT).show()
        }

        override fun onServiceDisconnected(arg0: ComponentName) {
            mBound = false
            mService = null
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Request Notification Permission for Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 101)
        }

        setContent {
            Lab7rmpTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ServiceControlScreen(
                        modifier = Modifier.padding(innerPadding),
                        onStartSimple = { startSimpleService() },
                        onStopSimple = { stopSimpleService() },
                        onStartForeground = { startForegroundService() },
                        onStopForeground = { stopForegroundService() },
                        onBind = { bindToService() },
                        onUnbind = { unbindFromService() },
                        onGetRandom = { mService?.randomNumber ?: -1 }
                    )
                }
            }
        }
    }

    private fun startSimpleService() {
        startService(Intent(this, SimpleService::class.java))
    }

    private fun stopSimpleService() {
        stopService(Intent(this, SimpleService::class.java))
    }

    private fun startForegroundService() {
        val intent = Intent(this, ForegroundService::class.java)
        intent.putExtra("inputExtra", "Service is running in background...")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(intent)
        } else {
            startService(intent)
        }
    }

    private fun stopForegroundService() {
        stopService(Intent(this, ForegroundService::class.java))
    }

    private fun bindToService() {
        Intent(this, BoundService::class.java).also { intent ->
            bindService(intent, connection, Context.BIND_AUTO_CREATE)
        }
    }

    private fun unbindFromService() {
        if (mBound) {
            unbindService(connection)
            mBound = false
            Toast.makeText(this, "Unbound from Service", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun ServiceControlScreen(
    modifier: Modifier = Modifier,
    onStartSimple: () -> Unit,
    onStopSimple: () -> Unit,
    onStartForeground: () -> Unit,
    onStopForeground: () -> Unit,
    onBind: () -> Unit,
    onUnbind: () -> Unit,
    onGetRandom: () -> Int
) {
    var randomNum by remember { mutableStateOf<Int?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Android Services Lab", style = MaterialTheme.typography.headlineMedium)

        ServiceCard(title = "Simple Service") {
            Button(onClick = onStartSimple, modifier = Modifier.fillMaxWidth()) {
                Text("Start Simple Service")
            }
            Button(onClick = onStopSimple, modifier = Modifier.fillMaxWidth()) {
                Text("Stop Simple Service")
            }
        }

        ServiceCard(title = "Foreground Service") {
            Button(onClick = onStartForeground, modifier = Modifier.fillMaxWidth()) {
                Text("Start Foreground Service")
            }
            Button(onClick = onStopForeground, modifier = Modifier.fillMaxWidth()) {
                Text("Stop Foreground Service")
            }
        }

        ServiceCard(title = "Bound Service") {
            Button(onClick = onBind, modifier = Modifier.fillMaxWidth()) {
                Text("Bind Service")
            }
            Button(onClick = onUnbind, modifier = Modifier.fillMaxWidth()) {
                Text("Unbind Service")
            }
            Button(onClick = { randomNum = onGetRandom() }, modifier = Modifier.fillMaxWidth()) {
                Text("Get Random Number")
            }
            randomNum?.let {
                Text(text = "Value: $it", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
fun ServiceCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = title, style = MaterialTheme.typography.titleLarge)
            content()
        }
    }
}