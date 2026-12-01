package com.ordresot.personalfinancetracker.core.di

import androidx.room3.Room
import com.ordresot.personalfinancetracker.data.room.FinanceDatabase
import com.ordresot.personalfinancetracker.data.room.runner.TransactionRunner
import com.ordresot.personalfinancetracker.data.room.runner.TransactionRunnerImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val roomModule = module {
    single { Room.databaseBuilder(androidContext(), FinanceDatabase::class.java, FinanceDatabase.name).createFromAsset("database/finance.db").build() }

    single<TransactionRunner> { TransactionRunnerImpl(get()) }

    single { get<FinanceDatabase>().transactionDao() }
    single { get<FinanceDatabase>().categoryDao() }
    single { get<FinanceDatabase>().paymentMethodDao() }
    single { get<FinanceDatabase>().currencyDao() }
}