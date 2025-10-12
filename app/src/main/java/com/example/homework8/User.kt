package com.example.homework8

import java.io.Serializable

data class User(
    val firstName: String,
    val lastName: String,
    val age: Int,
    val email: String
) : Serializable