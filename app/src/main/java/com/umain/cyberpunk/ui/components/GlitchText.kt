package com.umain.cyberpunk.ui.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.umain.cyberpunk.ui.theme.AccentText
import com.umain.cyberpunk.ui.theme.CourierPrime
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.PrimaryText
import com.umain.cyberpunk.ui.theme.SecondaryText
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun GlitchText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TextStyle.Default,
    color: Color = Color.Unspecified
) {
    var displayText by remember { mutableStateOf(text) }
    val chars = "!@#$%^&*()_+-=[]{}|;:,.<>?/~`"

    LaunchedEffect(text) {
        while (true) {
            if (Random.nextFloat() > 0.95f) {
                val textArray = text.toCharArray()
                val glitchIndex = Random.nextInt(textArray.size)
                textArray[glitchIndex] = chars.random()
                displayText = String(textArray)

                delay(50)
                displayText = text
            }
            delay(200)
        }
    }

    Text(
        text = displayText,
        modifier = modifier,
        style = style,
        color = color,
        fontFamily = CourierPrime
    )
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun GlitchTextPreview() {
    // It's best practice to wrap previews in your app's theme
    // to ensure fonts, colors, and styles are applied correctly.
    CyberpunkTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Example 1: A large title with the primary color
            GlitchText(
                text = "KALI::TOOLKIT",
                style = MaterialTheme.typography.displaySmall,
                color = PrimaryText
            )

            // Example 2: A smaller status message with the accent color
            GlitchText(
                text = "ACCESS GRANTED",
                style = MaterialTheme.typography.bodyLarge,
                color = AccentText
            )

            // Example 3: A different message with the secondary color
            GlitchText(
                text = "root@kali:~#",
                style = MaterialTheme.typography.bodyLarge,
                color = SecondaryText
            )
        }
    }
}