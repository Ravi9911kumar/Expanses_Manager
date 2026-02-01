package com.example.expensemanager.domain.usecase

import com.example.expensemanager.data.repository.TransactionRepository
import com.example.expensemanager.domain.model.MonthlySummary
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetMonthlySummaryUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(yearMonth: String): Flow<MonthlySummary> {
        return repository.getMonthlySummary(yearMonth)
    }
}
