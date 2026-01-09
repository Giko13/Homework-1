package com.example.challenge.domain.repository.datastore

import com.example.challenge.domain.model.user_pb.User
import kotlinx.coroutines.flow.Flow

interface DataStoreRepository {
    suspend fun saveToken(token: String)
    fun readToken(): Flow<User>
    suspend fun clear()
}