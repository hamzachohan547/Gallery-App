package com.example.loginapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actvity_home)
//        class AddMediaActivity : AppCompatActivity() {
//            override fun onCreate(savedInstanceState: Bundle?) {
//                super.onCreate(savedInstanceState)
//                setContentView(R.layout.activity_add_media)
//            }
//        }
//        class GalleryActivity : AppCompatActivity() {
//            override fun onCreate(savedInstanceState: Bundle?) {
//                super.onCreate(savedInstanceState)
//                setContentView(R.layout.activity_gallery)
//            }
//        }
//        class LockActivity : AppCompatActivity() {
//            override fun onCreate(savedInstanceState: Bundle?) {
//                super.onCreate(savedInstanceState)
//                setContentView(R.layout.activity_lock)
//            }
//        }
//        class SettingsActivity : AppCompatActivity() {
//            override fun onCreate(savedInstanceState: Bundle?) {
//                super.onCreate(savedInstanceState)
//                setContentView(R.layout.activity_add_media)
//            }
//        }

        // Buttons
        val btnAddMedia = findViewById<Button>(R.id.btnAddMedia)
        val btnViewGallery = findViewById<Button>(R.id.btnViewGallery)
        val btnLock = findViewById<Button>(R.id.btnLock)
        val btnSettings = findViewById<Button>(R.id.btnSettings)

        // ➕ Add Media
        btnAddMedia.setOnClickListener {
            val intent = Intent(this, AddMediaActivity::class.java)
            startActivity(intent)
        }

        // 🖼 Secret Gallery
        btnViewGallery.setOnClickListener {
            val intent = Intent(this, GalleryActivity::class.java)
            startActivity(intent)
        }

        // 🔐 Lock App
        btnLock.setOnClickListener {
            val intent = Intent(this, LockActivity::class.java)
            startActivity(intent)
        }

        // ⚙ Settings
        btnSettings.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}
