package com.ordresot.personalfinancetracker.data.room.dto

import androidx.room3.Relation
import com.ordresot.personalfinancetracker.domain.model.AccountType
import com.ordresot.personalfinancetracker.domain.model.Currency

data class AccountDto(
    val id: Long,

    val name: String,

    val type: AccountType,

    @Relation(parentColumns = ["currency_id"], entityColumns = ["id"])
    val currency: Currency,

    val balance: Long,

    val icon: String,
)