package com.example.homework29.presentation.screen
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.homework29.data.remote.RetrofitClient
import com.example.homework29.databinding.FragmentCategoryBinding
import com.example.homework29.domain.usecase.GetCategoriesUseCase
import com.example.homework29.presentation.common.BaseFragment
import kotlinx.coroutines.launch

class CategoryFragment : BaseFragment<FragmentCategoryBinding>(FragmentCategoryBinding::inflate) {
    private lateinit var viewModel: CategoryViewModel
    private val adapter = CategoryAdapter()
    override fun start() {
        setupViewModel()
        setupUI()
        observeViewModel()
    }
    private fun setupViewModel() {
        val useCase = GetCategoriesUseCase(RetrofitClient.service)
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T = CategoryViewModel(useCase) as T
        }
        viewModel = ViewModelProvider(this, factory)[CategoryViewModel::class.java]
    }
    private fun setupUI() {
        binding.recyclerView.adapter = adapter
        binding.etSearch.doAfterTextChanged {
            viewModel.onSearch(it?.toString() ?: "")
        }
    }
    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.categoriesState.collect {
                adapter.submitList(it)
            }
        }
    }
}