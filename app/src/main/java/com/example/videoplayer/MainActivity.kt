package com.example.videoplayer

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.net.Uri
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.common.MediaItem
import androidx.media3.ui.PlayerView
import android.util.Log


class MainActivity : AppCompatActivity() {

    private var player: ExoPlayer? = null
    private val TAG = "PlayerLifecycle"

    private lateinit var playerView: PlayerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        playerView = findViewById(R.id.playerView)
    }
    override fun onStart() {
        super.onStart()
        initializePlayer()
        Log.d(TAG, "onStart()")

    }
    private fun releasePlayer() {
        player?.release()
        Log.d(TAG, "releasePlayer() called")

        player = null
    }
    private fun initializePlayer() {
        player = ExoPlayer.Builder(this).build()
        playerView.player = player

        // OPTION 1: Local video (recommended first)
        val uriString = intent.getStringExtra("videoUri")

        val mediaItem = if (uriString != null) {
            MediaItem.fromUri(uriString)
        } else {
            MediaItem.fromUri("android.resource://${packageName}/${R.raw.sample_video}")
        }

        Log.d(TAG, "initializePlayer() called")


        // OPTION 2: Online video (use later if needed)
        // val mediaItem = MediaItem.fromUri("https://www.example.com/sample.mp4")

        player?.setMediaItem(mediaItem)
        player?.prepare()
        player?.playWhenReady = true

    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop()")
        releasePlayer()
    }

}