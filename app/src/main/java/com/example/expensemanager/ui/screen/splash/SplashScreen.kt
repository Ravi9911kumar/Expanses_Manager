package com.example.expensemanager.ui.screen.splash

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun SplashScreen(
    onGoHome: () -> Unit,
    onGoAuth: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {

    var visible by remember { mutableStateOf(false) }
    var quoteIndex by remember { mutableStateOf(0) }

    val quotes = listOf(
        "Track money, control life",
        "Small savings today",
        "A rupee saved is a rupee earned",
        "Your money deserves attention"
    )

    /* ---------- Background Gradient ---------- */
    val background = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.9f),
            MaterialTheme.colorScheme.primaryContainer
        )
    )

    LaunchedEffect(Unit) {
        visible = true

        // Quote animation
        repeat(3) {
            delay(700)
            quoteIndex = (quoteIndex + 1) % quotes.size
        }

        delay(1200)

        if (viewModel.isUserSetup) {
            onGoHome()
        } else {
            onGoAuth()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background),
        contentAlignment = Alignment.Center
    ) {

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(900)) + scaleIn(
                initialScale = 0.85f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy
                )
            )
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.padding(24.dp)
            ) {

                /* ---------- APP NAME ---------- */
                Text(
                    text = "Expense Manager",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontSize = 35.sp
                )

                /* ---------- TAGLINE ---------- */
                Text(
                    text = "Track • Save • Analyze",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(24.dp))

                /* ---------- QUOTE (Animated) ---------- */
                AnimatedContent(
                    targetState = quotes[quoteIndex],
                    transitionSpec = {
                        fadeIn(tween(500)) togetherWith fadeOut(tween(500))
                    },
                    label = "Quote"
                ) { quote ->
                    Text(
                        text = "“$quote”",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                        fontSize = 25.sp
                    )
                }
            }
        }
    }
}
