package com.example.expensemanager.domain.model

import java.util.Date

data class TransactionWithCategory(
    val id: Int,
    val title: String,
    val amount: Double,
    val type: String,
    val categoryName: String,
    val date: Date
)
