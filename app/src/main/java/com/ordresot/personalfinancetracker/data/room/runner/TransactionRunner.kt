package com.ordresot.personalfinancetracker.data.room.runner

import androidx.room3.TransactionScope

interface TransactionRunner {
    suspend fun <R> read(block: suspend (TransactionScope<R>) -> R) : R
    suspend fun <R> write(block: suspend (TransactionScope<R>) -> R) : R
}