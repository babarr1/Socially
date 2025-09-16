package com.example.socially

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)

        val iprofile = findViewById<ImageView>(R.id.navProfile)
        iprofile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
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

        val homicon = findViewById<ImageView>(R.id.navHome)
        homicon.setOnClickListener {
            val intent = Intent(this, FeedActivity::class.java)
            startActivity(intent)
        }

        val ivSearch = findViewById<ImageView>(R.id.navSearch)
        ivSearch.setOnClickListener {
            val intent = Intent(this, ExploreActivity::class.java)
            startActivity(intent)
        }

        val iedit = findViewById<TextView>(R.id.edit)
        iedit.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        val iopen = findViewById<ImageView>(R.id.highlight1)
        iopen.setOnClickListener {
            val intent = Intent(this, HighlightActivity::class.java)
            startActivity(intent)
        }

    }
}