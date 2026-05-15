package com.hastakala.shop.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFD2B48C), // Tan
    secondary = Color(0xFF8B4513), // SaddleBrown
    tertiary = Color(0xFF556B2F)  // DarkOliveGreen
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF8B4513), // SaddleBrown
    secondary = Color(0xFFD2B48C), // Tan
    tertiary = Color(0xFF556B2F), // DarkOliveGreen
    background = Color(0xFFFFF8DC), // Cornsilk
    surface = Color(0xFFFFF8DC),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = Color(0xFF3E2723), // Dark Brown
    onSurface = Color(0xFF3E2723),
)

@Composable
fun HastaKalaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
