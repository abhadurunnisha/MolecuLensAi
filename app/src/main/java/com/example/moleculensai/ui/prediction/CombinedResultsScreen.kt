package com.example.moleculensai.ui.prediction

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
import androidx.compose.material.icons.rounded.AutoGraph
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.model.CombinedAnalysisResult
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 18 — Combined Results
 */
@Composable
fun CombinedResultsScreen(
    result: CombinedAnalysisResult,
    onViewShapExplanation: () -> Unit,
    onView3D: () -> Unit,
    onOpenReport: () -> Unit,
    onOpenSimilarity: () -> Unit,
    onBack: () -> Unit
) {
    val (actBg, actFg) = riskColors(result.activity.finalPrediction)
    val (toxBg, toxFg) = riskColors(result.toxicity.classification)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "Combined Results",
            subtitle = "Analysis ID: ${result.analysisId}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = result.isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(
                containerColor = SecondaryLavender.copy(alpha = 0.65f),
                borderColor = PrimaryPurple.copy(alpha = 0.25f),
                contentPadding = 18.dp
            ) {
                StatusPill(text = result.recommendationTag)
                Spacer(modifier = Modifier.height(10.dp))
                Text(result.compound.name, style = MaterialTheme.typography.headlineMedium)
                Text(
                    text = "Target: ${result.target.proteinName} (${result.target.geneSymbol})",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = actBg,
                    borderColor = actFg.copy(alpha = 0.3f),
                    contentPadding = 14.dp
                ) {
                    Text("DRUG ACTIVITY", style = MaterialTheme.typography.labelSmall.copy(color = actFg))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(result.activity.finalPrediction, style = MaterialTheme.typography.titleMedium.copy(color = actFg))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "${(result.activity.ensembleConfidence * 100).toInt()}% confidence",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = toxBg,
                    borderColor = toxFg.copy(alpha = 0.3f),
                    contentPadding = 14.dp
                ) {
                    Text("TOXICITY RISK", style = MaterialTheme.typography.labelSmall.copy(color = toxFg))
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(result.toxicity.classification, style = MaterialTheme.typography.titleMedium.copy(color = toxFg))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "${(result.toxicity.confidenceScore * 100).toInt()}% confidence",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                Text("Overall Assessment", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(6.dp))
                Text(result.overallAssessment, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(modifier = Modifier.height(22.dp))

            PrimaryActionButton(
                text = "View Explanation (SHAP)",
                icon = Icons.Rounded.AutoGraph,
                onClick = onViewShapExplanation
            )
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryActionButton(
                text = "Open Interactive 3D View",
                icon = Icons.Rounded.ViewInAr,
                onClick = onView3D
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SecondaryActionButton(
                    text = "Similarity",
                    onClick = onOpenSimilarity,
                    modifier = Modifier.weight(1f)
                )
                SecondaryActionButton(
                    text = "PDF Report",
                    icon = Icons.Rounded.Description,
                    onClick = onOpenReport,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
