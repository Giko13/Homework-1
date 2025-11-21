package com.example.homework20.di

import android.content.Context
import com.example.homework20.data.TokenManager

object ServiceLocator {

    @Volatile
    private var tokenManager: TokenManager? = null

    fun initializeTokenManager(context: Context) {
        if (tokenManager == null) {
            synchronized(this) {
                if (tokenManager == null) {
                    tokenManager = TokenManager(context)
                }
            }
        }
    }

    fun provideTokenManager(): TokenManager {
        return tokenManager ?: throw IllegalStateException("TokenManager must be initialized!")
    }
}
