package com.example.expensemanager.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.expensemanager.data.local.converter.TransactionTypeConverter
import com.example.expensemanager.data.local.dao.CategoryDao
import com.example.expensemanager.data.local.dao.TransactionDao
import com.example.expensemanager.data.local.entity.CategoryEntity
import com.example.expensemanager.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class, CategoryEntity::class],
    version = 1
)
@TypeConverters(TransactionTypeConverter::class)
abstract class ExpenseDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao
}
