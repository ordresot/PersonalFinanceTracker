package com.ordresot.personalfinancetracker.data.room.dao

import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.ordresot.personalfinancetracker.data.room.entity.TransactionEntity

interface TransactionDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addTransaction(transaction: TransactionEntity)

    @Query("SELECT * FROM transactions")
    suspend fun getAllTransactions() : List<TransactionEntity>

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun updateTransaction(transaction: TransactionEntity)

    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)
}