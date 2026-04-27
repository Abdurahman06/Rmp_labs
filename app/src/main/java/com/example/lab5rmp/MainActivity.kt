package com.example.lab5rmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment


class MainActivity : AppCompatActivity() {
    private var counter = 0
    private var counterTextView: TextView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Restore counter BEFORE finding views
        if (savedInstanceState != null) {
            counter = savedInstanceState.getInt("COUNTER_KEY", 0)
        }

        counterTextView = findViewById(R.id.counterText)
        val incrementButton = findViewById<Button>(R.id.incrementButton)
        val navigateButton = findViewById<Button>(R.id.button)

        updateCounterText()

        incrementButton?.setOnClickListener {
            counter++
            updateCounterText()
        }

        navigateButton?.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("EXTRA_DATA", "Sent from MainActivity (Counter: $counter)")
            startActivity(intent)
        }

        // Handle Tablet mode safely
        if (savedInstanceState == null) {
            val container = findViewById<FrameLayout>(R.id.fragmentContainer)
            if (container != null) {
                val fragment = MessageFragment.newInstance("Tablet Side View Message (Counter: $counter)")
                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .commit()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("COUNTER_KEY", counter)
    }

    private fun updateCounterText() {
        counterTextView?.text = getString(R.string.counter_text, counter)
    }
}