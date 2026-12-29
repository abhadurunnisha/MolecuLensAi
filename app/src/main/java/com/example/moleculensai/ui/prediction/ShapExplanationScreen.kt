package com.example.moleculensai.ui.prediction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.ShapDivergingBarChart
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.ShapFeature
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.SuccessGreen

/**
 * Screen 20 — SHAP Explanation
 */
@Composable
fun ShapExplanationScreen(
    compoundName: String,
    features: List<ShapFeature>,
    isDemoData: Boolean,
    onAskAiAssistant: () -> Unit,
    onGenerateReport: () -> Unit,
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
            title = "SHAP Explanation",
            subtitle = "Feature importance for $compoundName",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.55f), borderColor = null) {
                Text("Explainable AI Summary", style = MaterialTheme.typography.titleMedium.copy(color = PrimaryPurple))
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "SHAP (SHapley Additive exPlanations) quantifies how each molecular substructure or descriptor shifted the prediction relative to the dataset baseline.",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(SuccessGreen))
                        Text("Positive contribution", style = MaterialTheme.typography.bodySmall)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(ErrorRose))
                        Text("Negative contribution", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                Text("Feature Impact Chart", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(14.dp))
                ShapDivergingBarChart(features = features)
            }

            Spacer(modifier = Modifier.height(22.dp))

            PrimaryActionButton(
                text = "Ask AI Assistant About SHAP",
                icon = Icons.Rounded.ChatBubbleOutline,
                onClick = onAskAiAssistant
            )
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryActionButton(
                text = "Include in PDF Research Report",
                icon = Icons.Rounded.Description,
                onClick = onGenerateReport
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
