package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.repository.TransactionRepository
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke() = repository.getTransactions()
}
