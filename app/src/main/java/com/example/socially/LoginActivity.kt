package com.example.socially

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Find views
        val tvSwitchAccounts: TextView = findViewById(R.id.tvSwitchAccounts)
        val tvSignUp: TextView = findViewById(R.id.tvSignUp)
        val btnLogin: Button = findViewById(R.id.btnLogin)  // ✅ added this

        // Redirect when "Switch accounts" is clicked
        tvSwitchAccounts.setOnClickListener {
            val intent = Intent(this, signupActivity::class.java)
            startActivity(intent)
        }

        // Redirect when "Sign up" is clicked
        tvSignUp.setOnClickListener {
            val intent = Intent(this, signupActivity::class.java)
            startActivity(intent)
        }

        // Redirect when "Log in" is clicked
        btnLogin.setOnClickListener {
            val intent = Intent(this, LoginCredentials::class.java) // ✅ go to login with username/pw screen
            startActivity(intent)
        }
    }
}
