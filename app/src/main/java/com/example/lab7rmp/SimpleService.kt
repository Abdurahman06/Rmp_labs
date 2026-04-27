package com.example.lab7rmp

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class SimpleService : Service() {

    override fun onCreate() {
        super.onCreate()
        Log.d("SimpleService", "Service Created")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("SimpleService", "Service Started")
        Thread {
            for (i in 1..5) {
                Log.d("SimpleService", "Working... $i")
                Thread.sleep(1000)
            }
            Log.d("SimpleService", "Task Finished")
            stopSelf()
        }.start()
        
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("SimpleService", "Service Destroyed")
    }
}
