package com.umain.cyberpunk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.umain.cyberpunk.ui.screens.toolkit.ToolkitScreen
import com.umain.cyberpunk.ui.theme.CyberpunkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyberpunkTheme {
                ToolkitScreen()
            }
        }
    }
}