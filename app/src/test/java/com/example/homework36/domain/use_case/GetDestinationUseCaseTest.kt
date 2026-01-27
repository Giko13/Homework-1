package com.example.homework36.domain.use_case
import com.example.homework36.domain.model.Destination
import com.example.homework36.domain.repository.DestinationRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Test

class GetDestinationUseCaseTest {

    private val repository: DestinationRepository = mockk()
    private val useCase = GetDestinationUseCase(repository)

    @Test
    fun `invoke should call repository getDestinations`() = runTest {
        val mockList = listOf(
            Destination(1, "Test", "Location", 100, 5, "photo_url", "1000")
        )

        coEvery { repository.getDestinations() } returns mockList

        val result = useCase()

        assert(result == mockList)
        coVerify(exactly = 1) { repository.getDestinations() }
    }
}