package com.umain.cyberpunk.ui.screens.toolkit

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.updateTransition
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.HapticFeedbackConstantsCompat
import com.umain.cyberpunk.data.Tool
import com.umain.cyberpunk.data.ToolRepository
import com.umain.cyberpunk.data.ToolSectionModel
import com.umain.cyberpunk.ui.components.CRTBox
import com.umain.cyberpunk.ui.components.ChaosGlitchText
import com.umain.cyberpunk.ui.components.GlitchText
import com.umain.cyberpunk.ui.effects.glitch
import com.umain.cyberpunk.ui.effects.neonGlow
import com.umain.cyberpunk.ui.effects.scanlines
import com.umain.cyberpunk.ui.theme.AccentText
import com.umain.cyberpunk.ui.theme.Background
import com.umain.cyberpunk.ui.theme.BorderColor
import com.umain.cyberpunk.ui.theme.BorderColorAccent
import com.umain.cyberpunk.ui.theme.ComponentBackground
import com.umain.cyberpunk.ui.theme.ComponentBackgroundAccent
import com.umain.cyberpunk.ui.theme.CourierPrime
import com.umain.cyberpunk.ui.theme.CyberpunkTheme
import com.umain.cyberpunk.ui.theme.MutedText
import com.umain.cyberpunk.ui.theme.PrimaryText
import com.umain.cyberpunk.ui.theme.SecondaryText
import kotlinx.coroutines.delay
import org.koin.androidx.compose.koinViewModel

@Composable
fun ToolkitScreen(viewModel: ToolkitViewModel = koinViewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    val view = LocalView.current

    CyberpunkTheme {
        Surface(
            modifier =
                Modifier
                    .fillMaxSize()
                    .background(Background)
                    .scanlines(),
            color = Color.Transparent,
        ) {
            Column(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.systemBars),
            ) {
                Header(time = uiState.currentTime)

                CRTBox(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clickable {
                                view.performHapticFeedback(HapticFeedbackConstantsCompat.CLOCK_TICK)
                            }.padding(vertical = 12.dp, horizontal = 16.dp),
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = "Umain",
                            style = MaterialTheme.typography.displayMedium,
                            color = PrimaryText,
                            textAlign = TextAlign.Center,
                        )
                    }
                }

                CRTBox(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clickable {
                                view.performHapticFeedback(HapticFeedbackConstantsCompat.CLOCK_TICK)
                            }.padding(vertical = 4.dp, horizontal = 16.dp),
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

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(32.dp),
                ) {
                    items(uiState.toolSections, key = { it.letter }) { section ->
                        ToolSection(section = section)
                    }
                }
                Footer()
            }
        }
    }
}

@Composable
fun Header(time: String) {
    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(Background.copy(alpha = 0.9f))
                .border(BorderStroke(1.dp, BorderColor))
                .padding(12.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth(),
        ) {
            GlitchText(
                text = "KALI::TOOLKIT",
                color = PrimaryText,
                style = MaterialTheme.typography.bodyLarge.copy(letterSpacing = 2.sp),
            )
            Text(
                text = time,
                color = SecondaryText,
                style = MaterialTheme.typography.labelSmall,
            )
        }
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "● CONNECTED",
                color = AccentText,
                style = MaterialTheme.typography.labelSmall,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "[::|::|::|::]",
                color = PrimaryText,
                style = MaterialTheme.typography.labelSmall,
            )
        }
    }
}

@Composable
fun ToolSection(section: ToolSectionModel) {
    Column {
        AsciiHeader(letter = section.letter)
        Spacer(Modifier.height(16.dp))
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(start = 8.dp),
        ) {
            section.tools.forEach { tool ->
                ToolItem(tool = tool)
            }
        }
    }
}

@Composable
fun AsciiHeader(letter: Char) {
    Box(contentAlignment = Alignment.BottomStart) {
        Text(
            text = letter.toString(),
            style =
                TextStyle(
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Normal,
                    fontFamily = CourierPrime,
                    letterSpacing = (-4).sp,
                ),
            modifier =
                Modifier
                    .graphicsLayer(alpha = 0.99f) // For blend mode
                    .drawWithContent {
                        drawContent()
                        drawRect(
                            color = SecondaryText,
                            blendMode = BlendMode.SrcAtop,
                            alpha = 0.5f,
                        )
                        drawRect(
                            color = AccentText,
                            blendMode = BlendMode.SrcAtop,
                            alpha = 0.3f,
                        )
                    }.glitch(),
        )
        Spacer(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(PrimaryText, SecondaryText, Color.Transparent),
                        ),
                    ),
        )
    }
}

@Composable
fun ToolItem(tool: Tool) {
    var expanded by remember { mutableStateOf(false) }
    var isGlowing by remember { mutableStateOf(false) }
    val view = LocalView.current

    val transition = updateTransition(targetState = expanded, label = "toolItemTransition")
    val arrowRotation by transition.animateFloat(label = "arrowRotation") { state ->
        if (state) 90f else 0f
    }

    LaunchedEffect(isGlowing) {
        if (isGlowing) {
            delay(300)
            isGlowing = false
        }
    }

    Column {
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clickable
                    { view.performHapticFeedback(HapticFeedbackConstantsCompat.CONTEXT_CLICK) }
                    .border(1.dp, BorderColor, RoundedCornerShape(2.dp))
                    .background(ComponentBackground)
                    .clickable {
                        expanded = !expanded
                        isGlowing = true
                    }.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = PrimaryText,
                modifier = Modifier.graphicsLayer(rotationZ = arrowRotation),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = tool.name,
                color = PrimaryText,
                modifier =
                    Modifier
                        .weight(1f)
                        .then(
                            if (isGlowing) {
                                Modifier.neonGlow(PrimaryText, radius = 12.dp)
                            } else {
                                Modifier
                            },
                        ),
                style = MaterialTheme.typography.bodyLarge,
            )
            Text(
                text = if (expanded) "[OPEN]" else "[EXEC]",
                color = AccentText,
                style = MaterialTheme.typography.labelSmall,
            )
        }

        AnimatedVisibility(
            visible = expanded,
            enter = fadeIn(animationSpec = tween(150)) + slideInVertically(animationSpec = tween(300)) { -it / 2 },
        ) {
            Column(
                modifier =
                    Modifier
                        .padding(top = 8.dp, start = 24.dp, end = 8.dp)
                        .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                tool.commands.forEach { command ->
                    Text(
                        text = command,
                        color = AccentText,
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = CourierPrime,
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(2.dp))
                                .background(ComponentBackgroundAccent.copy(alpha = 0.5f))
                                .border(1.dp, BorderColorAccent, RoundedCornerShape(2.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun Footer() {
    var pulse by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(500)
            pulse = !pulse
        }
    }

    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(Background.copy(alpha = 0.9f))
                .border(BorderStroke(1.dp, BorderColor))
                .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "_ SYSTEM READY _",
            color = MutedText,
            style = MaterialTheme.typography.labelSmall,
            modifier =
                Modifier.graphicsLayer {
                    alpha = if (pulse) 1f else 0.5f
                },
        )
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
fun ToolkitScreenPreview() {
    val mockViewModel = ToolkitViewModel(ToolRepository())
    ToolkitScreen(viewModel = mockViewModel)
}
