package com.example.homework37.domain.repository
import com.example.homework37.domain.model.Post
import com.example.homework37.domain.model.Story
interface PostRepository {
    suspend fun getPosts(): List<Post>
    suspend fun getStories(): List<Story>
}