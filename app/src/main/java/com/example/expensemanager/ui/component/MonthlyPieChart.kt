package com.example.expensemanager.ui.component

import android.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

@Composable
fun MonthlyPieChart(
    income: Double,
    expense: Double,
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            PieChart(context).apply {
                description.isEnabled = false
                isDrawHoleEnabled = true
                setEntryLabelColor(Color.BLACK)
                legend.isEnabled = true
            }
        },
        update = { pieChart ->

            val entries = mutableListOf<PieEntry>()

            if (income > 0) {
                entries.add(PieEntry(income.toFloat(), "Income"))
            }

            if (expense > 0) {
                entries.add(PieEntry(expense.toFloat(), "Expense"))
            }

            val dataSet = PieDataSet(entries, "").apply {
                colors = listOf(
                    Color.parseColor("#4CAF50"), // Green
                    Color.parseColor("#F44336")  // Red
                )
                valueTextSize = 14f
                valueTextColor = Color.WHITE
            }

            pieChart.data = PieData(dataSet)
            pieChart.invalidate()
        }
    )
}
