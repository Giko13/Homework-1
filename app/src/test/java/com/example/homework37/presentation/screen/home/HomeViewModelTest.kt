package com.example.homework37.presentation.screen.home
import com.example.homework37.domain.usecase.GetPostsUseCase
import com.example.homework37.domain.usecase.GetStoriesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var getPostsUseCase: GetPostsUseCase
    private lateinit var getStoriesUseCase: GetStoriesUseCase
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getPostsUseCase = mock(GetPostsUseCase::class.java)
        getStoriesUseCase = mock(GetStoriesUseCase::class.java)
    }
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    @Test
    fun `loadContent updates state to success when data is fetched`() = runTest {
        `when`(getPostsUseCase()).thenReturn(emptyList())
        `when`(getStoriesUseCase()).thenReturn(emptyList())
        viewModel = HomeViewModel(getPostsUseCase, getStoriesUseCase)
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(false, viewModel.state.value.isLoading)
        assertEquals(0, viewModel.state.value.posts.size)
        assertEquals(null, viewModel.state.value.errorMessage)
    }
}