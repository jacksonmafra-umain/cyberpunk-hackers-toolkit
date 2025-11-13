package com.umain.cyberpunk.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.HapticFeedbackConstantsCompat
import com.umain.cyberpunk.ui.theme.Background
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.PrimaryText
import com.umain.cyberpunk.ui.theme.SecondaryText
import kotlinx.coroutines.delay
import kotlin.random.Random

private class GraphicsLayer(
    var block: (DrawScope.() -> Unit)? = null,
) {
    fun record(block: DrawScope.() -> Unit) {
        this.block = block
    }

    fun draw(scope: DrawScope) {
        block?.let { scope.it() }
    }
}

@Composable
private fun rememberGraphicsLayer() = remember { GraphicsLayer() }

/**
 * It draws semi-transparent black lines ON TOP of the content.
 * The Multiply blend mode darkens the pixels underneath, creating a perfect scanline effect.
 */
private fun DrawScope.drawScanlineOverlay() {
    val lineHeight = 2.dp.toPx()
    val lineSpacing = 2.dp.toPx()
    val totalHeight = lineHeight + lineSpacing
    var y = 0f
    while (y < size.height) {
        drawRect(
            color = Color.Black,
            topLeft = Offset(0f, y),
            size = size.copy(height = lineHeight),
            alpha = 0.3f,
            blendMode = BlendMode.Multiply, // This darkens the content underneath
        )
        y += totalHeight
    }
}

@Composable
fun CRTBox(
    modifier: Modifier = Modifier,
    flickerDelay: Int = 32,
    content: @Composable () -> Unit,
) {
    var shake by remember { mutableStateOf(Offset.Zero) }
    val graphicsLayer = rememberGraphicsLayer()

    LaunchedEffect(flickerDelay) {
        while (flickerDelay > 0) {
            shake =
                Offset(
                    Random.nextInt(-1, 2) * Random.nextFloat(),
                    Random.nextInt(-1, 2) * Random.nextFloat(),
                )
            delay(flickerDelay.toLong())
        }
    }

    Box(
        modifier =
            modifier
                .graphicsLayer {
                    translationX = shake.x
                    translationY = shake.y
                }.drawWithContent {
                    drawContent()
                    drawScanlineOverlay()
                },
    ) {
        content()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun CRTBoxPreview() {
    CyberpunkTheme {
        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .background(Background)
                    .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            CRTBox {
                Text(
                    text = "Umain",
                    style = MaterialTheme.typography.displayMedium,
                    color = PrimaryText,
                )
            }

            CRTBox(
                modifier =
                    Modifier
                        .fillMaxWidth()
                       .padding(vertical = 4.dp, horizontal = 16.dp),
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center,
                ) {
                    ChaosGlitchText(
                        text = "shape, ship, and scale",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SecondaryText,
                        autoAnimate = true,
                        autoAnimateDelay = 2000L,
                        glitchColors = listOf(Color.Red, Color.Yellow, Color.Magenta),
                    )
                }
            }
        }
    }
}
