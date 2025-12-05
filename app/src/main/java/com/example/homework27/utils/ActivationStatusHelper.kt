package com.homework27.utils
import android.graphics.Color
data class ActivationUi(
    val label: String,
    val color: Int
)
object ActivationStatusHelper {
    fun mapStatus(status: Int): ActivationUi {
        return when {
            status <= 0 -> ActivationUi("Not activated", Color.GRAY)
            status == 1 -> ActivationUi("Online", Color.GREEN)
            status == 2 -> ActivationUi("Active few minutes ago", Color.BLUE)
            status in 3..22 -> ActivationUi("Active few hours ago", Color.YELLOW)
            else -> ActivationUi("Inactive long time", Color.RED)
        }
    }
}
