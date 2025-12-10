package com.example.homework28.data.repository
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.homework28.data.models.PostModel
import com.example.homework28.data.models.StoryModel
import com.example.homework28.data.network.ApiService
import com.example.homework28.data.repository.paging.PAGE_SIZE
import com.example.homework28.data.repository.paging.PostPagingSource
import kotlinx.coroutines.flow.Flow

class AppRepository(private val apiService: ApiService) {
    suspend fun getStories(): List<StoryModel> {
        return apiService.getStories()
    }
    fun getPagedPosts(): Flow<PagingData<PostModel>> {
        return Pager(
            config = PagingConfig(pageSize = PAGE_SIZE, enablePlaceholders = false),
            pagingSourceFactory = { PostPagingSource(apiService) }
        ).flow
    }
}