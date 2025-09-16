package com.example.socially

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FeedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feed)

        // Example: Like button of first post
        val ivLike1 = findViewById<ImageView>(R.id.ivLike)
        ivLike1.setOnClickListener {
            Toast.makeText(this, "Liked Joshua's post", Toast.LENGTH_SHORT).show()
        }

        // Example: Comment button of first post
        val ivComment1 = findViewById<ImageView>(R.id.ivComment)
        ivComment1.setOnClickListener {
            Toast.makeText(this, "Open comments (not implemented)", Toast.LENGTH_SHORT).show()
        }



        val story3 = findViewById<ImageView>(R.id.ivStory3)
        story3.setOnClickListener {
            Toast.makeText(this, "Opening zackjohn's story", Toast.LENGTH_SHORT).show()
        }

        val story4 = findViewById<ImageView>(R.id.ivStory4)
        story4.setOnClickListener {
            Toast.makeText(this, "Opening alice's story", Toast.LENGTH_SHORT).show()
        }

        val story5 = findViewById<ImageView>(R.id.ivStory5)
        story5.setOnClickListener {
            Toast.makeText(this, "Opening michael's story", Toast.LENGTH_SHORT).show()
        }

        // 🔹 Hook Search icon
        val ivSearch = findViewById<ImageView>(R.id.navSearch)
        ivSearch.setOnClickListener {
            val intent = Intent(this, ExploreActivity::class.java)
            startActivity(intent)
        }

        val imsg = findViewById<ImageView>(R.id.DirectMessage)
        imsg.setOnClickListener {
            val intent = Intent(this, DmsActivity::class.java)
            startActivity(intent)
        }

        val ipost = findViewById<ImageView>(R.id.AddNewPost)
        ipost.setOnClickListener {
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
        }

        val istory = findViewById<ImageView>(R.id.MyStory)
        istory.setOnClickListener {
            val intent = Intent(this, StoryActivity::class.java)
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
        val isparrow = findViewById<ImageView>(R.id.Story2)
        isparrow.setOnClickListener {
            val intent = Intent(this, UserNotFollowedActivity::class.java)
            startActivity(intent)
        }
    }
}
