package com.example.socially

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExploreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore)

        val etSearch = findViewById<EditText>(R.id.etSearch)
        val ivScanner = findViewById<ImageView>(R.id.ivScanner)

        etSearch.setOnEditorActionListener { _, _, _ ->
            Toast.makeText(this, "Search feature coming soon", Toast.LENGTH_SHORT).show()
            true
        }

        ivScanner.setOnClickListener {
            Toast.makeText(this, "Open Scanner (not implemented)", Toast.LENGTH_SHORT).show()
        }
    }
}
