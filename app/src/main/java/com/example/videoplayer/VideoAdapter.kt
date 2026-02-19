package com.example.videoplayer

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class VideoAdapter(
    private val videoList: List<VideoEntity>,
    private val onItemClick: (VideoEntity) -> Unit,
    private val onItemLongClick: (VideoEntity) -> Unit
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvVideoName: TextView = itemView.findViewById(R.id.tvVideoName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video_card, parent, false)
        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videoList[position]

        holder.tvVideoName.text = video.videoName

        holder.itemView.setOnClickListener {
            onItemClick(video)
        }

        holder.itemView.setOnLongClickListener {
            onItemLongClick(video)
            true
        }
    }


    override fun getItemCount(): Int = videoList.size
}
