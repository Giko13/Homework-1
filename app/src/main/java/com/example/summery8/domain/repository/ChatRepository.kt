package com.example.summery8.domain.repository
import com.example.summery8.domain.model.ChatUser

interface ChatRepository {
    suspend fun getChats(): List<ChatUser>
}