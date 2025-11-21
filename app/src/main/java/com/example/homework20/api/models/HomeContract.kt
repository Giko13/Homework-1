package com.example.homework20.ui.viewmodels.home
import com.example.homework20.api.models.User
import com.example.homework20.api.models.ResourceData

sealed class HomeEvent {
    object FetchInitialData : HomeEvent()
    object LogoutClicked : HomeEvent()
}

data class HomeState(
    val isLoading: Boolean = false,
    val users: List<User> = emptyList(),
    val resources: List<ResourceData> = emptyList(),
    val profileUser: User? = null,
    val errorMessage: String? = null,
    val hasLoadedAllData: Boolean = false
)

sealed class HomeEffect {
    data class ShowToast(val message: String) : HomeEffect()
    object NavigateToLogin : HomeEffect()
}