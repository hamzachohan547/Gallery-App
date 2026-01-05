package com.example.loginapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddMediaActivity : AppCompatActivity() {

    private val PICK_MEDIA = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_media)

        findViewById<Button>(R.id.btnPickMedia).setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "*/*"
            intent.putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/*", "video/*"))
            startActivityForResult(intent, PICK_MEDIA)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == PICK_MEDIA && resultCode == Activity.RESULT_OK) {
            val uri = data?.data ?: return

            val prefs = getSharedPreferences("gallery_prefs", MODE_PRIVATE)
            val list = prefs.getStringSet("media", mutableSetOf())!!.toMutableSet()
            list.add(uri.toString())
            prefs.edit().putStringSet("media", list).apply()

            Toast.makeText(this, "Media saved successfully ✅", Toast.LENGTH_SHORT).show()
        }
    }
}
