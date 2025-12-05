package com.homework27.data.repository
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.homework27.data.local.dao.UserDao
import com.homework27.data.mapper.toEntity
import com.homework27.data.remote.api.UserApi
import com.homework27.data.local.entity.UserEntity
import com.homework27.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: UserApi,
    private val dao: UserDao
) : UserRepository {
    override fun getUsers(): Flow<PagingData<UserEntity>> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { dao.getUsersPaging() }
        ).flow
    }
    override suspend fun refreshUsers() {
        val users = api.getUsers()      // List<UserDto>
        val entities = users.map { it.toEntity() }
        dao.clear()
        dao.insertUsers(entities)
    }
}
