package com.example.loginapp

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GalleryActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GalleryAdapter
    private val mediaList = ArrayList<Uri>()   // 🔥 IMPORTANT

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        recyclerView = findViewById(R.id.recyclerViewGallery)
        val btnAddMedia: Button = findViewById(R.id.btnAddMedia)

        adapter = GalleryAdapter(mediaList)
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        recyclerView.adapter = adapter

        btnAddMedia.setOnClickListener {
            pickMedia.launch("*/*") // image + video
        }
    }

    private val pickMedia =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                mediaList.add(uri) // ✅ NEW media add
                adapter.notifyItemInserted(mediaList.size - 1)
            }
        }
}
