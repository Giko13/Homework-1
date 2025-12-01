package com.homework24.data.repository
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.homework24.data.api.UserService
import com.homework24.data.model.User
import com.homework24.data.paging.UserPagingSource
import kotlinx.coroutines.flow.Flow
class UserRepository(private val userService: UserService) {
    fun getUsers(): Flow<PagingData<User>> {
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = false,
                initialLoadSize = 12
            ),
            pagingSourceFactory = {
                UserPagingSource(userService)
            }
        ).flow
    }
}