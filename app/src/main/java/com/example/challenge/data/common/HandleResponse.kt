package com.example.challenge.data.common

import kotlinx.coroutines.flow.flow
import retrofit2.Response

class HandleResponse {
    fun <T : Any> safeApiCall(call: suspend () -> Response<T>) = flow {
        emit(Resource.Loading(true))
        try {
            val response = call()
            if (response.isSuccessful) {
                response.body()?.let {
                    emit(Resource.Success(it))
                }
            } else {
                emit(Resource.Error(response.errorBody()?.string() ?: "An unexpected error occurred"))
            }
        } catch (e: Throwable) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        }
        emit(Resource.Loading(false))
    }
}
