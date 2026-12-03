package ru.practice.clock8

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val LightColors = lightColorScheme(
    primary = Color(0xFF8A341E),
    onPrimary = Color.White,
    secondary = Color(0xFF615343),
    tertiary = Color(0xFF4F442D),
    background = Color(0xFFF6F1EA),
    onBackground = Color(0xFF2C211D),
    surface = Color(0xFFFFFBF7),
    onSurface = Color(0xFF2C211D),
    surfaceVariant = Color(0xFFF0E2D6),
    onSurfaceVariant = Color(0xFF594D43),
    outline = Color(0xFF7B6658),
    outlineVariant = Color(0xFFD9C6B8),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFFB59D),
    onPrimary = Color(0xFF4B180B),
    secondary = Color(0xFFD8C0AB),
    tertiary = Color(0xFFF2D79D),
    background = Color(0xFF171515),
    onBackground = Color(0xFFF8EDE5),
    surface = Color(0xFF231E1D),
    onSurface = Color(0xFFF8EDE5),
    surfaceVariant = Color(0xFF3D312C),
    onSurfaceVariant = Color(0xFFD9C3B5),
    outline = Color(0xFFAB9182),
    outlineVariant = Color(0xFF51413A),
)

private val ClockTypography = Typography(
    headlineSmall = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,
        fontSize = 26.sp, lineHeight = 32.sp,
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold,
        fontSize = 22.sp, lineHeight = 28.sp,
    ),
    displaySmall = TextStyle(
        fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
        fontSize = 52.sp,
    ),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 15.sp, lineHeight = 22.sp),
)

@Composable
internal fun ClockTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = ClockTypography,
        content = content,
    )
}
