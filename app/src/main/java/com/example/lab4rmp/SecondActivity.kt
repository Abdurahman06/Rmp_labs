package com.example.lab4rmp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textViewReceived: TextView = findViewById(R.id.textViewReceived)
        val editTextResponse: EditText = findViewById(R.id.editTextResponse)
        val buttonSendBack: Button = findViewById(R.id.buttonSendBack)

        // Шаг 2: Получение данных из MainActivity
        val receivedMessage = intent.getStringExtra("message_key")
        textViewReceived.text = "Получено: $receivedMessage"

        // Шаг 3: Обратная передача данных через setResult
        buttonSendBack.setOnClickListener {
            val response = editTextResponse.text.toString()
            if (response.isNotEmpty()) {
                val resultIntent = Intent()
                resultIntent.putExtra("response_key", response)
                setResult(RESULT_OK, resultIntent)
                finish()
            } else {
                Toast.makeText(this, "Введите ответ", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
