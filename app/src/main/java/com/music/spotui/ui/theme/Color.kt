package com.music.spotui.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Identitas G aurora ungu-biru (sama keluarga dengan G Tube / G Browser).
val AuroraViolet = Color(0xFF7C3AED)
val AuroraBlue = Color(0xFF2563EB)
val AuroraCyan = Color(0xFF22D3EE)
val AuroraLavender = Color(0xFFB79CFF)
val AuroraAccent = Color(0xFF9D7BFF)
val AuroraDeep = Color(0xFF120E24)
val AuroraSurface = Color(0xFF1E1738)
val AuroraSurfaceHigh = Color(0xFF2A1F4D)
val AuroraOnSurface = Color(0xFFF2EFFF)
val AuroraMuted = Color(0xFFC9C2E8)

val Purple80 = AuroraLavender
val PurpleGrey80 = AuroraMuted
val Pink80 = AuroraCyan
val Purple40 = AuroraViolet
val PurpleGrey40 = Color(0xFF5B4A8A)
val Pink40 = AuroraBlue
val AppBackground = AuroraDeep
val GridBackground = AuroraSurfaceHigh
val AppPalette = AuroraAccent

val AuroraGradient = Brush.horizontalGradient(
    colors = listOf(AuroraViolet, AuroraBlue, AuroraCyan)
)
val AuroraBackground = Brush.verticalGradient(
    colors = listOf(Color(0xFF241447), Color(0xFF160F30), AuroraDeep)
)
