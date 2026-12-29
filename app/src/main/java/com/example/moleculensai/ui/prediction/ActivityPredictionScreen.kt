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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.ConfidenceProgressBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.model.ActivityPrediction
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 16 — Activity Prediction
 */
@Composable
fun ActivityPredictionScreen(
    compoundName: String,
    targetName: String,
    activity: ActivityPrediction,
    onViewToxicity: () -> Unit,
    onBack: () -> Unit
) {
    val (finalBg, finalFg) = riskColors(activity.finalPrediction)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "Activity Prediction",
            subtitle = "$compoundName vs $targetName",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = activity.isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            // Final ensemble card
            SurfaceCard(
                containerColor = finalBg,
                borderColor = finalFg.copy(alpha = 0.35f),
                contentPadding = 18.dp
            ) {
                Text("FINAL ENSEMBLE PREDICTION", style = MaterialTheme.typography.labelSmall.copy(color = finalFg))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = activity.finalPrediction,
                    style = MaterialTheme.typography.headlineMedium.copy(color = finalFg)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricStatTile(
                        label = "CONFIDENCE",
                        value = "${(activity.ensembleConfidence * 100).toInt()}%",
                        badgeColor = BackgroundWhite,
                        modifier = Modifier.weight(1f)
                    )
                    MetricStatTile(
                        label = "EST. pIC50",
                        value = activity.estimatedPic50,
                        badgeColor = BackgroundWhite,
                        modifier = Modifier.weight(1.4f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Individual Model Outputs", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(12.dp))

            // Random Forest card
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Random Forest Classifier", style = MaterialTheme.typography.titleMedium)
                    StatusPill(
                        text = activity.randomForestLabel,
                        backgroundColor = SecondaryLavender,
                        contentColor = PrimaryPurple
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                ConfidenceProgressBar(
                    label = "Model Confidence",
                    confidence = activity.randomForestConfidence,
                    color = PrimaryPurple
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // XGBoost card
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("XGBoost Gradient Boosting", style = MaterialTheme.typography.titleMedium)
                    StatusPill(
                        text = activity.xgBoostLabel,
                        backgroundColor = AccentMint,
                        contentColor = AccentMintStrong
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                ConfidenceProgressBar(
                    label = "Model Confidence",
                    confidence = activity.xgBoostConfidence,
                    color = AccentMintStrong
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.4f), borderColor = null) {
                Text("Methodology Note", style = MaterialTheme.typography.labelMedium.copy(color = PrimaryPurple))
                Spacer(modifier = Modifier.height(4.dp))
                Text(activity.notes, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(26.dp))

            PrimaryActionButton(
                text = "Proceed to Toxicity Prediction",
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = onViewToxicity
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
