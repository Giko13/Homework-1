package com.example.homework20.ui.viewmodels.home
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework20.data.Repository
import com.example.homework20.utils.Resource
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
class HomeViewModel : ViewModel() {
    private val repository = Repository()
    private val _state: MutableStateFlow<HomeState> = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()
    private val _effect = Channel<HomeEffect>()
    val effect = _effect.receiveAsFlow()
    init {
        onEvent(HomeEvent.FetchInitialData)
    }
    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.FetchInitialData -> fetchAllData()
            HomeEvent.LogoutClicked -> viewModelScope.launch { _effect.send(HomeEffect.NavigateToLogin) }
        }
    }
    private fun fetchAllData() = viewModelScope.launch {
        _state.update { it.copy(isLoading = true, errorMessage = null, hasLoadedAllData = false) }
        try {
            val usersDeferred = async { repository.getUsers() }
            val resourcesDeferred = async { repository.getResources() }
            val profileDeferred = async { repository.getUserById(id = 7) }
            val usersResult = usersDeferred.await()
            val resourcesResult = resourcesDeferred.await()
            val profileResult = profileDeferred.await()
            _state.update { currentState ->
                var newState = currentState.copy(isLoading = false, hasLoadedAllData = true)
                if (usersResult is Resource.Success) {
                    newState = newState.copy(users = usersResult.data?.data ?: emptyList())
                } else if (usersResult is Resource.Error) {
                    _effect.send(HomeEffect.ShowToast("Users Failed: ${usersResult.message}"))
                }
                if (resourcesResult is Resource.Success) {
                    newState = newState.copy(resources = resourcesResult.data?.data ?: emptyList())
                } else if (resourcesResult is Resource.Error) {
                    _effect.send(HomeEffect.ShowToast("Resources Failed: ${resourcesResult.message}"))
                }
                if (profileResult is Resource.Success) {
                    newState = newState.copy(profileUser = profileResult.data)
                } else if (profileResult is Resource.Error) {
                    _effect.send(HomeEffect.ShowToast("Profile Failed: ${profileResult.message}"))
                }
                return@update newState
            }
        } catch (e: Exception) {
            _state.update { HomeState(isLoading = false, hasLoadedAllData = true) }
            _effect.send(HomeEffect.ShowToast("Critical Error: ${e.message}"))
        }
    }
}