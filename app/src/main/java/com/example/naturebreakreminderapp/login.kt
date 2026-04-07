package com.example.naturebreakreminderapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import androidx.core.widget.addTextChangedListener

class login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val emailField = findViewById<TextInputEditText>(R.id.etEmail)
        val passwordField = findViewById<TextInputEditText>(R.id.etPassword)

        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)

        val loginBtn = findViewById<Button>(R.id.btnLogin)
        val signUpText = findViewById<TextView>(R.id.tvSignupRedirect)

        val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)

        // 🔥 REAL-TIME ERROR CLEARING
        emailField.addTextChangedListener { emailLayout.error = null }
        passwordField.addTextChangedListener { passwordLayout.error = null }

        loginBtn.setOnClickListener {

            val emailInput = emailField.text?.toString()?.trim()
            val passwordInput = passwordField.text?.toString()?.trim()

            // EMAIL
            if (emailInput.isNullOrEmpty()) {
                emailLayout.error = "Email is required"
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(emailInput).matches()) {
                emailLayout.error = "Enter a valid email address"
                return@setOnClickListener
            }

            // PASSWORD
            if (passwordInput.isNullOrEmpty()) {
                passwordLayout.error = "Password is required"
                return@setOnClickListener
            }

            if (passwordInput.length < 6) {
                passwordLayout.error = "Password must be at least 6 characters"
                return@setOnClickListener
            }

            val isRegistered = sharedPref.getBoolean("isRegistered", false)
            if (!isRegistered) {
                Toast.makeText(this, "Please sign up first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val savedEmail = sharedPref.getString("email", "")
            val savedPassword = sharedPref.getString("password", "")

            if (emailInput == savedEmail && passwordInput == savedPassword) {

                Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show()

                val intent = Intent(this@login, homepage::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
            }
        }

        signUpText.setOnClickListener {
            val intent = Intent(this@login, register::class.java)
            startActivity(intent)
        }
    }
}