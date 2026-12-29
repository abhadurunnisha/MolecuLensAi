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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.RecommendedCompound
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple

/**
 * Screen 25 — Recommended Compounds
 */
@Composable
fun RecommendedCompoundsScreen(
    recommendations: List<RecommendedCompound>,
    isDemoData: Boolean,
    onSelectCompound: (Compound) -> Unit,
    onViewAllCatalog: () -> Unit,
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
            title = "Recommended Compounds",
            subtitle = "AI-suggested candidates & analogs",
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
                Spacer(modifier = Modifier.height(8.dp))
            }

            items(recommendations, key = { it.compound.id }) { rec ->
                val (actBg, actFg) = riskColors(rec.activityStatus)
                val (toxBg, toxFg) = riskColors(rec.toxicityStatus)

                SurfaceCard(
                    onClick = { onSelectCompound(rec.compound) },
                    containerColor = CardLightGrey,
                    contentPadding = 16.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "#${rec.priorityRank}  ${rec.compound.name}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "CID ${rec.compound.cid} • ${rec.compound.formula}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        StatusPill(
                            text = "${(rec.similarityScore * 100).toInt()}% sim",
                            backgroundColor = AccentMint,
                            contentColor = PrimaryPurple
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(rec.rationale, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        StatusPill(text = rec.activityStatus, backgroundColor = actBg, contentColor = actFg)
                        StatusPill(text = "Tox: ${rec.toxicityStatus}", backgroundColor = toxBg, contentColor = toxFg)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                PrimaryActionButton(
                    text = "View All Compounds in Catalog",
                    onClick = onViewAllCatalog
                )
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}
