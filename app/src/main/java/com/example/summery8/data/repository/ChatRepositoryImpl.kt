package com.example.summery8.data.repository
import com.example.summery8.data.mapper.toDomain
import com.example.summery8.data.remote.ChatApiService
import com.example.summery8.domain.model.ChatUser
import com.example.summery8.domain.repository.ChatRepository
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val api: ChatApiService
) : ChatRepository {
    override suspend fun getChats(): List<ChatUser> {
        return api.getChats().map { it.toDomain() }
    }
}