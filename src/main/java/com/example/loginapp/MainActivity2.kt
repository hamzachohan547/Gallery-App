package com.example.loginapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.util.Patterns
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var regUsername: EditText
    private lateinit var regEmail: EditText
    private lateinit var regPassword: EditText
    private lateinit var regConfirmPassword: EditText
    private lateinit var registerBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        regUsername = findViewById(R.id.reg_username)
        regEmail = findViewById(R.id.reg_email)
        regPassword = findViewById(R.id.reg_password)
        regConfirmPassword = findViewById(R.id.reg_confirm_password)
        registerBtn = findViewById(R.id.register_btn)

        registerBtn.setOnClickListener {
            validateRegistration()
        }
    }

    private fun validateRegistration() {
        val username = regUsername.text.toString().trim()
        val email = regEmail.text.toString().trim()
        val password = regPassword.text.toString().trim()
        val confirmPassword = regConfirmPassword.text.toString().trim()

        when {
            username.isEmpty() -> {
                regUsername.error = "Username is required"
                regUsername.requestFocus()
            }

            email.isEmpty() -> {
                regEmail.error = "Email is required"
                regEmail.requestFocus()
            }

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                regEmail.error = "Enter a valid email address"
                regEmail.requestFocus()
            }

            password.isEmpty() -> {
                regPassword.error = "Password is required"
                regPassword.requestFocus()
            }

            password.length < 6 -> {
                regPassword.error = "Password must be at least 6 characters"
                regPassword.requestFocus()
            }

            confirmPassword.isEmpty() -> {
                regConfirmPassword.error = "Please confirm your password"
                regConfirmPassword.requestFocus()
            }

            password != confirmPassword -> {
                regConfirmPassword.error = "Passwords do not match"
                regConfirmPassword.requestFocus()
            }

            else -> {
                Toast.makeText(this, "Registration Successful ✅", Toast.LENGTH_SHORT).show()
                Log.i("RegisterPage", "User: $username, Email: $email, Password: $password")

                // ✅ Navigate to Login screen
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                // ✅ Close RegisterActivity so user can’t go back with back button
                finish()
            }
        }
    }
}
