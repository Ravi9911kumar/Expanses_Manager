package com.example.expensemanager.data.repository

import com.example.expensemanager.data.local.dao.CategoryDao
import com.example.expensemanager.data.local.entity.CategoryEntity
import com.example.expensemanager.data.local.entity.TransactionType
import com.example.expensemanager.domain.model.Category
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepository @Inject constructor(
    private val dao: CategoryDao
) {

    fun getCategories(): Flow<List<Category>> =
        dao.getAllCategories().map { list ->
            list.map { it.toDomain() }
        }

    suspend fun addCategory(name: String) {
        val category = CategoryEntity(
            id = 0, // auto-generate by Room
            name = name,
            type = TransactionType.EXPENSE.toString(), // ✅ ENUM, not String
            icon = "default",
            colorHex = "#FF9800"
        )
        dao.insertCategory(category) // ✅ correct variable
    }
}

/* ---------- Mapper ---------- */

private fun CategoryEntity.toDomain(): Category {
    return Category(
        id = id,
        name = name,
        type = type,
        icon = icon,
        colorHex = colorHex
    )
}
