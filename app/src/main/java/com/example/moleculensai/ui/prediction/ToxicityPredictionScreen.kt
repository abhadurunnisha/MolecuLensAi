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
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.ConfidenceProgressBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.model.ToxicityPrediction
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple

/**
 * Screen 17 — Toxicity Prediction
 */
@Composable
fun ToxicityPredictionScreen(
    compoundName: String,
    toxicity: ToxicityPrediction,
    onViewCombinedResults: () -> Unit,
    onBack: () -> Unit
) {
    val (bgColor, fgColor) = riskColors(toxicity.classification)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "Toxicity Prediction",
            subtitle = compoundName,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = toxicity.isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(
                containerColor = bgColor,
                borderColor = fgColor.copy(alpha = 0.35f),
                contentPadding = 18.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Shield, null, tint = fgColor)
                    Column {
                        Text("TOXICITY CLASSIFICATION", style = MaterialTheme.typography.labelSmall.copy(color = fgColor))
                        Text(toxicity.classification, style = MaterialTheme.typography.headlineMedium.copy(color = fgColor))
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                ConfidenceProgressBar(
                    label = "Composite Risk Score",
                    confidence = toxicity.riskScore,
                    color = fgColor
                )
                Spacer(modifier = Modifier.height(10.dp))
                ConfidenceProgressBar(
                    label = "Model Confidence",
                    confidence = toxicity.confidenceScore,
                    color = PrimaryPurple
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Endpoint Risk Assessment", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(12.dp))

            val endpoints = listOf(
                Triple("hERG Cardiotoxicity", "Potassium channel inhibition screen", toxicity.hergRisk),
                Triple("Hepatotoxicity (DILI)", "Liver injury liability estimate", toxicity.hepatotoxicityRisk),
                Triple("Mutagenicity (Ames)", "Genotoxicity structural alert screen", toxicity.mutagenicityRisk)
            )
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                endpoints.forEach { (title, desc, risk) ->
                    val (pillBg, pillFg) = riskColors(risk)
                    SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(title, style = MaterialTheme.typography.titleSmall)
                                Text(desc, style = MaterialTheme.typography.bodySmall)
                            }
                            StatusPill(text = risk, backgroundColor = pillBg, contentColor = pillFg)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("Safety Summary", style = MaterialTheme.typography.labelMedium.copy(color = PrimaryPurple))
                Spacer(modifier = Modifier.height(4.dp))
                Text(toxicity.summary, style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(26.dp))
            PrimaryActionButton(
                text = "View Combined Results",
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = onViewCombinedResults
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
