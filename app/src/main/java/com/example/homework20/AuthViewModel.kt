package com.example.homework20.ui.viewmodels.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.AuthRepository
import com.example.homework20.api.models.AuthRequest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()

    private val _state = MutableStateFlow(AuthState())
    val state = _state.asStateFlow()

    private val _effect = Channel<AuthEffect>()
    val effect = _effect.receiveAsFlow()

    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.LoginClicked -> login(event.request)
            is AuthEvent.RegisterClicked -> register(event.request)
        }
    }

    private fun login(request: AuthRequest) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val authResponse = repository.login(request)
                _effect.send(AuthEffect.NavigateToHome)
            } catch (e: Exception) {
                _effect.send(AuthEffect.ShowSnackbar(e.message ?: "ავტორიზაციის შეცდომა"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    private fun register(request: AuthRequest) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val response = repository.register(request)
                if (response.isSuccessful) {
                    _effect.send(AuthEffect.ShowSnackbar("წარმატებული რეგისტრაცია!"))
                    _effect.send(AuthEffect.NavigateToHome)
                } else {
                    _effect.send(AuthEffect.ShowSnackbar(response.errorBody()?.string() ?: "რეგისტრაციის შეცდომა"))
                }
            } catch (e: Exception) {
                _effect.send(AuthEffect.ShowSnackbar(e.message ?: "რეგისტრაციის შეცდომა"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}
