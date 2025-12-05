package com.example.summery6.data.model
import com.example.summery6.domain.model.Workspace

fun WorkspaceDto.toDomain() = Workspace(
    id = id,
    title = title,
    location = location,
    altitude = altitude_m,
    price = price,
    stars = stars,
    image = image
)
