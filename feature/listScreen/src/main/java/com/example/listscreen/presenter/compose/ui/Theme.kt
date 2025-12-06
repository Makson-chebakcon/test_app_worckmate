package com.example.listscreen.presenter.compose.ui

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Typography


private val LightColors = lightColorScheme(
    primary = Color(0xFF0066CC),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFCCE5FF),
    onPrimaryContainer = Color(0xFF002244),

    background = Color(0xFFF8F9FA),
    onBackground = Color(0xFF212529),

    surface = Color.White,
    onSurface = Color(0xFF212529),

    secondary = Color(0xFF6C757D),
    onSecondary = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF66B2FF),
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF003366),
    onPrimaryContainer = Color.White,

    background = Color(0xFF121212),
    onBackground = Color(0xFFE9ECEF),

    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE9ECEF),

    secondary = Color(0xFFADB5BD),
    onSecondary = Color.Black
)

// -----------------------------
// TYPOGRAPHY
// -----------------------------

val AppTypography = Typography(

    // H1 – Заголовок экрана
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp
    ),

    // H2 – Подзаголовок
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp
    ),

    // H3 — мелкий заголовок
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp
    ),

    // Body large — обычный текст
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp
    ),

    // Body medium
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    ),

    // Body small
    bodySmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Light,
        fontSize = 14.sp
    ),

    // LABEL (кнопки)
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp
    )
)

// -----------------------------
// SHAPES
// -----------------------------
val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(4),
    small = androidx.compose.foundation.shape.RoundedCornerShape(8),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(12),
    large = androidx.compose.foundation.shape.RoundedCornerShape(16),
    extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(24)
)

// -----------------------------
// MAIN THEME
// -----------------------------
@Composable
fun AppTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}