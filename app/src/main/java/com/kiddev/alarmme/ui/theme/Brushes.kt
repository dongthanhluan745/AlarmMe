package com.kiddev.alarmme.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object AppBrush{
    val RedGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFFE7000B),
            Color(0xFFC10007)
        ),
        start = Offset(0f, 0f),
        end = Offset(1000f, 1000f)
    )

    val GreenGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF00A63E),
            Color(0xFF008236)
        )
    )

    val OrangeGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFFD08700),
            Color(0xFFF54900)
        ),
        start = Offset(0f, 0f),
        end = Offset(1000f, 1000f)
    )

    val RedGradientSecondary = Brush.linearGradient(
        colors = listOf(
            Color(0xFFF54900),
            Color(0xFFC10007)
        ),
        start = Offset(0f, 0f),
        end = Offset(1000f, 1000f)
    )
}