package com.example.summery8.di
import com.example.summery8.data.remote.ChatApiService
import com.example.summery8.data.repository.ChatRepositoryImpl
import com.example.summery8.domain.repository.ChatRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideChatApi(): ChatApiService {
        return Retrofit.Builder()
            .baseUrl(ChatApiService.BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(ChatApiService::class.java)
    }
    @Provides
    @Singleton
    fun provideChatRepository(api: ChatApiService): ChatRepository {
        return ChatRepositoryImpl(api)
    }
}