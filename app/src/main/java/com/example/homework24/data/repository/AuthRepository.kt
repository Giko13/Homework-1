package com.homework24.data.repository
import com.homework24.data.api.AuthService
import com.homework24.data.model.LoginRequest
import com.homework24.data.model.LoginResponse
import com.homework24.utils.Resource
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
class AuthRepository(private val authService: AuthService) {
    private suspend fun <T> safeApiCall(call: suspend () -> Response<T>): Resource<T> {
        return try {
            val response = call()
            if (response.isSuccessful) {
                response.body()?.let { body ->
                    Resource.Success(body)
                } ?: Resource.Error("Response body is empty.")
            } else {
                val errorBodyString = response.errorBody()?.string()
                val errorMessage = if (errorBodyString.isNullOrEmpty()) {
                    "Error ${response.code()}: Unknown API error"
                } else {
                    "Error ${response.code()}: ${errorBodyString}"
                }
                Resource.Error(errorMessage)
            }
        } catch (e: Exception) {
            val errorMessage = when (e) {
                is IOException -> "Network error. Please check your internet connection."
                is HttpException -> "Server error occurred: ${e.code()}"
                else -> "An unexpected error occurred: ${e.localizedMessage}"
            }
            Resource.Error(errorMessage)
        }
    }
    suspend fun login(request: LoginRequest): Resource<LoginResponse> {
        return safeApiCall { authService.login(request) }
    }
}