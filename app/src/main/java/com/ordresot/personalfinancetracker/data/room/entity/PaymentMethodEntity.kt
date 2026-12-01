package com.ordresot.personalfinancetracker.data.room.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(
    tableName = "payment_methods"
)
data class PaymentMethodEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    @ColumnInfo val name: String,
    @ColumnInfo val icon: String,
    @ColumnInfo(name = "is_default") val isDefault: Boolean,
)