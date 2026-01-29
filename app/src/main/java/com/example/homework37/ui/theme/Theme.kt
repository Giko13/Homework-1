package com.example.homework37.ui.theme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val DarkBackground = Color(0xFF121212)
val DarkSurface = Color(0xFF1E1E1E)
val DarkOnSurface = Color.White
val LightBackground = Color(0xFFF5F5F5)
val LightSurface = Color.White
val LightOnSurface = Color.Black
val AccentColor = Color(0xFF3897F0)

data class AppColors(
    val background: Color,
    val surface: Color,
    val onSurface: Color,
    val primary: Color
)

val DarkColorScheme = AppColors(
    background = DarkBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    primary = AccentColor
)

val LightColorScheme = AppColors(
    background = LightBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    primary = AccentColor
)

data class AppTypography(
    val header: TextStyle = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    ),
    val body: TextStyle = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal
    )
)

val LocalAppColors = staticCompositionLocalOf { LightColorScheme }
val LocalAppTypography = staticCompositionLocalOf { AppTypography() }

@Composable
fun Homework37Theme(
    isDarkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (isDarkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides AppTypography(),
        content = content
    )
}