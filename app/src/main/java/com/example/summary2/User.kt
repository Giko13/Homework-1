package com.example.summary2

import java.io.Serializable

data class User(
    var id: Int,
    var firstName: String,
    var lastName: String,
    var birthDay: String,
    var address: String,
    var email: String,
    var desc: String? = null
) : Serializable