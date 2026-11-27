package com.ordresot.personalfinancetracker.domain.model

data class Category(
    val id: Int,
    val name: String,
    val type: CategoryType,
    val icon: String,
    val isDefault: Boolean,
)