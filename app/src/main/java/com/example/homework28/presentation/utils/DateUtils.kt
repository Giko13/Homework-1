package com.example.homework28.presentation.utils
import java.text.SimpleDateFormat
import java.util.*

fun Long.toFormattedDate(format: String = "MMM dd, yyyy"): String {
    val date = Date(this)
    val sdf = SimpleDateFormat(format, Locale.getDefault())
    return sdf.format(date)
}