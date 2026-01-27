package com.example.homework36.ui.viewmodel

import com.example.homework36.domain.model.Destination
import com.example.homework36.domain.use_case.GetDestinationUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*

@OptIn(ExperimentalCoroutinesApi::class)
class DestinationViewModelTest {
    private lateinit var viewModel: DestinationViewModel
    private val useCase: GetDestinationUseCase = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @Test
    fun `loadDestinations updates state correctly`() = runTest {
        val mockData = listOf(Destination(1, "T", "L", 1, 5, "P", "N"))
        coEvery { useCase() } returns mockData
        viewModel = DestinationViewModel(useCase)
        viewModel.loadDestinations()
        assert(viewModel.uiState.value == mockData)
    }
}