package com.example.homework38.presentation.registration
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework38.data.repository.FakeFieldsRepository
import com.example.homework38.domain.repository.FieldsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegistrationViewModel(private val fieldsRepository: FieldsRepository = FakeFieldsRepository()) : ViewModel() {

    private val _uiState = MutableStateFlow(RegistrationState())
    val uiState: StateFlow<RegistrationState> = _uiState.asStateFlow()

    init {
        loadFields()
    }

    private fun loadFields() {
        viewModelScope.launch {
            _uiState.value = RegistrationState(isLoading = true)
            try {
                val fieldGroups = fieldsRepository.getFields()
                _uiState.value = RegistrationState(fieldGroups = fieldGroups, isLoading = false)
            } catch (e: Exception) {
                _uiState.value = RegistrationState(error = e.message, isLoading = false)
            }
        }
    }

    fun onRegister(data: Map<Int, String>) {
        val allFields = _uiState.value.fieldGroups.flatten()
        val requiredFields = allFields.filter { it.required }
        val missingFields = requiredFields.filter { data[it.fieldId].isNullOrBlank() }

        if (missingFields.isNotEmpty()) {
            val missingFieldNames = missingFields.joinToString { it.hint }
            _uiState.value = _uiState.value.copy(error = "არ არის შევსებული ფილდი ($missingFieldNames)")
        } else {
            _uiState.value = _uiState.value.copy(registrationData = data, error = null)
            // todo navigate to another screen or show success message
        }
    }
}
