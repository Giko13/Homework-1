package com.example.homework20.network
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val newRequest = originalRequest.newBuilder()
            .header("X-Api-Key", "YOUR_SECRET_API_KEY")
            .build()
        return chain.proceed(newRequest)
    }
}
