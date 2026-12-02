package com.example.mystudyapp.data.repository

import com.example.mystudyapp.data.model.TranscriptSegment
import com.example.mystudyapp.data.model.Video
import com.example.mystudyapp.data.seed.VideoMockDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

interface VideoRepository {
    fun getVideos(): Flow<Result<List<Video>>>
    fun getVideoById(videoId: String): Flow<Result<Video?>>
    fun getVideoTranscript(videoId: String): Flow<Result<List<TranscriptSegment>>>
}

class VideoRepositoryImpl(
    private val mockDataSource: VideoMockDataSource = VideoMockDataSource
) : VideoRepository {

    override fun getVideos(): Flow<Result<List<Video>>> = flow {
        try {
            emit(Result.success(mockDataSource.mockVideos))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }.flowOn(Dispatchers.IO)

    override fun getVideoById(videoId: String): Flow<Result<Video?>> = flow {
        try {
            val video = mockDataSource.mockVideos.find { it.id == videoId }
            emit(Result.success(video))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }.flowOn(Dispatchers.IO)

    override fun getVideoTranscript(videoId: String): Flow<Result<List<TranscriptSegment>>> = flow {
        try {
            val segments = mockDataSource.mockVideos
                .find { it.id == videoId }
                ?.transcriptSegments
                ?: emptyList()
            emit(Result.success(segments))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }.flowOn(Dispatchers.IO)
}
