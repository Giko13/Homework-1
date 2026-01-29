package com.example.homework37.domain.usecase
import com.example.homework37.domain.repository.PostRepository
class GetStoriesUseCase(private val repository: PostRepository) {
    suspend operator fun invoke() = repository.getStories()
}