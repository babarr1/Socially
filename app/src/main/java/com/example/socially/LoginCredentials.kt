package com.example.socially
import android.widget.Button

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginCredentials : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login_credentials)

        // Handle system bar insets

        // Find "Sign Up" text
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)

        // Redirect to signupActivity
        tvSignUp.setOnClickListener {
            val intent = Intent(this, signupActivity::class.java)
            startActivity(intent)
        }

        val btnLoginConfirm = findViewById<Button>(R.id.btnLoginConfirm)
        btnLoginConfirm.setOnClickListener {
            val intent = Intent(this, FeedActivity::class.java)
            startActivity(intent)
        }

    }
}
