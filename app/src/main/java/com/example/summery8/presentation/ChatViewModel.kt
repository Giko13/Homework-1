package com.example.summery8.presentation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.summery8.domain.repository.ChatRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val repository: ChatRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ChatState())
    val state = _state.asStateFlow()
    private var allChats = listOf<com.example.summery8.domain.model.ChatUser>()

    init {
        loadChats()
    }
    private fun loadChats() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                allChats = repository.getChats()
                _state.update { it.copy(isLoading = false, chats = allChats) }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            }
        }
    }
    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        val filteredChats = if (query.isEmpty()) {
            allChats
        } else {
            allChats.filter {
                it.owner.contains(query, ignoreCase = true)
            }
        }
        _state.update { it.copy(chats = filteredChats) }
    }
}