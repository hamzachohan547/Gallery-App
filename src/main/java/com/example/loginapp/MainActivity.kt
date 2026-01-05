package com.example.loginapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import android.widget.TextView
import android.widget.Toast
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var usernameInput: EditText
    private lateinit var passwordInput: EditText
    private lateinit var loginBtn: Button
    private lateinit var forgotBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        usernameInput = findViewById(R.id.username_input)
        passwordInput = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.login_btn)
        forgotBtn = findViewById(R.id.forgot_btn)

        val signupLink: TextView = findViewById(R.id.signup_link)
        signupLink.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        forgotBtn.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        loginBtn.setOnClickListener {
            validateLogin()
        }
    }

    private fun validateLogin() {
        val username = usernameInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        when {
            username.isEmpty() -> {
                usernameInput.error = "Username is required"
                usernameInput.requestFocus()
            }

            !Patterns.EMAIL_ADDRESS.matcher(username).matches() -> {
                usernameInput.error = "Enter a valid email"
                usernameInput.requestFocus()
            }

            password.isEmpty() -> {
                passwordInput.error = "Password is required"
                passwordInput.requestFocus()
            }

            password.length < 6 -> {
                passwordInput.error = "Password must be at least 6 characters"
                passwordInput.requestFocus()
            }

            else -> {
                // ✅ LOGIN SUCCESS
                Toast.makeText(this, "Login Successful ✅", Toast.LENGTH_SHORT).show()
                Log.i("LoginValidation", "username: $username and password: $password")

                // 🔥 MOVE TO HOME SCREEN
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish() // login screen band
            }
        }
    }
}
