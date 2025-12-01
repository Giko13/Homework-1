package com.homework24.ui.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.homework24.data.model.LoginRequest
import com.homework24.data.model.LoginResponse
import com.homework24.data.model.RegisterRequest
import com.homework24.data.model.RegisterResponse
import com.homework24.data.repository.AuthRepository
import com.homework24.utils.Resource
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _loginStatus = MutableStateFlow<Resource<LoginResponse>>(Resource.Idle())
    val loginStatus: StateFlow<Resource<LoginResponse>> = _loginStatus
    private val _registerStatus = MutableStateFlow<Resource<RegisterResponse>>(Resource.Idle())
    val registerStatus: StateFlow<Resource<RegisterResponse>> = _registerStatus
    private val _navigateToHome = MutableSharedFlow<Boolean>()
    val navigateToHome: SharedFlow<Boolean> = _navigateToHome
    private val _navigateToLoginFromRegister = MutableSharedFlow<Boolean>()
    val navigateToLoginFromRegister: SharedFlow<Boolean> = _navigateToLoginFromRegister
    fun login(request: LoginRequest) {
        viewModelScope.launch {
            _loginStatus.value = Resource.Loading()
            when (val result = repository.login(request)) {
                is Resource.Success -> {
                    _loginStatus.value = result
                    _navigateToHome.emit(value = true)
                }
                is Resource.Error -> {
                    _loginStatus.value = Resource.Error(message = result.message ?: "Unknown error")
                }
                is Resource.Loading -> Unit
                is Resource.Idle -> Unit
            }
        }
    }
    fun register(request: RegisterRequest) {
        viewModelScope.launch {
            _registerStatus.value = Resource.Loading()
            when (val result = repository.register(request)) {
                is Resource.Success -> {
                    _registerStatus.value = result
                    _navigateToLoginFromRegister.emit(value = true)
                }
                is Resource.Error -> {
                    _registerStatus.value = Resource.Error(message = result.message ?: "Unknown error")
                }
                is Resource.Loading -> Unit
                is Resource.Idle -> Unit
            }
        }
    }