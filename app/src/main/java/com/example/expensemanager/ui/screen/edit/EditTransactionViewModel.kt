package com.example.expensemanager.ui.screen.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensemanager.data.repository.TransactionRepository
import com.example.expensemanager.domain.model.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditTransactionViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditTransactionUiState())
    val uiState: StateFlow<EditTransactionUiState> = _uiState

    private var currentTransaction: Transaction? = null

    fun setTransaction(transaction: Transaction) {
        currentTransaction = transaction
        _uiState.value = EditTransactionUiState(
            title = transaction.title,
            amount = transaction.amount.toString(),
            isIncome = transaction.type == "INCOME"
        )
    }

    fun loadTransaction(id: Long) {
        viewModelScope.launch {
            repository.getTransactionById(id)?.let { tx ->
                currentTransaction = tx
                _uiState.value = EditTransactionUiState(
                    title = tx.title,
                    amount = tx.amount.toString(),
                    isIncome = tx.type == "INCOME"
                )
            }
        }
    }


    fun onTitleChange(value: String) {
        _uiState.value = _uiState.value.copy(title = value)
    }

    fun onAmountChange(value: String) {
        _uiState.value = _uiState.value.copy(amount = value)
    }

    fun onTypeChange(value: Boolean) {
        _uiState.value = _uiState.value.copy(isIncome = value)
    }

    fun updateTransaction() {
        val tx = currentTransaction ?: return

        viewModelScope.launch {
            repository.addTransaction(
                tx.copy(
                    title = _uiState.value.title,
                    amount = _uiState.value.amount.toDoubleOrNull() ?: 0.0,
                    type = if (_uiState.value.isIncome) "INCOME" else "EXPENSE"
                )
            )
        }
    }

    fun deleteTransaction() {
        val tx = currentTransaction ?: return
        viewModelScope.launch {
            repository.deleteTransaction(tx)
        }
    }
}
