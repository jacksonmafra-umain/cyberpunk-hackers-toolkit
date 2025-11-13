package com.umain.cyberpunk.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.umain.cyberpunk.ui.effects.neonGlow
import com.umain.cyberpunk.ui.theme.AccentText
import com.umain.cyberpunk.ui.theme.CourierPrime
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.PrimaryText

/**
 * A composable that displays text with a configurable neon glow effect.
 *
 * @param text The text to be displayed.
 * @param modifier The modifier to be applied to the component.
 * @param color The color of both the text and the glow.
 * @param style The text style to be applied.
 * @param glowRadius The radius of the glow effect.
 */
@Composable
fun NeonGlowText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.Unspecified,
    style: TextStyle = TextStyle.Default,
    glowRadius: Dp = 8.dp
) {
    Text(
        text = text,
        modifier = modifier.neonGlow(
            color = color,
            radius = glowRadius
        ),
        style = style,
        color = color,
        fontFamily = CourierPrime
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun NeonGlowTextPreview() {
    CyberpunkTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Example 1: Standard glow with primary color
            NeonGlowText(
                text = "SYSTEM ONLINE",
                style = MaterialTheme.typography.headlineSmall,
                color = PrimaryText,
                glowRadius = 10.dp
            )

            // Example 2: A more intense, larger glow
            NeonGlowText(
                text = "CONNECTION SECURE",
                style = MaterialTheme.typography.headlineSmall,
                color = AccentText,
                glowRadius = 20.dp
            )

            // Example 3: A subtle glow on smaller text
            NeonGlowText(
                text = "Waiting for input...",
                style = MaterialTheme.typography.bodyLarge,
                color = PrimaryText,
                glowRadius = 6.dp
            )
        }
    }
}