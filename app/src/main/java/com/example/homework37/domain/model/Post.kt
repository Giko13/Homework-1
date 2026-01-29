package com.example.homework37.domain.model
data class Post(
    val id: Int,
    val userName: String,
    val avatarUrl: String?,
    val date: String,
    val images: List<String>,
    val commentsCount: Int,
    val likesCount: Int,
    val description: String?,
    val canComment: Boolean
)