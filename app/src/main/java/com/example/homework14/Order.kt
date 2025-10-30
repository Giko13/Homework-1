package com.example.homework14
data class Order(
    val id: String,
    val trackingNumber: String,
    val date: String,
    val quantity: Int,
    val subtotal: String,
    var status: OrderStatus
)