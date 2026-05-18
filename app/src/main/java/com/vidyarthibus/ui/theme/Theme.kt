package com.vidyarthibus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val DeepBlue       = Color(0xFF0D2B6E)
val MidBlue        = Color(0xFF1A4DAB)
val LightBlue      = Color(0xFFD6E4FF)
val GoldenYellow   = Color(0xFFFFD700)
val White          = Color(0xFFFFFFFF)
val CrowdEmpty     = Color(0xFF1A7A3C)
val CrowdSeated    = Color(0xFFE07000)
val CrowdFull      = Color(0xFFCC0000)
val CrowdCancelled = Color(0xFF8B0000)

private val ColorScheme = darkColorScheme(
    primary            = GoldenYellow,
    onPrimary          = DeepBlue,
    background         = DeepBlue,
    onBackground       = White,
    surface            = MidBlue,
    onSurface          = White,
)

@Composable
fun VidyarthiBusTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = ColorScheme, content = content)
}
