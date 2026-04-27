package com.example.lab4rmp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextMessage: EditText
    private lateinit var textViewResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextMessage = findViewById(R.id.editTextMessage)
        textViewResult = findViewById(R.id.textViewResult)
        val buttonSend: Button = findViewById(R.id.buttonSend)
        val buttonOpenWeb: Button = findViewById(R.id.buttonOpenWeb)

        buttonSend.setOnClickListener {
            val message = editTextMessage.text.toString()
            if (message.isNotEmpty()) {
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("message_key", message)
                startActivityForResult(intent, REQUEST_CODE)
            } else {
                Toast.makeText(this, "Введите сообщение", Toast.LENGTH_SHORT).show()
            }
        }

        buttonOpenWeb.setOnClickListener {
            val url = "https://developer.android.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {
            val responseData = data?.getStringExtra("response_key")
            textViewResult.text = "Результат: $responseData"
        }
    }

    companion object {
        private const val REQUEST_CODE = 1
    }
}
