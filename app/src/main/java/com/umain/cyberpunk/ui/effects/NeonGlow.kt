package com.umain.cyberpunk.ui.effects

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A modern, idiomatic Jetpack Compose modifier to apply a "neon glow" effect
 * around the content of a Composable.
 *
 * This is achieved by using the `graphicsLayer`'s shadow properties. By setting a
 * `shadowElevation` and providing the same color for both `ambientShadowColor` and
 * `spotShadowColor`, we can simulate a uniform glow emanating from the content's pixels.
 *
 * @param color The color of the glow.
 * @param radius The radius of the glow effect, controlled by shadow elevation.
 */
fun Modifier.neonGlow(
    color: Color,
    radius: Dp = 8.dp
): Modifier = this.graphicsLayer {
    // The shadowElevation is what creates the blur effect.
    // The radius of the blur is proportional to the elevation.
    shadowElevation = radius.toPx()

    // We set both ambient and spot shadow colors to our glow color.
    // This ensures the glow is uniform and doesn't have a directional "light source" feel.
    ambientShadowColor = color
    spotShadowColor = color

    // This ensures the shadow is cast from the content's alpha channel.
    clip = false
}