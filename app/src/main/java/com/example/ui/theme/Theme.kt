package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val JOYAColorScheme = darkColorScheme(
    primary = NeonBlue,
    secondary = ElectricViolet,
    tertiary = CyberPink,
    background = VoidBackground,
    surface = SolidSurface,
    onPrimary = VoidBackground,
    onSecondary = TextPrimary,
    onTertiary = TextPrimary,
    onBackground = TextPrimary,
    onSurface = TextPrimary
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // We strictly use dark theme for JOYA's futuristic styling
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = JOYAColorScheme,
        typography = Typography,
        content = content
    )
}
