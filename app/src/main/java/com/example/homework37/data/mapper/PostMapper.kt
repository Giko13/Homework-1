package com.example.homework37.data.mapper
import com.example.homework37.data.remote.dto.PostDto
import com.example.homework37.data.remote.dto.StoryDto
import com.example.homework37.domain.model.Post
import com.example.homework37.domain.model.Story
import java.text.SimpleDateFormat
import java.util.*

fun PostDto.toDomain(): Post {
    val sdf = SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault())
    return Post(
        id = id,
        userName = "$firstName $lastName",
        avatarUrl = avatar,
        date = sdf.format(Date(postDate)),
        images = images.take(3),
        commentsCount = commentsCount,
        likesCount = likesCount,
        description = postDesc,
        canComment = canComment
    )
}

fun StoryDto.toDomain() = Story(id = id, title = title, coverUrl = cover)