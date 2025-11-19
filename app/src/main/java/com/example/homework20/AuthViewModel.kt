package com.example.homework20.ui.viewmodels.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.Repository
import com.example.homework20.utils.Resource
import com.example.homework20.api.models.AuthRequest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = Repository()
    private val _state = MutableStateFlow(AuthState())
    val state: StateFlow<AuthState> = _state.asStateFlow()
    private val _effect = Channel<AuthEffect>()
    val effect = _effect.receiveAsFlow()
    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.LoginClicked -> handleLogin(event)
            is AuthEvent.RegisterClicked -> handleRegister(event)
        }
    }
    private fun handleLogin(event: AuthEvent.LoginClicked) = viewModelScope.launch {
        _state.update { it.copy(isLoading = true) }
        val result = repository.login(event.request)
        when (result) {
            is Resource.Success -> {
                _state.update { it.copy(isLoading = false) }
                if (!result.data?.token.isNullOrEmpty()) {
                    _effect.send(AuthEffect.NavigateToHome)
                } else {
                    _effect.send(AuthEffect.ShowSnackbar("Token not found"))
                }
            }
            is Resource.Error -> {
                _state.update { it.copy(isLoading = false) }
                _effect.send(AuthEffect.ShowSnackbar(result.message ?: "ავტორიზაციის შეცდომა"))
            }
            is Resource.Loading -> {}
        }
    }

    private fun handleRegister(event: AuthEvent.RegisterClicked) = viewModelScope.launch {
        _state.update { it.copy(isLoading = true) }
        val result = repository.register(event.request)
        when (result) {
            is Resource.Success -> {
                _state.update { it.copy(isLoading = false) }
                if (!result.data?.token.isNullOrEmpty()) {
                    _effect.send(AuthEffect.ShowSnackbar("წარმატებული რეგისტრაცია!"))
                    _effect.send(AuthEffect.NavigateToHome)
                } else {
                    _effect.send(AuthEffect.ShowSnackbar("Token not found"))
                }
            }
            is Resource.Error -> {
                _state.update { it.copy(isLoading = false) }
                _effect.send(AuthEffect.ShowSnackbar(result.message ?: "რეგისტრაციის შეცდომა"))
            }
            is Resource.Loading -> {}
        }
    }
}