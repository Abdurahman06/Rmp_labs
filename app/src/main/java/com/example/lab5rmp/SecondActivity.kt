package com.example.lab5rmp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val receivedData = intent.getStringExtra("EXTRA_DATA")
        val textView = findViewById<TextView>(R.id.receivedDataText)
        textView.text = getString(R.string.received_data, receivedData)
    }
}
