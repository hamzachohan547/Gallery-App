package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var emailInput: EditText
    private lateinit var resetBtn: Button
    private lateinit var backToLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forget_password)

        // Initialize views
        emailInput = findViewById(R.id.email_input)
        resetBtn = findViewById(R.id.reset_btn)
        backToLogin = findViewById(R.id.back_to_login)

        // Handle Reset button click
        resetBtn.setOnClickListener {
            validateEmail()
        }

        // Handle Back to Login click
        backToLogin.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun validateEmail() {
        val email = emailInput.text.toString().trim()

        when {
            email.isEmpty() -> {
                emailInput.error = "Email is required"
                emailInput.requestFocus()
            }

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                emailInput.error = "Enter a valid email address"
                emailInput.requestFocus()
            }

            else -> {
                Toast.makeText(
                    this,
                    "Password reset link sent to $email ✅",
                    Toast.LENGTH_LONG
                ).show()

                // TODO: Add your actual email sending logic here (e.g., Firebase Auth)
                emailInput.text.clear()
            }
        }
    }
}
