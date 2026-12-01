package com.ordresot.personalfinancetracker.data.room.dao

import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.ordresot.personalfinancetracker.data.room.entity.PaymentMethodEntity

interface PaymentMethodDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addPaymentMethod(paymentMethod: PaymentMethodEntity)

    @Query("SELECT * FROM payment_methods")
    suspend fun getPaymentMethods() : List<PaymentMethodEntity>

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun updatePaymentMethod(paymentMethod: PaymentMethodEntity)

    @Delete
    suspend fun deletePaymentMethod(paymentMethod: PaymentMethodEntity)
}