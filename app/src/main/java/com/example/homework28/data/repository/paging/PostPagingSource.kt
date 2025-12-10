package com.example.homework28.data.repository.paging
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homework28.data.models.PostModel
import com.example.homework28.data.network.ApiService

const val PAGE_SIZE = 10
class PostPagingSource(
    private val apiService: ApiService
) : PagingSource<Int, PostModel>() {
    private var cachedAllPosts: List<PostModel>? = null

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PostModel> {
        return try {
            val currentPage = params.key ?: 0
            val allPosts = cachedAllPosts ?: apiService.getAllPosts().also {
                cachedAllPosts = it
            }
            val start = currentPage * PAGE_SIZE
            val end = (currentPage + 1) * PAGE_SIZE
            val pagePosts = if (start < allPosts.size) {
                allPosts.subList(start, minOf(end, allPosts.size))
            } else {
                emptyList()
            }
            val nextKey = if (pagePosts.isEmpty() || end >= allPosts.size) null else currentPage + 1
            LoadResult.Page(
                data = pagePosts,
                prevKey = if (currentPage == 0) null else currentPage - 1,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
    override fun getRefreshKey(state: PagingState<Int, PostModel>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}