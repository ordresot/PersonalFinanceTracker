package com.ordresot.personalfinancetracker.data.room.dao

import androidx.room3.Dao
import androidx.room3.Query
import com.ordresot.personalfinancetracker.data.room.entity.CurrencyEntity

@Dao
interface CurrencyDao {
    @Query("SELECT * FROM currencies")
    suspend fun getCurrenciesList() : List<CurrencyEntity>
}