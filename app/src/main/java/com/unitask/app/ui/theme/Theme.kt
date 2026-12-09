package com.unitask.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF4F46E5), onPrimary = Color.White,
    primaryContainer = Color(0xFFE5E5FF), onPrimaryContainer = Color(0xFF252080),
    secondary = Color(0xFF5D647D), secondaryContainer = Color(0xFFE4E8F8),
    tertiary = Color(0xFF087C62), tertiaryContainer = Color(0xFFCEF4E5),
    background = Color(0xFFF8F9FE), surface = Color(0xFFFFFFFF),
    onBackground = Color(0xFF1C2338), onSurface = Color(0xFF1C2338),
    surfaceVariant = Color(0xFFECEEF6), onSurfaceVariant = Color(0xFF515970),
    outline = Color(0xFF747B91), outlineVariant = Color(0xFFDCE0ED)
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFFC1C0FF), onPrimary = Color(0xFF262080),
    primaryContainer = Color(0xFF3932A0), onPrimaryContainer = Color(0xFFE5E5FF),
    secondary = Color(0xFFC3C8E1), tertiary = Color(0xFF77DCB9),
    background = Color(0xFF121624), surface = Color(0xFF1B2132),
    onBackground = Color(0xFFE6E9F4), onSurface = Color(0xFFE6E9F4),
    surfaceVariant = Color(0xFF30384C), onSurfaceVariant = Color(0xFFC4CADB)
)

@Composable
fun UniTaskTheme(darkMode: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkMode) DarkColors else LightColors, content = content)
}
