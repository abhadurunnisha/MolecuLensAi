package com.example.moleculensai.ui.compound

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CompareArrows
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
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.SimilarCompound
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 23 — Molecular Similarity
 */
@Composable
fun MolecularSimilarityScreen(
    referenceCompound: Compound,
    similarCompounds: List<SimilarCompound>,
    isDemoData: Boolean,
    onCompareCompound: (Compound) -> Unit,
    onViewMoreRecommendations: () -> Unit,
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
            title = "Molecular Similarity",
            subtitle = "Tanimoto coefficient vs ${referenceCompound.name}",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DemoModeBanner(isDemoMode = isDemoData)
                Spacer(modifier = Modifier.height(12.dp))
                SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.7f), borderColor = null) {
                    Text("REFERENCE COMPOUND", style = MaterialTheme.typography.labelSmall.copy(color = PrimaryPurple))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(referenceCompound.name, style = MaterialTheme.typography.headlineSmall)
                    Text(
                        "CID ${referenceCompound.cid} • ${referenceCompound.formula} • MW ${String.format("%.1f", referenceCompound.molecularWeight)} Da",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text("Similar Analogs", style = MaterialTheme.typography.titleMedium)
            }

            items(similarCompounds, key = { it.compound.id }) { item ->
                SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.compound.name, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "CID ${item.compound.cid} • ${item.sharedSubstructures} shared motifs",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        StatusPill(
                            text = "${(item.tanimotoSimilarity * 100).toInt()}% match",
                            backgroundColor = AccentMint,
                            contentColor = PrimaryPurple
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    ConfidenceProgressBar(
                        label = "Tanimoto Similarity",
                        confidence = item.tanimotoSimilarity,
                        color = PrimaryPurple
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    SecondaryActionButton(
                        text = "Compare with ${referenceCompound.name}",
                        icon = Icons.Rounded.CompareArrows,
                        onClick = { onCompareCompound(item.compound) }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                PrimaryActionButton(
                    text = "View More Recommended Compounds",
                    onClick = onViewMoreRecommendations
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
