package com.ordresot.personalfinancetracker.domain.model

data class AppSettings(
    val name: String,
    val defaultCurrency: Currency,
    val isOnboardingCompleted: Boolean,
)
