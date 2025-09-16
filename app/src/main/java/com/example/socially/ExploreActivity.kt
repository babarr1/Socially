package com.example.socially

import android.content.Intent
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

        val searchIcon = findViewById<ImageView>(R.id.ivSearchIcon)
        searchIcon.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
        val homicon = findViewById<ImageView>(R.id.navHome)
        homicon.setOnClickListener {
            val intent = Intent(this, FeedActivity::class.java)
            startActivity(intent)
        }

        val iadd = findViewById<ImageView>(R.id.navAdd)
        iadd.setOnClickListener {
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
        }

        val inotify = findViewById<ImageView>(R.id.navLike)
        inotify.setOnClickListener {
            val intent = Intent(this, FollowingActivity::class.java)
            startActivity(intent)
        }

        val iprofile = findViewById<ImageView>(R.id.navProfile)
        iprofile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

    }
}
