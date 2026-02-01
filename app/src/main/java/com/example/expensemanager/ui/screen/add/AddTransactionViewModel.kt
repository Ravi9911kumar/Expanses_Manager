package com.example.expensemanager.ui.screen.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensemanager.domain.model.Category
import com.example.expensemanager.domain.model.Transaction
import com.example.expensemanager.domain.usecase.AddTransactionUseCase
import com.example.expensemanager.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class AddTransactionViewModel @Inject constructor(
    private val addTransactionUseCase: AddTransactionUseCase,
    getCategoriesUseCase: GetCategoriesUseCase
) : ViewModel() {

    // ✅ Categories from DB
    val categories: StateFlow<List<Category>> =
        getCategoriesUseCase()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun saveTransaction(
        title: String,
        amount: Double,
        type: String,
        categoryId: Int
    ) {
        viewModelScope.launch {
            addTransactionUseCase(
                Transaction(
                    id = 0,
                    title = title,
                    amount = amount,
                    type = type,
                    categoryId = categoryId,
                    date = Date()
                )
            )
        }
    }
}
