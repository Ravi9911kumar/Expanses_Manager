package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.repository.TransactionRepository
import com.example.expensemanager.domain.model.Transaction
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) {
        repository.addTransaction(transaction)
    }
}
