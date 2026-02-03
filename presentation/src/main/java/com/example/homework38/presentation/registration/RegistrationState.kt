package com.example.homework38.presentation.registration

import com.example.homework38.domain.model.Field

data class RegistrationState(
    val fieldGroups: List<List<Field>> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val registrationData: Map<Int, String> = emptyMap()
)
