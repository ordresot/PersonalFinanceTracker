package com.ordresot.personalfinancetracker.data.room.runner

import androidx.room3.TransactionScope
import androidx.room3.withReadTransaction
import androidx.room3.withWriteTransaction
import com.ordresot.personalfinancetracker.data.room.FinanceDatabase

class TransactionRunnerImpl(
    private val db: FinanceDatabase
) : TransactionRunner {
    override suspend fun <R> read(block: suspend (TransactionScope<R>) -> R): R {
        return db.withReadTransaction(block)
    }

    override suspend fun <R> write(block: suspend (TransactionScope<R>) -> R): R {
        return db.withWriteTransaction(block)
    }
}