package com.example.homework20.data
import com.example.homework20.api.RetrofitInstance
import com.example.homework20.api.models.AuthRequest
import com.example.homework20.api.models.AuthResponse
import com.example.homework20.api.models.User
import com.example.homework20.api.models.UserListResponse
import com.example.homework20.api.models.ResourceListResponse
import com.example.homework20.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
class Repository {
    private val apiService = RetrofitInstance.api
    suspend fun login(request: AuthRequest): Resource<AuthResponse> {
        return safeApiCall { apiService.login(request) }
    }
    suspend fun register(request: AuthRequest): Resource<AuthResponse> {
        return safeApiCall { apiService.register(request) }
    }
    suspend fun getUsers(page: Int = 1): Resource<UserListResponse> {
        return safeApiCall { apiService.getUsers(page) }
    }
    suspend fun getResources(): Resource<ResourceListResponse> {
        return safeApiCall { apiService.getResources() }
    }
    suspend fun getUserById(id: Int): Resource<User> {
        return safeApiCall { apiService.getUserById(id) }
    }
    private suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): Resource<T> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiCall.invoke()
                if (response.isSuccessful) {
                    Resource.Success(response.body())
                } else {
                    val errorBody = response.errorBody()?.string()
                    Resource.Error(errorBody ?: "Unknown error occurred")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Network error occurred")
            }
        }
    }
}