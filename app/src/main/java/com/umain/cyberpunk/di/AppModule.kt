package com.umain.cyberpunk.di

import com.umain.cyberpunk.data.ToolRepository
import com.umain.cyberpunk.ui.screens.toolkit.ToolkitViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule =
    module {
        single { ToolRepository() }
        viewModel { ToolkitViewModel(get()) }
    }
