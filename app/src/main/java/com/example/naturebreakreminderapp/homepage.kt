package com.example.naturebreakreminderapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class homepage : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        val btnTakeBreak = findViewById<Button>(R.id.btnTakeBreak)
        val navPreferences = findViewById<LinearLayout>(R.id.navPreferences)
        val navStats = findViewById<LinearLayout>(R.id.Stats) // 👈 Stats button

        // Preferences → Preferences screen
        navPreferences.setOnClickListener {
            val intent = Intent(this, preferences::class.java)
            startActivity(intent)
        }

        // Stats → Statistics screen
        navStats.setOnClickListener {
            val intent = Intent(this, Statistics::class.java)
            startActivity(intent)
        }
    }
}
