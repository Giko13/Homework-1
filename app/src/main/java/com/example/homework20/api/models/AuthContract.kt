package com.example.homework20.ui.viewmodels.auth
import com.example.homework20.api.models.AuthRequest

sealed class AuthEvent {
    data class LoginClicked(val request: AuthRequest) : AuthEvent()
    data class RegisterClicked(val request: AuthRequest) : AuthEvent()
}

data class AuthState(
    val isLoading: Boolean = false
)

sealed class AuthEffect {
    data class ShowSnackbar(val message: String) : AuthEffect()
    object NavigateToHome : AuthEffect()
    object NavigateToLogin : AuthEffect()
}