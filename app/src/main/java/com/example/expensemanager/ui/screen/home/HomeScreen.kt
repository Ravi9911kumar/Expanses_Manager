package com.example.expensemanager.ui.screen.home

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun HomeScreen(
    onAddClick: () -> Unit,
    onCategoryClick: () -> Unit,
    onTransactionClick: (Long) -> Unit,
    onAnalyticsClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
    summaryViewModel: MonthlySummaryViewModel = hiltViewModel()
) {

    val transactions by viewModel.transactions.collectAsState()
    val summary by summaryViewModel.summary.collectAsState()
    val selectedMonth by summaryViewModel.currentMonth.collectAsState()

    var screenVisible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { screenVisible = true }

    /* ---------- PREMIUM BACKGROUND ---------- */
    val background = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            MaterialTheme.colorScheme.background,
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
        )
    )

    Scaffold(
        topBar = {

            TopAppBar(
                title = {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "Expense Manager",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 10.dp),

                        )
                        Text(
                            text = "Smart money tracking",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 17.sp, fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 7.dp)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onAnalyticsClick) {
                        Icon(Icons.Default.PieChart, contentDescription = null,
                            modifier = Modifier.size(33.dp))
                    }
                    IconButton(onClick = onCategoryClick) {
                        Icon(Icons.Default.Category, contentDescription = null,
                            modifier = Modifier.size(33.dp))
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = null,
                    modifier = Modifier.size(33.dp))
            }
        }
    ) { padding ->

        AnimatedVisibility(
            visible = screenVisible,
            enter = fadeIn(tween(600)) + slideInVertically { it / 3 }
        ) {

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(background)
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {

                /* ---------- DASHBOARD ---------- */
                item {
                    Text(
                        text = "Dashboard",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top  = 10.dp)
                    )
                }

                /* ---------- MONTH PICKER ---------- */
                item {
                    ElevatedCard(
                        shape = RoundedCornerShape(20.dp),
                        elevation = CardDefaults.elevatedCardElevation(8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            TextButton(onClick = summaryViewModel::previousMonth) {
                                Text("◀", style = MaterialTheme.typography.headlineSmall)
                            }

                            AnimatedContent(
                                targetState = selectedMonth,
                                transitionSpec = {
                                    slideInVertically { it } + fadeIn() togetherWith
                                            slideOutVertically { -it } + fadeOut()
                                },
                                label = "Month"
                            ) {
                                Text(
                                    text = it,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }

                            TextButton(onClick = summaryViewModel::nextMonth) {
                                Text("▶", style = MaterialTheme.typography.headlineSmall)
                            }
                        }
                    }
                }

                /* ---------- SUMMARY ---------- */
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        SummaryCardUI(
                            title = "Income",
                            amount = summary.totalIncome,
                            color = Color(0xFF2E7D32),
                            modifier = Modifier.weight(1f)
                        )
                        SummaryCardUI(
                            title = "Expense",
                            amount = summary.totalExpense,
                            color = Color(0xFFC62828),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                item {
                    SummaryCardUI(
                        title = "Balance",
                        amount = summary.balance,
                        color = Color(0xFF1565C0),
                        modifier = Modifier.fillMaxWidth(),
                        prominent = true
                    )
                }

                /* ---------- TRANSACTIONS ---------- */
                item {
                    Text(
                        text = "Recent Transactions",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                if (transactions.isEmpty()) {
                    item {
                        Text(
                            text = "No transactions yet ✨",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(32.dp)
                        )
                    }
                } else {
                    items(transactions, key = { it.id }) { tx ->
                        AnimatedVisibility(
                            visible = true,
                            enter = fadeIn() + slideInVertically { it / 2 }
                        ) {
                            ElevatedCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onTransactionClick(tx.id.toLong()) },
                                shape = RoundedCornerShape(18.dp),
                                elevation = CardDefaults.elevatedCardElevation(4.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = tx.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontSize = 20.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        text = "₹${tx.amount}  •  ${tx.categoryName}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 18.sp,
                                        fontFamily = FontFamily.SansSerif
                                    )
                                }
                            }
                        }
                    }
                }

                item { Spacer(Modifier.height(90.dp)) }
            }
        }
    }
}

/* ---------- PREMIUM SUMMARY CARD ---------- */

@Composable
private fun SummaryCardUI(
    title: String,
    amount: Double,
    modifier: Modifier,
    color: Color,
    prominent: Boolean = false
) {
    ElevatedCard(
        modifier = modifier.shadow(6.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = color.copy(alpha = 0.15f)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = color,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "₹ $amount",
                style = if (prominent)
                    MaterialTheme.typography.headlineLarge
                else
                    MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
