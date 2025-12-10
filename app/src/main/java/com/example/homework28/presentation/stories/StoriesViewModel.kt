package com.example.homework28.presentation.stories
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework28.data.models.StoryModel
import com.example.homework28.data.repository.AppRepository
import kotlinx.coroutines.launch

class StoriesViewModel(private val repository: AppRepository) : ViewModel() {
    private val _stories = MutableLiveData<List<StoryModel>>()
    val stories: LiveData<List<StoryModel>> = _stories
    init {
        fetchStories()
    }
    private fun fetchStories() {
        viewModelScope.launch {
            try {
                _stories.value = repository.getStories()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}