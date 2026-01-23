package com.example.summery8.data.mapper
import com.example.summery8.data.remote.ChatUserDto
import com.example.summery8.domain.model.ChatUser

fun ChatUserDto.toDomain(): ChatUser = ChatUser(
    id = id,
    image = image,
    owner = owner,
    lastMessage = lastMessage,
    lastActive = lastActive,
    unreadMessages = unreadMessages,
    isTyping = isTyping,
    lastMessageType = lastMessageType
)