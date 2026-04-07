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

class register : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val nameField = findViewById<TextInputEditText>(R.id.etName)
        val emailField = findViewById<TextInputEditText>(R.id.etEmail)
        val passwordField = findViewById<TextInputEditText>(R.id.etPassword)
        val confirmPasswordField = findViewById<TextInputEditText>(R.id.etConfirmPassword)

        val nameLayout = findViewById<TextInputLayout>(R.id.nameLayout)
        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)
        val confirmPassLayout = findViewById<TextInputLayout>(R.id.confirmPassLayout)

        val signUpBtn = findViewById<Button>(R.id.btnSignUp)
        val loginRedirect = findViewById<TextView>(R.id.tvLoginRedirect)

        val passwordPattern =
            Regex("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#\$%^&+=!]).{8,}$")

        // 🔥 REAL-TIME ERROR CLEARING
        nameField.addTextChangedListener { nameLayout.error = null }
        emailField.addTextChangedListener { emailLayout.error = null }
        passwordField.addTextChangedListener { passwordLayout.error = null }
        confirmPasswordField.addTextChangedListener { confirmPassLayout.error = null }

        signUpBtn.setOnClickListener {

            val name = nameField.text?.toString()?.trim()
            val email = emailField.text?.toString()?.trim()
            val password = passwordField.text?.toString()?.trim()
            val confirmPassword = confirmPasswordField.text?.toString()?.trim()

            // NAME
            if (name.isNullOrEmpty()) {
                nameLayout.error = "Name is required"
                return@setOnClickListener
            }

            if (name.length < 3) {
                nameLayout.error = "Name must be at least 3 characters"
                return@setOnClickListener
            }

            if (!name.matches(Regex("^[a-zA-Z ]+$"))) {
                nameLayout.error = "Name can only contain letters"
                return@setOnClickListener
            }

            // EMAIL
            if (email.isNullOrEmpty()) {
                emailLayout.error = "Email is required"
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailLayout.error = "Enter a valid email address"
                return@setOnClickListener
            }

            // PASSWORD
            if (password.isNullOrEmpty()) {
                passwordLayout.error = "Password is required"
                return@setOnClickListener
            }

            if (!passwordPattern.matches(password)) {
                passwordLayout.error =
                    "Password must be 8+ chars, include upper, lower, number & special char"
                return@setOnClickListener
            }

            // CONFIRM PASSWORD
            if (confirmPassword.isNullOrEmpty()) {
                confirmPassLayout.error = "Please confirm password"
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                confirmPassLayout.error = "Passwords do not match"
                return@setOnClickListener
            }

            // SAVE DATA
            val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
            val editor = sharedPref.edit()

            editor.putString("name", name)
            editor.putString("email", email)
            editor.putString("password", password)
            editor.putBoolean("isRegistered", true)
            editor.apply()

            Toast.makeText(this, "Account created successfully! Please log in.", Toast.LENGTH_SHORT).show()

            val intent = Intent(this@register, login::class.java)
            startActivity(intent)
            finish()
        }

        loginRedirect.setOnClickListener {
            val intent = Intent(this@register, login::class.java)
            startActivity(intent)
            finish()
        }
    }
}