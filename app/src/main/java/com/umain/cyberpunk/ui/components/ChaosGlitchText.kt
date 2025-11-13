package com.umain.cyberpunk.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.toRect
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.layer.drawLayer
import androidx.compose.ui.graphics.rememberGraphicsLayer
import androidx.compose.ui.graphics.withSaveLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.umain.cyberpunk.ui.theme.AccentText
import com.umain.cyberpunk.ui.theme.CourierPrime
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.PrimaryText
import com.umain.cyberpunk.ui.theme.SecondaryText
import kotlinx.coroutines.delay
import kotlin.math.roundToInt
import kotlin.random.Random

private fun DrawScope.layer(block: DrawScope.() -> Unit) =
    drawIntoCanvas { canvas ->
        canvas.withSaveLayer(
            bounds = size.toRect(),
            paint = Paint(),
        ) { block() }
    }

/**
 * A modifier that applies a chaotic, slicing glitch effect to its content.
 * The animation is triggered whenever the `trigger` key changes.
 */
private fun Modifier.chaosGlitchEffect(
    trigger: Any?,
    glitchColors: List<Color>,
    slices: Int,
): Modifier = composed {
    val graphicsLayer = rememberGraphicsLayer()
    var step by remember { mutableStateOf(0) }

    // The animation runs whenever the trigger key is changed
    LaunchedEffect(trigger) {
        Animatable(10f)
            .animateTo(
                targetValue = 0f,
                animationSpec = tween(
                    durationMillis = 500,
                    easing = LinearEasing,
                )
            ) {
                // The 'step' value controls the intensity of the glitch
                step = this.value.roundToInt()
            }
    }

    drawWithContent {
        if (step == 0) {
            // When not glitching, draw the content normally
            drawContent()
            return@drawWithContent
        }

        // When glitching, record the content to a graphics layer to manipulate it
        graphicsLayer.record { this@drawWithContent.drawContent() }

        val intensity = step / 10f
        for (i in 0 until slices) {
            translate(
                left = if (Random.nextInt(5) < step)
                    Random.nextInt(-20, 21).toFloat() * intensity
                else
                    0f
            ) {
                scale(
                    scaleY = 1f,
                    scaleX = if (Random.nextInt(10) < step)
                        1f + (Random.nextFloat() * intensity)
                    else
                        1f
                ) {
                    // Apply the effect to one horizontal slice of the content
                    clipRect(
                        top = (i / slices.toFloat()) * size.height,
                        bottom = (((i + 1) / slices.toFloat()) * size.height) + 1f,
                    ) {
                        layer {
                            drawLayer(graphicsLayer)
                            // Randomly apply a color overlay to the slice
                            if (Random.nextInt(5, 30) < step) {
                                drawRect(
                                    color = glitchColors.random(),
                                    blendMode = BlendMode.SrcAtop
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * A Text composable that applies a chaotic glitch effect.
 * It can be triggered by tapping or automatically on a timer.
 *
 * @param text The text to be displayed.
 * @param modifier The modifier to be applied to the component.
 * @param style The text style to be applied.
 * @param color The base color of the text.
 * @param glitchColors The list of colors to use for the glitch artifacts.
 * @param slices The number of horizontal slices to use for the effect.
 * @param autoAnimate If true, the glitch effect will trigger automatically.
 * @param autoAnimateDelay The delay in milliseconds between automatic animations.
 */
@Composable
fun ChaosGlitchText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TextStyle.Default,
    color: Color = Color.Unspecified,
    glitchColors: List<Color> = listOf(PrimaryText, AccentText, SecondaryText),
    slices: Int = 20,
    autoAnimate: Boolean = false,
    autoAnimateDelay: Long = 3000L
) {
    // This state variable acts as the key to trigger the animation.
    var trigger by remember { mutableStateOf(0) }

    // If autoAnimate is true, this effect will run a loop to trigger the animation.
    if (autoAnimate) {
        LaunchedEffect(autoAnimate) {
            while (true) {
                delay(autoAnimateDelay)
                trigger++
            }
        }
    }

    Text(
        text = text,
        modifier = modifier
            .pointerInput(Unit) {
                detectTapGestures {
                    // Tapping always triggers the animation, even in auto mode.
                    trigger++
                }
            }
            .chaosGlitchEffect(
                trigger = trigger,
                glitchColors = glitchColors,
                slices = slices
            ),
        style = style,
        color = color,
        fontFamily = CourierPrime
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun ChaosGlitchTextPreview() {
    CyberpunkTheme {
        Column(
            modifier = Modifier.padding(32.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Tap to trigger glitch:",
                color = PrimaryText.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodyMedium
            )
            ChaosGlitchText(
                text = "MANUAL TRIGGER",
                style = MaterialTheme.typography.headlineMedium,
                color = PrimaryText
            )

            Text(
                text = "Automatic Glitch Effect (every 2s):",
                color = PrimaryText.copy(alpha = 0.7f),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 16.dp)
            )
            ChaosGlitchText(
                text = "SYSTEM UNSTABLE",
                style = MaterialTheme.typography.headlineMedium,
                color = SecondaryText,
                autoAnimate = true,
                autoAnimateDelay = 2000L
            )
        }
    }
}