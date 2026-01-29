package com.example.homework37.presentation.screen.home
import com.example.homework37.domain.model.Post
import com.example.homework37.domain.model.Story

data class HomeState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val stories: List<Story> = emptyList(),
    val errorMessage: String? = null
)