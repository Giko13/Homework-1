package com.example.summery5.data

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

enum class MessageType {
    @Json(name = "text")
    TEXT,
    @Json(name = "file")
    FILE,
    @Json(name = "voice")
    VOICE
}

@JsonClass(generateAdapter = true)
data class ChatItem(
    val id: Int,
    val image: String?,
    val owner: String,

    @Json(name = "last_message")
    val lastMessage: String,

    @Json(name = "last_active")
    val lastActive: String,

    @Json(name = "unread_messages")
    val unreadMessages: Int,

    @Json(name = "is_typing")
    val isTyping: Boolean,

    @Json(name = "last_message_type")
    val lastMessageType: MessageType
)