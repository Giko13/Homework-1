package com.homework24.ui.main
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.homework24.data.model.User
import com.homework24.data.repository.UserRepository
import kotlinx.coroutines.flow.Flow
class HomeViewModel(private val repository: UserRepository) : ViewModel() {

    val users: Flow<PagingData<User>> = repository.getUsers()
        .cachedIn(viewModelScope)

}