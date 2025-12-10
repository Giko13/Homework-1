package com.example.homework28.data.network
import com.example.homework28.data.models.PostModel
import com.example.homework28.data.models.StoryModel
import retrofit2.http.GET

interface ApiService {
    @GET("0f76d541-3832-4a3c-927a-0593e060d6da")
    suspend fun getStories(): List<StoryModel>
    @GET("1e3f40b1-19a5-4986-ad60-fdc80c27234b")
    suspend fun getAllPosts(): List<PostModel>
}