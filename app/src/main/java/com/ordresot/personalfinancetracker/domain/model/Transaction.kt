package com.ordresot.personalfinancetracker.domain.model

data class Transaction(
    val id: Int,
    val category: Category,
    val amount: Long,
    val comment: String?,
    val createdAt: Long
)