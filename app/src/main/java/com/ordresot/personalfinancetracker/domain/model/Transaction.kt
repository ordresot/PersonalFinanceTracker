package com.ordresot.personalfinancetracker.domain.model

data class Transaction(
    val id: Int,
    val type: TransactionType,
    val category: Category,
    val amount: Long,
    val date: Long,
    val comment: String?,
    val createdAt: Long
)