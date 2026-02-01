package com.example.expensemanager.ui.screen.analytics

import android.content.Intent
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.expensemanager.ui.component.MonthlyPieChart
import com.example.expensemanager.ui.screen.home.MonthlySummaryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(
    onBack: () -> Unit,
    viewModel: MonthlySummaryViewModel = hiltViewModel()
) {

    val summary by viewModel.summary.collectAsState()
    val month by viewModel.currentMonth.collectAsState()
    val context = LocalContext.current

    /* ---- CSV SHARE (UNCHANGED) ---- */
    LaunchedEffect(Unit) {
        viewModel.shareFile.collect { file ->
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.provider",
                file
            )
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/csv"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(intent, "Share CSV"))
        }
    }

    /* ---- GRADIENT BACKGROUND ---- */
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
            MaterialTheme.colorScheme.background
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Analytics",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundGradient)
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(22.dp)
        ) {

            /* ---- MONTH PICKER CARD ---- */
            item {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.elevatedCardElevation(6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        TextButton(onClick = viewModel::previousMonth) {
                            Text("◀", style = MaterialTheme.typography.titleLarge)
                        }

                        AnimatedContent(
                            targetState = month,
                            transitionSpec = {
                                slideInVertically { it } + fadeIn() togetherWith
                                        slideOutVertically { -it } + fadeOut()
                            },
                            label = "MonthAnim"
                        ) { m ->
                            Text(
                                text = m,
                                style = MaterialTheme.typography.headlineSmall
                            )
                        }

                        TextButton(onClick = viewModel::nextMonth) {
                            Text("▶", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }
            }

            /* ---- PIE CHART ---- */
            item {
                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(8.dp),
                    elevation = CardDefaults.elevatedCardElevation(6.dp)
                ) {
                    MonthlyPieChart(
                        income = summary.totalIncome,
                        expense = summary.totalExpense,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(300.dp)
                            .padding(12.dp)
                    )
                }
            }

            /* ---- SUMMARY CARDS ---- */
            item {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {

                    SummaryGlassCard(
                        title = "Total Income",
                        amount = summary.totalIncome,
                        color = MaterialTheme.colorScheme.primary
                    )

                    SummaryGlassCard(
                        title = "Total Expense",
                        amount = summary.totalExpense,
                        color = MaterialTheme.colorScheme.error
                    )

                    SummaryGlassCard(
                        title = "Balance",
                        amount = summary.balance,
                        color = MaterialTheme.colorScheme.tertiary,
                        big = true
                    )
                }
            }

            /* ---- EXPORT BUTTON ---- */
            item {
                Button(
                    onClick = viewModel::exportMonthlyCsv,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = MaterialTheme.shapes.large
                ) {
                    Icon(Icons.Default.Download, null)
                    Spacer(Modifier.width(10.dp))
                    Text(
                        "Export CSV",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

/* ---------- PREMIUM SUMMARY CARD ---------- */

@Composable
private fun SummaryGlassCard(
    title: String,
    amount: Double,
    color: androidx.compose.ui.graphics.Color,
    big: Boolean = false
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.12f)
        ),
        elevation = CardDefaults.elevatedCardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = "₹ $amount",
                style = if (big)
                    MaterialTheme.typography.headlineMedium
                else
                    MaterialTheme.typography.titleLarge
            )
        }
    }
}
