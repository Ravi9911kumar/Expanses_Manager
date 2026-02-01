package com.example.expensemanager.domain.model

data class Category(
    val id: Int = 0,
    val name: String,
    val type: String,
    val icon: String,
    val colorHex: String
)
