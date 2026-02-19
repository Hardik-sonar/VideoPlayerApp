package com.example.videoplayer

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete


@Dao
interface VideoDao {

    @Insert
    suspend fun insertVideo(video: VideoEntity)

    @Query("SELECT * FROM videos WHERE userId = :userId")
    suspend fun getVideosForUser(userId: String): List<VideoEntity>

    @Delete
    suspend fun deleteVideo(video: VideoEntity)

}
