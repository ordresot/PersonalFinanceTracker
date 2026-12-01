package com.ordresot.personalfinancetracker.data.room

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.ordresot.personalfinancetracker.data.room.dao.CategoryDao
import com.ordresot.personalfinancetracker.data.room.dao.CurrencyDao
import com.ordresot.personalfinancetracker.data.room.dao.PaymentMethodDao
import com.ordresot.personalfinancetracker.data.room.dao.TransactionDao
import com.ordresot.personalfinancetracker.data.room.entity.CategoryEntity
import com.ordresot.personalfinancetracker.data.room.entity.CurrencyEntity
import com.ordresot.personalfinancetracker.data.room.entity.PaymentMethodEntity
import com.ordresot.personalfinancetracker.data.room.entity.TransactionEntity

@Database(
    entities = [
        TransactionEntity::class,
        CategoryEntity::class,
        PaymentMethodEntity::class,
        CurrencyEntity::class,
    ],
    version = 1
)
abstract class FinanceDatabase : RoomDatabase() {

    companion object {
        const val name = "FinanceDatabase"
    }

    abstract fun transactionDao() : TransactionDao
    abstract fun categoryDao() : CategoryDao
    abstract fun paymentMethodDao() : PaymentMethodDao
    abstract fun currencyDao() : CurrencyDao
}