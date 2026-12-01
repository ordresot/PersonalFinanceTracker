package com.ordresot.personalfinancetracker.domain.model

enum class AccountType(val type: String){
    WALLET("WALLET"),
    DEBIT_CARD("DEBIT_CARD"),
    CREDIT_CARD("CREDIT_CARD"),
    SAVINGS("SAVINGS"),
    E_WALLET("E_WALLET")
}