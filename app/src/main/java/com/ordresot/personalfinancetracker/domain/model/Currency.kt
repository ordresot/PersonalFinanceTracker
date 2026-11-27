package com.ordresot.personalfinancetracker.domain.model

data class Currency(
    val id: Int,
    val code: String,
    val name: String,
    val symbol: String,
    val fractionDigits: Int
)