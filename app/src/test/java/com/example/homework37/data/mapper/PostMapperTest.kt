package com.example.homework37.data.mapper
import com.example.homework37.data.remote.dto.PostDto
import org.junit.Assert.assertEquals
import org.junit.Test

class PostMapperTest {

    @Test
    fun `map PostDto to Post correctly formats date and limits images`() {
        val dto = PostDto(
            id = 1,
            avatar = "url",
            postDate = 1706428800000L,
            firstName = "Giorgi",
            lastName = "Beridze",
            images = listOf("img1", "img2", "img3", "img4"), // 4 სურათი
            commentsCount = 10,
            likesCount = 100,
            postDesc = "Test",
            canComment = true,
            canPostPhoto = true
        )
        val domain = dto.toDomain()
        assertEquals("Giorgi Beridze", domain.userName)
        assertEquals(3, domain.images.size) // უნდა იყოს მაქსიმუმ 3
        assert(domain.date.contains("Jan") || domain.date.contains("იან")) // ამოწმებს თვეს
    }
}