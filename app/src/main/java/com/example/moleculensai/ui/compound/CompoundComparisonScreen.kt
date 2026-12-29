package com.example.moleculensai.ui.compound

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.Compound
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary

/**
 * Screen 24 — Compound Comparison
 */
@Composable
fun CompoundComparisonScreen(
    allCompounds: List<Compound>,
    selectedCompounds: List<Compound>,
    onToggleCompound: (Compound) -> Unit,
    onOpenRecommendations: () -> Unit,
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
            title = "Compound Comparison",
            subtitle = "Comparing ${selectedCompounds.size} selected compounds",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            DemoModeBanner(isDemoMode = true)
            Spacer(modifier = Modifier.height(14.dp))

            Text("Select Compounds (2 or more)", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                allCompounds.take(8).forEach { compound ->
                    val selected = selectedCompounds.any { it.id == compound.id }
                    FilterChip(
                        selected = selected,
                        onClick = { onToggleCompound(compound) },
                        label = {
                            Text(
                                text = compound.name,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (selected) Color.White else TextPrimary
                                )
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryPurple,
                            containerColor = CardLightGrey
                        ),
                        border = null
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("Side-by-Side Comparison Table", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(12.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                ) {
                    // Header row
                    Row(
                        modifier = Modifier
                            .background(SecondaryLavender)
                            .padding(vertical = 10.dp, horizontal = 8.dp)
                    ) {
                        TableCell("Property", 120, isHeader = true)
                        selectedCompounds.forEach { cmp ->
                            TableCell(cmp.name, 118, isHeader = true)
                        }
                    }

                    ComparisonRow("PubChem CID", selectedCompounds.map { it.cid })
                    ComparisonRow("Formula", selectedCompounds.map { it.formula })
                    ComparisonRow("Mol. Weight", selectedCompounds.map { "${String.format("%.1f", it.molecularWeight)} Da" })
                    ComparisonRow("LogP", selectedCompounds.map { String.format("%.2f", it.logP) })
                    ComparisonRow("TPSA", selectedCompounds.map { "${String.format("%.1f", it.tpsa)} A^2" })
                    ComparisonRow("H-Donors / Acc", selectedCompounds.map { "${it.hBondDonors} / ${it.hBondAcceptors}" })
                    ComparisonRow(
                        "Activity (demo)",
                        selectedCompounds.map { if (it.molecularWeight < 500) "Active" else "Moderate" }
                    )
                    ComparisonRow(
                        "Toxicity (demo)",
                        selectedCompounds.map { if (it.name.contains("Warfarin")) "Elevated" else if (it.molecularWeight > 400) "Moderate" else "Low" }
                    )
                    ComparisonRow(
                        "Database",
                        selectedCompounds.map { it.sourceDatabase }
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            PrimaryActionButton(
                text = "View AI-Recommended Analogs",
                onClick = onOpenRecommendations
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ComparisonRow(label: String, values: List<String>) {
    Row(modifier = Modifier.padding(vertical = 10.dp, horizontal = 8.dp)) {
        TableCell(label, 120, isHeader = false, bold = true)
        values.forEach { value ->
            TableCell(value, 118, isHeader = false)
        }
    }
    HorizontalDivider(color = BorderSubtle)
}

@Composable
private fun TableCell(
    text: String,
    widthDp: Int,
    isHeader: Boolean,
    bold: Boolean = false
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodySmall.copy(
            color = if (isHeader) PrimaryPurple else TextPrimary,
            fontWeight = if (isHeader || bold) FontWeight.Bold else FontWeight.Normal
        ),
        modifier = Modifier
            .width(widthDp.dp)
            .padding(end = 8.dp)
    )
}
