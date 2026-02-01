package com.example.expensemanager.data.repository

import com.example.expensemanager.data.local.dao.TransactionDao
import com.example.expensemanager.data.local.entity.TransactionEntity
import com.example.expensemanager.data.local.entity.TransactionType
import com.example.expensemanager.domain.model.Transaction
import com.example.expensemanager.domain.model.Category
import com.example.expensemanager.domain.model.CategoryExpense
import com.example.expensemanager.domain.model.MonthlySummary
import com.example.expensemanager.domain.model.TransactionWithCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val dao: TransactionDao
) {

    /* ---------------- EXISTING (DO NOT BREAK) ---------------- */

    fun getTransactions(): Flow<List<Transaction>> =
        dao.getAllTransactions().map { list ->
            list.map { it.toDomain() }
        }

    suspend fun addTransaction(transaction: Transaction) {
        dao.insertTransaction(transaction.toEntity())
    }

    suspend fun deleteTransaction(transaction: Transaction) {
        dao.deleteTransaction(transaction.toEntity())
    }

    suspend fun getTransactionById(id: Long): Transaction? {
        return dao.getTransactionById(id)?.toDomain()
    }

    suspend fun getCategoryWiseExpense(month: String): List<CategoryExpense> {
        return dao.getCategoryWiseExpense(month)
    }




    fun getMonthlySummary(yearMonth: String): Flow<MonthlySummary> {
        return dao.getTransactionsByMonth(yearMonth).map { list ->

            val income = list
                .filter { it.type == TransactionType.INCOME }
                .sumOf { it.amount }

            val expense = list
                .filter { it.type == TransactionType.EXPENSE }
                .sumOf { it.amount }

            MonthlySummary(
                totalIncome = income,
                totalExpense = expense,
                balance = income - expense
            )
        }
    }


    /* ---------------- NEW (FOR HOME SCREEN) ---------------- */

    fun getTransactionsWithCategory(
        categoriesFlow: Flow<List<Category>>
    ): Flow<List<TransactionWithCategory>> {

        return combine(
            dao.getAllTransactions(),
            categoriesFlow
        ) { transactions, categories ->

            transactions.map { tx ->
                val categoryName = categories
                    .firstOrNull { it.id == tx.categoryId }
                    ?.name ?: "Unknown"

                TransactionWithCategory(
                    id = tx.id,
                    title = tx.title,
                    amount = tx.amount,
                    type = tx.type.name,
                    categoryName = categoryName,
                    date = tx.date
                )
            }
        }
    }
}

/* ---------- MAPPERS (UNCHANGED & SAFE) ---------- */

private fun TransactionEntity.toDomain(): Transaction {
    return Transaction(
        id = id,
        title = title,
        amount = amount,
        type = type.name,          // ENUM → STRING
        categoryId = categoryId,
        date = date
    )
}

private fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        title = title,
        amount = amount,
        type = TransactionType.valueOf(type), // STRING → ENUM
        categoryId = categoryId,
        date = date
    )
}
