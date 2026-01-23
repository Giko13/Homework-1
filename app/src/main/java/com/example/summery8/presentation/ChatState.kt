package com.example.summery8.presentation
import com.example.summery8.domain.model.ChatUser

data class ChatState(
    val isLoading: Boolean = false,
    val chats: List<ChatUser> = emptyList(),
    val error: String? = null,
    val searchQuery: String = ""
)