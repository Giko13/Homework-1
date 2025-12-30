package com.example.homework29.domain.usecase
import com.example.homework29.data.remote.CategoryDto
import com.example.homework29.data.remote.CategoryService
import com.example.homework29.domain.model.CategoryEntity

class GetCategoriesUseCase(private val service: CategoryService) {

    suspend fun execute(query: String): List<CategoryEntity> {
        val rawData = service.getCategories()
        val flattenedList = mutableListOf<CategoryEntity>()

        fun flatten(list: List<CategoryDto>, currentDepth: Int) {
            for (item in list) {
                flattenedList.add(
                    CategoryEntity(
                        id = item.id,
                        name = item.name,
                        depth = currentDepth
                    )
                )
                item.children?.let {
                    if (it.isNotEmpty()) {
                        flatten(it, currentDepth + 1)
                    }
                }
            }
        }

        flatten(rawData, 0)

        return if (query.isEmpty()) {
            flattenedList
        } else {
            flattenedList.filter { it.name.contains(query, ignoreCase = true) }
        }
    }
}