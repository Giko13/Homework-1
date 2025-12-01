package com.homework24.data.paging
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.homework24.data.api.UserService
import com.homework24.data.model.User
import java.lang.Exception
import java.io.IOException
class UserPagingSource(
    private val userService: UserService,
    private val perPage: Int = 6
) : PagingSource<Int, User>() {
    override fun getRefreshKey(state: PagingState<Int, User>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, User> {
        val position = params.key ?: 1
        try {
            val response = userService.getUsers(page = position, perPage = params.loadSize)
            if (!response.isSuccessful || response.body() == null) {
                return LoadResult.Error(IOException("API call failed or empty body: ${response.code()}"))
            }
            val users = response.body()!!.data
            val totalPages = response.body()!!.totalPages
            val nextKey = if (position < totalPages) position + 1 else null
            val prevKey = if (position == 1) null else position - 1
            return LoadResult.Page(
                data = users,
                prevKey = prevKey,
                nextKey = nextKey
            )
        } catch (exception: IOException) {
            return LoadResult.Error(exception)
        } catch (exception: Exception) {
            return LoadResult.Error(exception)
        }
    }
}