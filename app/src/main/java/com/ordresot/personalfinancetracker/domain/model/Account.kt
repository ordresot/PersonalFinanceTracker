package com.ordresot.personalfinancetracker.domain.model

data class Account(
    val id: Long,
    val name: String,
    val type: AccountType,
    val currency: Currency,
    val balance: Long,
    val icon: String,
)