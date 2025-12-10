package com.example.homework28.presentation.posts
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.homework28.data.models.PostModel
import com.example.homework28.data.repository.AppRepository
import kotlinx.coroutines.flow.Flow

class PostsViewModel(repository: AppRepository) : ViewModel() {
    val postsFlow: Flow<PagingData<PostModel>> =
        repository.getPagedPosts()
            .cachedIn(viewModelScope)
}