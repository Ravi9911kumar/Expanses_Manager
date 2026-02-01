package com.example.expensemanager.data.local.dao

import androidx.room.*
import com.example.expensemanager.data.local.entity.TransactionEntity
import com.example.expensemanager.domain.model.CategoryExpense
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(entity: TransactionEntity)

    @Delete
    suspend fun deleteTransaction(entity: TransactionEntity)

    @Query("SELECT * FROM transactions WHERE id = :id LIMIT 1")
    suspend fun getTransactionById(id: Long): TransactionEntity?


    @Query(
        """
    SELECT * FROM transactions 
    WHERE strftime('%Y-%m', date / 1000, 'unixepoch') = :yearMonth
    """
    )
    fun getTransactionsByMonth(yearMonth: String): Flow<List<TransactionEntity>>


    @Query("""
    SELECT c.name AS category,
           SUM(t.amount) AS total
    FROM transactions t
    INNER JOIN categories c
        ON t.categoryId = c.id
    WHERE t.type = 'EXPENSE'
      AND strftime('%Y-%m', t.date) = :month
    GROUP BY c.name
""")
    suspend fun getCategoryWiseExpense(month: String): List<CategoryExpense>



}
