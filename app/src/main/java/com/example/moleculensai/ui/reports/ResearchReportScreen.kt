package com.example.moleculensai.ui.reports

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
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.PictureAsPdf
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.InteractiveMolecule3DCanvas
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.ShapDivergingBarChart
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.model.CombinedAnalysisResult
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.SuccessGreen
import com.example.moleculensai.ui.theme.SuccessGreenBg
import com.example.moleculensai.utils.PdfReportGenerator
import java.io.File

/**
 * Screen 26 — Research Report
 */
@Composable
fun ResearchReportScreen(
    result: CombinedAnalysisResult,
    generatedPdfFile: File?,
    reportMessage: String?,
    onGeneratePdf: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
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
            title = "Research Report",
            subtitle = "Report ID: ${result.analysisId}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            DemoModeBanner(isDemoMode = result.isDemoData)
            Spacer(modifier = Modifier.height(14.dp))

            // Compound header
            SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.65f), borderColor = null) {
                Text("COMPOUND & TARGET SUMMARY", style = MaterialTheme.typography.labelSmall.copy(color = PrimaryPurple))
                Spacer(modifier = Modifier.height(4.dp))
                Text(result.compound.name, style = MaterialTheme.typography.headlineSmall)
                Text(
                    "CID ${result.compound.cid} • ${result.compound.formula} • MW ${String.format("%.2f", result.compound.molecularWeight)} g/mol",
                    style = MaterialTheme.typography.bodySmall
                )
                Text("Target: ${result.target.proteinName}", style = MaterialTheme.typography.bodySmall)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3D molecular snapshot
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 12.dp) {
                Text("3D Molecular Snapshot", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(6.dp))
                InteractiveMolecule3DCanvas(
                    molecule = SampleCatalog.build3DMolecule(result.compound),
                    yawDegrees = 28f,
                    pitchDegrees = -16f,
                    zoom = 0.92f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Activity & Toxicity summary
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = actBg,
                    borderColor = null,
                    contentPadding = 12.dp
                ) {
                    Text("Activity", style = MaterialTheme.typography.labelSmall.copy(color = actFg))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(result.activity.finalPrediction, style = MaterialTheme.typography.titleSmall.copy(color = actFg))
                    Text("${(result.activity.ensembleConfidence * 100).toInt()}% conf.", style = MaterialTheme.typography.bodySmall)
                }
                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = toxBg,
                    borderColor = null,
                    contentPadding = 12.dp
                ) {
                    Text("Toxicity", style = MaterialTheme.typography.labelSmall.copy(color = toxFg))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(result.toxicity.classification, style = MaterialTheme.typography.titleSmall.copy(color = toxFg))
                    Text("${(result.toxicity.confidenceScore * 100).toInt()}% conf.", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // SHAP top features
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("Top SHAP Feature Contributions", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(10.dp))
                ShapDivergingBarChart(features = result.shapFeatures.take(4))
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Similar compounds
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("Similar Compounds", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(8.dp))
                result.similarCompounds.take(3).forEach { sim ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(sim.compound.name, style = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onBackground))
                        StatusPill(
                            text = "${(sim.tanimotoSimilarity * 100).toInt()}% similar",
                            backgroundColor = AccentMint,
                            contentColor = PrimaryPurple
                        )
                    }
                }
            }

            if (reportMessage != null) {
                Spacer(modifier = Modifier.height(12.dp))
                SurfaceCard(containerColor = SuccessGreenBg, borderColor = SuccessGreen.copy(alpha = 0.35f), contentPadding = 12.dp) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.CheckCircle, null, tint = SuccessGreen)
                        Text(reportMessage, style = MaterialTheme.typography.bodySmall.copy(color = SuccessGreen))
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            PrimaryActionButton(
                text = "Generate PDF Report",
                icon = Icons.Rounded.PictureAsPdf,
                onClick = onGeneratePdf
            )
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryActionButton(
                text = if (generatedPdfFile != null) "Download / Open PDF" else "Open Last Generated PDF",
                icon = Icons.Rounded.Download,
                onClick = {
                    if (generatedPdfFile != null && generatedPdfFile.exists()) {
                        PdfReportGenerator.shareOrOpenPdf(context, generatedPdfFile)
                    } else {
                        onGeneratePdf()
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
