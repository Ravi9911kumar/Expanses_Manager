package com.example.expensemanager.data.local.converter

import androidx.room.TypeConverter
import com.example.expensemanager.data.local.entity.TransactionType
import java.util.Date

class TransactionTypeConverter {

    @TypeConverter
    fun fromType(type: TransactionType): String = type.name

    @TypeConverter
    fun toType(value: String): TransactionType =
        TransactionType.valueOf(value)

    @TypeConverter
    fun fromDate(date: Date): Long = date.time

    @TypeConverter
    fun toDate(time: Long): Date = Date(time)
}

