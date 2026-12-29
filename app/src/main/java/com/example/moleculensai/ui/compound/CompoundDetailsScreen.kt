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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.Structure2DPreview
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.Compound
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary

/**
 * Screen 12 — Compound Details
 */
@Composable
fun CompoundDetailsScreen(
    compound: Compound,
    onAnalyseCompound: () -> Unit,
    onOpen3DView: () -> Unit,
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
            title = compound.name,
            subtitle = "CID ${compound.cid} • ${compound.sourceDatabase}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Structure2DPreview(
                smiles = compound.smiles,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = compound.name, style = MaterialTheme.typography.headlineMedium)
                StatusPill(text = compound.sourceDatabase)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = compound.category, style = MaterialTheme.typography.titleSmall.copy(color = PrimaryPurple))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = compound.description, style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricStatTile(
                    label = "PUBCHEM CID",
                    value = compound.cid,
                    badgeColor = SecondaryLavender,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "FORMULA",
                    value = compound.formula,
                    badgeColor = AccentMint,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "MOL. WEIGHT",
                    value = "${String.format("%.1f", compound.molecularWeight)}",
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricStatTile(
                    label = "LOGP",
                    value = String.format("%.2f", compound.logP),
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "H-DONORS",
                    value = "${compound.hBondDonors}",
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "H-ACCEPTORS",
                    value = "${compound.hBondAcceptors}",
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("SMILES Notation", style = MaterialTheme.typography.labelMedium.copy(color = PrimaryPurple))
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = compound.smiles,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = TextPrimary,
                        fontFamily = FontFamily.Monospace
                    )
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            PrimaryActionButton(
                text = "Analyse This Compound",
                icon = Icons.Rounded.Science,
                onClick = onAnalyseCompound
            )

            Spacer(modifier = Modifier.height(12.dp))

            SecondaryActionButton(
                text = "Inspect 3D Structure",
                icon = Icons.Rounded.ViewInAr,
                onClick = onOpen3DView
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
