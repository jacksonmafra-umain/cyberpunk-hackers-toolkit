package com.umain.cyberpunk.ui.screens.toolkit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.umain.cyberpunk.data.ToolRepository
import com.umain.cyberpunk.data.ToolSectionModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.delay

data class ToolkitUiState(
    val toolSections: List<ToolSectionModel> = emptyList(),
    val currentTime: String = "",
    val isLoading: Boolean = true
)

class ToolkitViewModel(private val toolRepository: ToolRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(ToolkitUiState())
    val uiState: StateFlow<ToolkitUiState> = _uiState.asStateFlow()

    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")

    init {
        loadTools()
        startClock()
    }

    private fun loadTools() {
        viewModelScope.launch {
            toolRepository.getToolSections().collect { tools ->
                _uiState.value = _uiState.value.copy(toolSections = tools, isLoading = false)
            }
        }
    }

    private fun startClock() {
        viewModelScope.launch {
            while (true) {
                _uiState.value = _uiState.value.copy(
                    currentTime = LocalTime.now().format(timeFormatter)
                )
                delay(1000)
            }
        }
    }
}