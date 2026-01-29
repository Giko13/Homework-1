package com.example.homework37.data.remote
import com.example.homework37.data.remote.dto.PostDto
import com.example.homework37.data.remote.dto.StoryDto
import retrofit2.http.GET

interface ApiService {
    @GET("post")
    suspend fun getPosts(): List<PostDto>
    @GET("story")
    suspend fun getStories(): List<StoryDto>
}