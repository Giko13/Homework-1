package com.example.homework38.presentation.registration
import com.example.homework38.data.model.Field
import com.example.homework38.domain.repository.FieldsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class RegistrationViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: RegistrationViewModel
    private lateinit var repository: FieldsRepository

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @Test
    fun `onRegister with missing required fields returns error`() = runTest {
        // Given
        repository = FakeFieldsRepositoryError()
        viewModel = RegistrationViewModel(repository)
        testDispatcher.scheduler.advanceUntilIdle() // Ensure init block is completed
        viewModel.onRegister(emptyMap())
        testDispatcher.scheduler.advanceUntilIdle()
        val expectedError = "არ არის შევსებული ფილდი (Username, Email, Phone, Full Name, PIN, CONFIRM PIN)"
        assertEquals(expectedError, viewModel.uiState.value.error)
    }

    @Test
    fun `onRegister with all required fields is successful`() = runTest {
        repository = FakeFieldsRepository()
        viewModel = RegistrationViewModel(repository)
        testDispatcher.scheduler.advanceUntilIdle()
        val data = mapOf(
            1 to "TestUser",
            2 to "test@example.com",
            3 to "123456789",
            4 to "Test User",
            5 to "1234",
            6 to "1234"
        )
        viewModel.onRegister(data)
        testDispatcher.scheduler.advanceUntilIdle()
        assertNull(viewModel.uiState.value.error)
        assertEquals(data, viewModel.uiState.value.registrationData)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
}

class FakeFieldsRepository : FieldsRepository {
    override suspend fun getFields(): List<List<Field>> {
        return listOf(
            listOf(
                Field(1, "Username", "input", "text", true, true, "icon_person"),
                Field(2, "Email", "input", "email", true, true, "icon_email"),
                Field(3, "Phone", "input", "number", true, true, "icon_phone")
            ),
            listOf(
                Field(4, "Full Name", "input", "text", true, true, "icon_person"),
                Field(89, "Birthday", "chooser", null, false, true, "icon_birthday"),
                Field(898, "Gender", "chooser", null, false, true, "icon_gender")
            ),
            listOf(
                Field(5, "PIN", "input", "password", true, true, "icon_pin"),
                Field(6, "CONFIRM PIN", "input", "password", true, true, "icon_pin")
            )
        )
    }
}

class FakeFieldsRepositoryError : FieldsRepository {
    override suspend fun getFields(): List<List<Field>> {
        return listOf(
            listOf(
                Field(1, "Username", "input", "text", true, true, "icon_person"),
                Field(2, "Email", "input", "email", true, true, "icon_email"),
                Field(3, "Phone", "input", "number", true, true, "icon_phone")
            ),
            listOf(
                Field(4, "Full Name", "input", "text", true, true, "icon_person"),
                Field(89, "Birthday", "chooser", null, false, true, "icon_birthday"),
                Field(898, "Gender", "chooser", null, false, true, "icon_gender")
            ),
            listOf(
                Field(5, "PIN", "input", "password", true, true, "icon_pin"),
                Field(6, "CONFIRM PIN", "input", "password", true, true, "icon_pin")
            )
        )
    }
}
