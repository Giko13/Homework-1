package com.example.homework37.data.repository
import com.example.homework37.data.mapper.toDomain
import com.example.homework37.data.remote.ApiService
import com.example.homework37.domain.model.Post
import com.example.homework37.domain.model.Story
import com.example.homework37.domain.repository.PostRepository

class PostRepositoryImpl(private val apiService: ApiService) : PostRepository {
    override suspend fun getPosts(): List<Post> = apiService.getPosts().map { it.toDomain() }
    override suspend fun getStories(): List<Story> = apiService.getStories().map { it.toDomain() }
}