package com.example.naturebreakreminderapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class preferences : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferences)

        val breakGroup = findViewById<RadioGroup>(R.id.radioBreak)
        val mediaGroup = findViewById<RadioGroup>(R.id.radioMedia)
        val saveBtn = findViewById<Button>(R.id.btnSave)
        val backBtn = findViewById<ImageView>(R.id.btnBack)

        // Back arrow → Homepage
        backBtn.setOnClickListener {
            finish()
        }

        // Save Settings → Show selected options in Toast
        saveBtn.setOnClickListener {

            if (breakGroup.checkedRadioButtonId == -1 ||
                mediaGroup.checkedRadioButtonId == -1) {

                Toast.makeText(
                    this,
                    "Please select all settings before saving",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // Get selected values
            val breakOption = findViewById<RadioButton>(
                breakGroup.checkedRadioButtonId
            ).text.toString()

            val mediaOption = findViewById<RadioButton>(
                mediaGroup.checkedRadioButtonId
            ).text.toString()

            // ✅ UPDATED TOAST MESSAGE (WITH USER SELECTION)
            val message = "Saved Preferences:\n\nBreak: $breakOption\nMedia: $mediaOption 🌿"

            Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
            ).show()

            // Go back to Homepage
            finish()
        }
    }
}