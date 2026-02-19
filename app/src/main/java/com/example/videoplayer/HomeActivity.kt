package com.example.videoplayer

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import androidx.lifecycle.lifecycleScope
import android.widget.TextView
import kotlinx.coroutines.launch
import com.google.android.material.bottomsheet.BottomSheetDialog



class HomeActivity : AppCompatActivity() {

    // 1. Change ListView to RecyclerView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: VideoAdapter
    private val videoList = mutableListOf<VideoEntity>()

    private lateinit var database: AppDatabase
    private val currentUser = "user_1"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        database = AppDatabase.getDatabase(this)
        loadVideos()

        setContentView(R.layout.activity_home)

        // 2. Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerViewVideos)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val addButton = findViewById<FloatingActionButton>(R.id.btnAddVideo)
        // 3. Setup the Adapter
        // We pass the list AND a function for what happens when you click an item
        adapter = VideoAdapter(
            videoList,
            onItemClick = { selectedVideo ->
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("videoUri", selectedVideo.videoUri)
                startActivity(intent)
            },
            onItemLongClick = { selectedVideo ->
                showVideoOptions(selectedVideo)   // ← NOT deleteVideo()
            }
        )


        recyclerView.adapter = adapter

        // 4. Handle Add Button Click
        addButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "video/*"
            }
            pickVideoLauncher.launch(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun showVideoOptions(video: VideoEntity) {

        val dialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.bottom_sheet_video_options, null)
        dialog.setContentView(view)

        val tvInfo = view.findViewById<TextView>(R.id.tvViewInfo)
        val tvDelete = view.findViewById<TextView>(R.id.tvDelete)

        tvInfo.setOnClickListener {
            dialog.dismiss()
            showVideoInfo(video)
        }

        tvDelete.setOnClickListener {
            dialog.dismiss()
            deleteVideo(video)
        }

        dialog.show()
    }
    private fun showVideoInfo(video: VideoEntity) {

        val uri = Uri.parse(video.videoUri)

        val projection = null

        val cursor = contentResolver.query(uri, projection, null, null, null)

        var infoText = "Video Name: ${video.videoName}\n\n"

        cursor?.use {
            val sizeIndex = it.getColumnIndex(android.provider.OpenableColumns.SIZE)
            if (it.moveToFirst() && sizeIndex != -1) {
                val size = it.getLong(sizeIndex)
                infoText += "Size: ${size / 1024} KB\n"
            }
        }

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Video Properties")
            .setMessage(infoText)
            .setPositiveButton("OK", null)
            .show()
    }


    private fun loadVideos() {
        lifecycleScope.launch {
            val videos = database.videoDao().getVideosForUser(currentUser)
            videoList.clear()
            videoList.addAll(videos)
            adapter.notifyDataSetChanged()

        }
    }
    private fun deleteVideo(video: VideoEntity) {
        lifecycleScope.launch {
            database.videoDao().deleteVideo(video)
            loadVideos()
        }
    }



    private val pickVideoLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val videoUri = result.data?.data
                videoUri?.let {
                    // Specific permission fix for accessing files later
                    contentResolver.takePersistableUriPermission(
                        it,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )

                    lifecycleScope.launch {
                        database.videoDao().insertVideo(
                            VideoEntity(
                                userId = currentUser,
                                videoName = it.lastPathSegment ?: "Video",
                                videoUri = it.toString()
                            )
                        )
                        loadVideos()
                    }

                }
            }
        }
}