package com.example.lab7rmp

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import java.util.Random

class BoundService : Service() {

    private val binder = LocalBinder()
    private val mGenerator = Random()

   
    inner class LocalBinder : Binder() {
        fun getService(): BoundService = this@BoundService
    }

    override fun onBind(intent: Intent): IBinder {
        return binder
    }

    /** method for clients  */
    val randomNumber: Int
        get() = mGenerator.nextInt(100)
}
