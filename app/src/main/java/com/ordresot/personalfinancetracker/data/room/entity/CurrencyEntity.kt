package com.ordresot.personalfinancetracker.data.room.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "currencies"
)
data class CurrencyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo val code: String,
    @ColumnInfo val name: String,
    @ColumnInfo val symbol: String,
    @ColumnInfo(name = "fraction_digits") val fractionDigits: Int,
)
