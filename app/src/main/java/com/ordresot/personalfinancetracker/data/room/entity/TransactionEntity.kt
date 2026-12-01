package com.ordresot.personalfinancetracker.data.room.entity

import androidx.room3.ColumnInfo
import androidx.room3.Embedded
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import com.ordresot.personalfinancetracker.domain.model.TransactionType

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("category_id")
        ),
        ForeignKey(
            entity = PaymentMethodEntity::class,
            parentColumns = arrayOf("id"),
            childColumns = arrayOf("payment_method_id")
        )
    ]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    @ColumnInfo(name = "category_id") val categoryId: Long,
    @ColumnInfo(name = "payment_method_id") val paymentMethodId: Long,
    @ColumnInfo val amount: Long,
    @ColumnInfo val comment: String?,
    @ColumnInfo(name = "created_at") val createdAt: Long,
)
