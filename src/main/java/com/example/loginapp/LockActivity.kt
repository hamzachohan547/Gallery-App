package com.example.loginapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LockActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lock)

        val pinInput = findViewById<EditText>(R.id.edtPin)
        val btnSet = findViewById<Button>(R.id.btnSetPin)

        btnSet.setOnClickListener {
            val pin = pinInput.text.toString()

            if (pin.length < 4) {
                Toast.makeText(this, "PIN must be 4 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val prefs = getSharedPreferences("lock_prefs", MODE_PRIVATE)
            prefs.edit().putString("app_pin", pin).apply()

            Toast.makeText(this, "PIN Set Successfully 🔐", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
