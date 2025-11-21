package com.example.homework18.utils
import retrofit2.Response
import java.io.IOException

suspend fun <T> safeApiCall(
    call: suspend () -> Response<T>
): Resource<T> {
    return try {
        val response = call()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) {
                Resource.Success(body)
            } else {
                Resource.Error("API პასუხი ცარიელია", null)
            }
        } else {
            val errorBody = response.errorBody()?.string() ?: "უცნობი შეცდომა"
            Resource.Error("შეცდომა ${response.code()}: $errorBody", null)
        }
    } catch (e: IOException) {
        Resource.Error("ქსელის შეცდომა: შეამოწმეთ ინტერნეტი.", null)
    } catch (e: Exception) {
        Resource.Error("მოულოდნელი შეცდომა: ${e.message ?: "უცნობია"}", null)
    }
}