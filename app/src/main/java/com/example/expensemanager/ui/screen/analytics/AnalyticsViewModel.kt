package com.example.expensemanager.ui.screen.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensemanager.data.repository.TransactionRepository
import com.example.expensemanager.domain.model.CategoryExpense
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _categoryExpense = MutableStateFlow<List<CategoryExpense>>(emptyList())
    val categoryExpense = _categoryExpense.asStateFlow()

    fun loadCategoryExpense(month: String) {
        viewModelScope.launch {
            _categoryExpense.value = repository.getCategoryWiseExpense(month)
        }
    }
}
