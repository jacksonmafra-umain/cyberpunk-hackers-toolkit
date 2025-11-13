package com.umain.cyberpunk.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.umain.cyberpunk.R

val CourierPrime =
    FontFamily(
        Font(R.font.courierprime_regular, FontWeight.Normal),
    )

val CyberpunkTypography =
    Typography(
        displayLarge =
            TextStyle(
                fontFamily = CourierPrime,
                fontWeight = FontWeight.Normal,
                fontSize = 57.sp,
                lineHeight = 64.sp,
                letterSpacing = (-0.25).sp,
            ),
        // Define other text styles as needed
        bodyLarge =
            TextStyle(
                fontFamily = CourierPrime,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp,
            ),
        labelSmall =
            TextStyle(
                fontFamily = CourierPrime,
                fontWeight = FontWeight.Normal,
                fontSize = 11.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.5.sp,
            ),
    )
