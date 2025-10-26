package com.example.homework13
import android.os.Parcelable
import androidx.annotation.DrawableRes
import kotlinx.parcelize.Parcelize

@Parcelize
data class Address(
    val id: Int,
    val type: String,
    val fullAddress: String,
    val isSelected: Boolean = false,
    @DrawableRes val iconResId: Int = R.drawable.ic_home_address
) : Parcelable