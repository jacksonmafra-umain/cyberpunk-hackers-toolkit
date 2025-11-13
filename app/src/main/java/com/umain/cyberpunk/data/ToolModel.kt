package com.umain.cyberpunk.data

data class Tool(
    val name: String,
    val commands: List<String>,
)

data class ToolSectionModel(
    val letter: Char,
    val tools: List<Tool>,
)
