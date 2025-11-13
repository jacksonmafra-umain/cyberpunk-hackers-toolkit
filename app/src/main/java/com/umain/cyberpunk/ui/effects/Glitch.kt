package com.umain.cyberpunk.ui.effects

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.translate
import kotlin.random.Random

fun Modifier.glitch(glitchIntensity: Float = 3f): Modifier =
    composed {
        var random by remember { mutableStateOf(Offset.Zero) }

        val transition = rememberInfiniteTransition(label = "glitchTransition")

        val glitchAmount by transition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec =
                infiniteRepeatable(
                    animation = tween(durationMillis = 2000, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart,
                ),
            label = "glitchAmount",
        )

        drawWithContent {
            // Main content layer
            drawContent()

            // Glitch effect logic
            if (glitchAmount > 0.95f) { // Trigger glitch effect for a short duration
                random =
                    Offset(
                        x = Random.nextFloat() * glitchIntensity * 2 - glitchIntensity,
                        y = Random.nextFloat() * glitchIntensity * 2 - glitchIntensity,
                    )

                // Layer 1 (Magenta)
                translate(left = random.x, top = random.y) {
                    clipRect(top = size.height * 0.6f, bottom = size.height) {
                        this@drawWithContent.drawContent()
                    }
                }

                // Layer 2 (Green)
                translate(left = -random.x, top = -random.y) {
                    clipRect(top = 0f, bottom = size.height * 0.45f) {
                        this@drawWithContent.drawContent()
                    }
                }
            }
        }
    }
