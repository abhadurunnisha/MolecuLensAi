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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.ConfidenceProgressBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.ModelMetrics
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 29 — Model Management
 */
@Composable
fun ModelManagementScreen(
    models: List<ModelMetrics>,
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
            title = "Model Management",
            subtitle = "Random Forest & XGBoost registry",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DemoModeBanner(isDemoMode = models.any { it.isDemoData })
                Spacer(modifier = Modifier.height(6.dp))
            }

            items(models, key = { it.id }) { model ->
                SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(model.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "${model.framework} • ${model.version} • Updated ${model.lastUpdated}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        StatusPill(
                            text = model.status,
                            backgroundColor = SecondaryLavender,
                            contentColor = PrimaryPurple
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Dataset: ${model.trainingDataset}", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(12.dp))

                    ConfidenceProgressBar("Accuracy", model.accuracy, PrimaryPurple)
                    Spacer(modifier = Modifier.height(8.dp))
                    ConfidenceProgressBar("Precision", model.precision, AccentMintStrong)
                    Spacer(modifier = Modifier.height(8.dp))
                    ConfidenceProgressBar("Recall", model.recall, PrimaryPurple.copy(alpha = 0.78f))
                    Spacer(modifier = Modifier.height(8.dp))
                    ConfidenceProgressBar("F1-Score", model.f1Score, AccentMintStrong)

                    Spacer(modifier = Modifier.height(8.dp))
                    StatusPill(
                        text = "F1: ${String.format("%.2f", model.f1Score)}",
                        backgroundColor = AccentMint,
                        contentColor = PrimaryPurple
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}
