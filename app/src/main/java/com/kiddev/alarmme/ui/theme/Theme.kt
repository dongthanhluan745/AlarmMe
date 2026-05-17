package com.kiddev.alarmme.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AlarmMeColorScheme = darkColorScheme(
    primary = AlarmPalette.Primary,
    onPrimary = AlarmPalette.OnPrimary,

    secondary = AlarmPalette.Secondary,
    onSecondary = AlarmPalette.OnSecondary,

    tertiary = AlarmPalette.OnSurfaceVariant,
    background = AlarmPalette.Background,

    primaryContainer = AlarmPalette.HomeBackground,

    onBackground = AlarmPalette.OnBackground,
    surface = AlarmPalette.Surface,
    onSurface = AlarmPalette.OnSurface,
    surfaceVariant = AlarmPalette.SurfaceVariant,
    onSurfaceVariant = AlarmPalette.OnSurfaceVariant,
    outline = AlarmPalette.Outline,
    error = AlarmPalette.Error,
    onError = AlarmPalette.OnError,
)

@Composable
fun AlarmMeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AlarmMeColorScheme,
        typography = Typography,
        content = content,
    )
}
