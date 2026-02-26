package com.presetcalc.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary          = Blue,
    secondary        = Green,
    tertiary         = Red,
    background       = BgDark,
    surface          = Surface1,
    surfaceVariant   = Surface2,
    outline          = Border,
    onPrimary        = Color.White,
    onSecondary      = Color.White,
    onBackground     = TextMain,
    onSurface        = TextMain,
    onSurfaceVariant = TextSub
)

@Composable
fun PresetCalcTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography  = Typography,
        content     = content
    )
}
