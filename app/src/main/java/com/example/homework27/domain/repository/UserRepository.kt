package com.homework27.domain.repository
import androidx.paging.PagingData
import com.homework27.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow
interface UserRepository {
    fun getUsers(): Flow<PagingData<UserEntity>>
    suspend fun refreshUsers()
}
