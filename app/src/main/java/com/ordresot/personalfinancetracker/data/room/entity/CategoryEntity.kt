package com.ordresot.personalfinancetracker.data.room.entity

import androidx.room3.ColumnInfo
import androidx.room3.Embedded
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.ordresot.personalfinancetracker.domain.model.CategoryType

@Entity(
    tableName = "categories"
)
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo val name: String,
    @Embedded val type: CategoryType,
    @ColumnInfo val icon: String,
    @ColumnInfo(name = "is_default") val isDefault: Boolean,
)