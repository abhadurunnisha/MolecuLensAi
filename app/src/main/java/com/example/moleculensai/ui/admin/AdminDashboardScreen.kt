package com.example.moleculensai.ui.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ModelTraining
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AdminAnalyticsChart
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.AdminStats
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.SuccessGreen

/**
 * Screen 28 — Admin Dashboard
 */
@Composable
fun AdminDashboardScreen(
    stats: AdminStats,
    onManageModels: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "Admin Dashboard",
            subtitle = "Platform metrics & analytics",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = stats.isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricStatTile(
                    label = "TOTAL RESEARCHERS",
                    value = "${stats.totalResearchers}",
                    badgeColor = SecondaryLavender,
                    valueColor = PrimaryPurple,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "TOTAL COMPOUNDS",
                    value = "${stats.totalCompounds}",
                    badgeColor = AccentMint,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricStatTile(
                    label = "TOTAL PREDICTIONS",
                    value = "${stats.totalPredictions}",
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "SYSTEM UPTIME",
                    value = stats.systemUptime,
                    badgeColor = CardLightGrey,
                    valueColor = SuccessGreen,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                Text("Weekly Prediction Activity", style = MaterialTheme.typography.titleMedium)
                Text("Relative daily inference throughput (demo)", style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(14.dp))
                AdminAnalyticsChart(values = stats.dailyPredictionsTrend)
            }

            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.55f), borderColor = null) {
                Text("Registered ML Models", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "${stats.activeModelsCount} models configured (Random Forest & XGBoost pipelines for activity & toxicity).",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            PrimaryActionButton(
                text = "Open Model Management",
                icon = Icons.Rounded.ModelTraining,
                onClick = onManageModels
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
