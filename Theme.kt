package com.pluto.assistant.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PlutoColours = darkColorScheme(
    primary = Color(0xFF59D6FF),
    secondary = Color(0xFF8B9CFF),
    background = Color(0xFF080D18),
    surface = Color(0xFF111B2B),
    onPrimary = Color(0xFF00131C),
    onBackground = Color(0xFFEAF4FF),
    onSurface = Color(0xFFEAF4FF)
)

@Composable
fun PlutoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = PlutoColours, content = content)
}
