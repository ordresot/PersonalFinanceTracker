package com.ordresot.personalfinancetracker.core.di

import com.ordresot.personalfinancetracker.presentation.main.MainActivityViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel { MainActivityViewModel() }
}