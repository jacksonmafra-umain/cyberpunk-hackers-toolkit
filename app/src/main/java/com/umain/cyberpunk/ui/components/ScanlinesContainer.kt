package com.umain.cyberpunk.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.umain.cyberpunk.ui.effects.scanlines
import com.umain.cyberpunk.ui.theme.Background
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.PrimaryText
import com.umain.cyberpunk.ui.theme.SecondaryText

/**
 * A container that applies an animated scanline effect to its background.
 * Any content placed inside will appear overlaid with the scanlines.
 *
 * @param modifier The modifier to be applied to the container.
 * @param scanlineColor The color of the scanlines.
 * @param lineHeight The height of each scanline in pixels.
 * @param lineSpacing The spacing between each scanline in pixels.
 * @param content The content to be displayed inside the container.
 */
@Composable
fun ScanlinesContainer(
    modifier: Modifier = Modifier,
    scanlineColor: Color = Color.White.copy(alpha = 0.05f),
    lineHeight: Float = 2f,
    lineSpacing: Float = 4f,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier.scanlines(
            color = scanlineColor,
            lineHeight = lineHeight,
            lineSpacing = lineSpacing
        ),
        content = content
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF111111)
@Composable
private fun ScanlinesContainerPreview() {
    CyberpunkTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Example 1: Default scanlines effect
            ScanlinesContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Background)
            ) {
                Text(
                    text = "Default Scanlines",
                    color = PrimaryText,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            // Example 2: Customized scanlines with a different color and density
            ScanlinesContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Background),
                scanlineColor = SecondaryText.copy(alpha = 0.1f),
                lineHeight = 1f,
                lineSpacing = 2f
            ) {
                Text(
                    text = "Customized Scanlines",
                    color = SecondaryText,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}