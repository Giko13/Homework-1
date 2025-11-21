package com.example.summery5.ui
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.summery5.data.ChatItem
import com.example.summery5.domain.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository
) : ViewModel() {

    private val _chatState = MutableStateFlow<List<ChatItem>>(emptyList())
    val chatState: StateFlow<List<ChatItem>> = _chatState

    private val _sideEffect = MutableStateFlow<ChatEvents?>(null)
    val sideEffect: StateFlow<ChatEvents?> = _sideEffect

    init {
        loadChatData()
    }

    private fun loadChatData() {
        viewModelScope.launch {
            val data = repository.getChatItems()
            _chatState.value = data
        }
    }

    fun onItemClicked(item: ChatItem) {
        viewModelScope.launch {
            _sideEffect.value = ChatEvents.NavigateToDetails(item.owner) // შეიცვალა Toast-ით ნავიგაციით
            _sideEffect.value = null
        }
    }
}