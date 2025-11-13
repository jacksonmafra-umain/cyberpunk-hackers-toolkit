package com.umain.cyberpunk.ui.theme

import androidx.compose.ui.graphics.Color

val Background = Color(0xFF000000)
val PrimaryText = Color(0xFF00FFFF) // Cyan
val AccentText = Color(0xFF22DE80) // Acid Green
val SecondaryText = Color(0xFFE879F9) // Magenta
val MutedText = PrimaryText.copy(alpha = 0.6f)

val BorderColor = PrimaryText.copy(alpha = 0.3f)
val BorderColorHover = PrimaryText.copy(alpha = 0.5f)
val BorderColorAccent = AccentText.copy(alpha = 0.5f)

val ComponentBackground = Color(0x33083344) // rgba(8, 51, 68, 0.2)
val ComponentBackgroundHover = Color(0x4D083344) // rgba(8, 51, 68, 0.3)
val ComponentBackgroundAccent = Color(0x33052E16) // rgba(5, 46, 22, 0.2)
