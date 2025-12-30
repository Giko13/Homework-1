package com.example.homework29.presentation.screen
import com.example.homework29.domain.model.CategoryEntity
import com.example.homework29.domain.usecase.GetCategoriesUseCase
import com.example.homework29.presentation.common.BaseViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*

@OptIn(FlowPreview::class)
class CategoryViewModel(private val useCase: GetCategoriesUseCase) : BaseViewModel() {
    private val _searchFlow = MutableStateFlow("")
    private val _categoriesState = MutableStateFlow<List<CategoryEntity>>(emptyList())
    val categoriesState = _categoriesState.asStateFlow()
    init {
        launchSafe {
            _searchFlow
                .debounce(500)
                .distinctUntilChanged()
                .collect { query ->
                    val result = useCase.execute(query)
                    _categoriesState.value = result
                }
        }
    }
    fun onSearch(query: String) {
        _searchFlow.value = query
    }
}