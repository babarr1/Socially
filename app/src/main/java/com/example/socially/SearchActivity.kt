package com.example.socially

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SearchActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val tvClear: TextView = findViewById(R.id.tvClear)
        tvClear.setOnClickListener {
            // Close SearchActivity and return to ExploreActivity
            finish()
        }
    }
}
