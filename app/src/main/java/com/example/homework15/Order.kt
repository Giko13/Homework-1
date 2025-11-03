package com.example.homework15.data
data class Order(
    val id: Int,
    val name: String,
    val price: Double,
    val color: String,
    val quantity: Int,
    val imageUrl: String,
    val isCompleted: Boolean,
    val canReview: Boolean
)