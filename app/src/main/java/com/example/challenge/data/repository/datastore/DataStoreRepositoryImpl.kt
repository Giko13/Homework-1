package com.example.challenge.data.repository.datastore

import androidx.datastore.core.DataStore
import com.example.challenge.domain.model.user_pb.User
import com.example.challenge.domain.repository.datastore.DataStoreRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DataStoreRepositoryImpl @Inject constructor(private val dataStore: DataStore<User>) : DataStoreRepository {
    override suspend fun saveToken(token: String) {
        dataStore.updateData {
            it.toBuilder().setToken(token).build()
        }
    }

    override fun readToken(): Flow<User> {
        return dataStore.data
    }

    override suspend fun clear() {
        dataStore.updateData {
            it.toBuilder().clear().build()
        }
    }
}