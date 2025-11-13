package com.umain.cyberpunk.ui.effects

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

fun Modifier.scanlines(
    color: Color = Color.White.copy(alpha = 0.05f),
    lineHeight: Float = 2f,
    lineSpacing: Float = 4f
): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "scanlinesTransition")
    val translateY by transition.animateFloat(
        initialValue = 0f,
        targetValue = lineHeight + lineSpacing,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 8000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ), label = "scanlinesTranslateY"
    )

    drawBehind {
        val totalHeight = lineHeight + lineSpacing
        var y = -totalHeight + translateY
        while (y < size.height) {
            drawLine(
                color = color,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = lineHeight
            )
            y += totalHeight
        }
    }
}