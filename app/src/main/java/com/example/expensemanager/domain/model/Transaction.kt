package com.example.expensemanager.domain.model

import java.util.Date

data class Transaction(
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val type: String,
    val categoryId: Int,
    val date: Date
)
