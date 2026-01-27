package com.example.homework36.ui.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework36.domain.model.Destination
import com.example.homework36.domain.use_case.GetDestinationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DestinationViewModel(private val getDestinationUseCase: GetDestinationUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow<List<Destination>>(emptyList())
    val uiState: StateFlow<List<Destination>> = _uiState

    fun loadDestinations() {
        viewModelScope.launch {
            _uiState.value = getDestinationUseCase()
        }
    }
}