package com.homework27.data.mapper
import com.homework27.data.local.entity.UserEntity
import com.homework27.data.remote.dto.UserDto

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        avatar = avatar ?: ""
    )
}
