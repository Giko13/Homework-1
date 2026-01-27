package com.example.homework36.ui.theme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

data class AppColors(
    val background: Color,
    val cardBackground: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val buttonBackground: Color,
    val buttonText: Color
)

data class AppTypography(
    val title: TextStyle,
    val body: TextStyle,
    val label: TextStyle,
    val button: TextStyle
)

val LightPalette = AppColors(
    background = Color(0xFFFFFFFF),
    cardBackground = Color(0xFFF5F5F5),
    textPrimary = Color(0xFF1A1A1A),
    textSecondary = Color(0xFF757575),
    accent = Color(0xFF1A1A1A),
    buttonBackground = Color(0xFF1A1A1A),
    buttonText = Color.White
)

val DarkPalette = AppColors(
    background = Color(0xFF121212),
    cardBackground = Color(0xFF1E1E1E),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xFFB0B0B0),
    accent = Color(0xFFFFFFFF),
    buttonBackground = Color.White,
    buttonText = Color.Black
)

val AppTextStyles = AppTypography(
    title = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold),
    body = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Normal),
    label = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium),
    button = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold)
)

val LocalAppColors = staticCompositionLocalOf { LightPalette }
val LocalAppTypography = staticCompositionLocalOf { AppTextStyles }

@Composable
fun Homework36Theme(darkTheme: Boolean, content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkPalette else LightPalette
    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppTypography provides AppTextStyles,
        content = content
    )
}

object AppTheme {
    val colors: AppColors @Composable @ReadOnlyComposable get() = LocalAppColors.current
    val typography: AppTypography @Composable @ReadOnlyComposable get() = LocalAppTypography.current
}