package com.example.loginapp

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class FullMediaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val path = intent.getStringExtra("media_path")

        if (path != null) {
            if (path.endsWith(".jpg")) {
                val imageView = ImageView(this)
                imageView.setImageURI(Uri.parse(path))
                imageView.adjustViewBounds = true
                setContentView(imageView)
            } else if (path.endsWith(".mp4")) {
                val videoView = VideoView(this)
                videoView.setVideoURI(Uri.parse(path))
                videoView.start()
                setContentView(videoView)
            }
        }
    }
}
