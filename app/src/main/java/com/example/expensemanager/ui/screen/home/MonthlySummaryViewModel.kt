package com.example.expensemanager.ui.screen.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensemanager.domain.model.MonthlySummary
import com.example.expensemanager.domain.usecase.GetMonthlySummaryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.io.File
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import javax.inject.Inject

@HiltViewModel
class MonthlySummaryViewModel @Inject constructor(
    private val getMonthlySummaryUseCase: GetMonthlySummaryUseCase,
    application: Application
) : AndroidViewModel(application) {

    private val formatter = DateTimeFormatter.ofPattern("yyyy-MM")
    private val context = application.applicationContext

    private val _currentMonth = MutableStateFlow(YearMonth.now())

    private val _exportMessage = MutableSharedFlow<String>()
    val exportMessage = _exportMessage.asSharedFlow()

    private val _shareFile = MutableSharedFlow<File>()
    val shareFile = _shareFile.asSharedFlow()



    val currentMonth: StateFlow<String> =
        _currentMonth.map { it.format(formatter) }
            .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    val summary: StateFlow<MonthlySummary> =
        _currentMonth.flatMapLatest { month ->
            getMonthlySummaryUseCase(month.format(formatter))
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            MonthlySummary(0.0, 0.0, 0.0)
        )

    /* ================= CSV EXPORT ================= */

    fun exportMonthlyCsv() {
        viewModelScope.launch {
            val data = summary.value
            val month = currentMonth.value

            val csv = """
            Month,Income,Expense,Balance
            $month,${data.totalIncome},${data.totalExpense},${data.balance}
        """.trimIndent()

            val file = File(
                context.getExternalFilesDir(null),
                "expense_summary_$month.csv"
            )

            file.writeText(csv)

            _shareFile.emit(file)   // 🔥 trigger share
        }
    }



    fun previousMonth() {
        _currentMonth.value = _currentMonth.value.minusMonths(1)
    }

    fun nextMonth() {
        _currentMonth.value = _currentMonth.value.plusMonths(1)
    }
}
