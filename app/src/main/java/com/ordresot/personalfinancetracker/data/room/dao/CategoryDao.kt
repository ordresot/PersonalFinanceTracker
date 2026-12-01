package com.ordresot.personalfinancetracker.data.room.dao

import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.OnConflictStrategy
import androidx.room3.Query
import androidx.room3.Update
import com.ordresot.personalfinancetracker.data.room.entity.CategoryEntity

interface CategoryDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun addCategory(category: CategoryEntity)

    @Query("SELECT * FROM categories")
    suspend fun getCategories() : List<CategoryEntity>

    @Query("SELECT * FROM categories WHERE type == \"INCOME\"")
    suspend fun getIncomeCategories() : List<CategoryEntity>

    @Query("SELECT * FROM categories WHERE type == \"EXPENSE\"")
    suspend fun getExpenseCategories() : List<CategoryEntity>

    @Update(onConflict = OnConflictStrategy.ABORT)
    suspend fun updateCategory(category: CategoryEntity)

    @Delete
    suspend fun deleteCategory(category: CategoryEntity)
}