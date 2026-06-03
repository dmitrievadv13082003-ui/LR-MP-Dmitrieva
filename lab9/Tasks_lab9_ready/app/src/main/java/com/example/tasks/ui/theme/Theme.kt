package com.example.tasks.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF93C5FD),
    onPrimary = Color(0xFF0F172A),
    primaryContainer = Color(0xFF1D4ED8),
    onPrimaryContainer = Color(0xFFFFFFFF),
    secondary = Color(0xFFCBD5E1),
    onSecondary = Color(0xFF111827),
    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF1E293B),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF334155),
    onSurfaceVariant = Color(0xFFE2E8F0),
    outline = Color(0xFF64748B),
    error = Color(0xFFF87171),
    onError = Color(0xFF0F172A)
)

private val LightColorScheme = lightColorScheme(
    primary = TasksBlue,
    onPrimary = Color.White,
    primaryContainer = TasksBlueLight,
    onPrimaryContainer = TasksBlueDark,
    secondary = TasksTextMuted,
    onSecondary = Color.White,
    background = TasksBackground,
    onBackground = TasksText,
    surface = TasksSurface,
    onSurface = TasksText,
    surfaceVariant = TasksSurfaceVariant,
    onSurfaceVariant = TasksTextMuted,
    outline = TasksOutline,
    error = TasksError,
    onError = Color.White
)

@Composable
fun TasksTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
