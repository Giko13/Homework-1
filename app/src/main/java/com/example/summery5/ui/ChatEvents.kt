package com.example.summery5.ui
import com.example.summery5.data.ChatItem

sealed class ChatEvents {
    data class ShowToast(val message: String) : ChatEvents()
    data class NavigateToDetails(val ownerName: String) : ChatEvents()
}