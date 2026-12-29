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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SelectableDropdownField
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.TargetProtein
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 13 — Target Selection
 */
@Composable
fun TargetSelectionScreen(
    selectedCompound: Compound,
    selectedTarget: TargetProtein,
    onTargetConfirmed: (TargetProtein) -> Unit,
    onBack: () -> Unit
) {
    var disease by remember { mutableStateOf(selectedTarget.disease) }
    val matchingTargets = remember(disease) {
        SampleCatalog.targets.filter { it.disease == disease }.ifEmpty { SampleCatalog.targets }
    }
    var currentTarget by remember(disease) {
        mutableStateOf(matchingTargets.firstOrNull { it.id == selectedTarget.id } ?: matchingTargets.first())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "Target Selection",
            subtitle = "Compound: ${selectedCompound.name}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Text(
                text = "Select Disease & Protein Target",
                style = MaterialTheme.typography.headlineSmall
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Choose the biological target so the Random Forest, XGBoost, and SHAP pipeline evaluates relevant binding descriptors.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(22.dp))

            SelectableDropdownField(
                label = "Disease / Condition",
                selectedValue = disease,
                options = SampleCatalog.diseases,
                onOptionSelected = { newDisease ->
                    disease = newDisease
                }
            )

            Spacer(modifier = Modifier.height(18.dp))

            SelectableDropdownField(
                label = "Target Protein",
                selectedValue = currentTarget.proteinName,
                options = matchingTargets.map { it.proteinName },
                onOptionSelected = { chosenName ->
                    currentTarget = matchingTargets.first { it.proteinName == chosenName }
                }
            )

            Spacer(modifier = Modifier.height(22.dp))

            // Target Information Card
            SurfaceCard(
                containerColor = SecondaryLavender.copy(alpha = 0.55f),
                borderColor = PrimaryPurple.copy(alpha = 0.25f),
                contentPadding = 18.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.Biotech, null, tint = PrimaryPurple)
                        Text("Target Information", style = MaterialTheme.typography.titleMedium)
                    }
                    StatusPill(text = currentTarget.geneSymbol, backgroundColor = AccentMint, contentColor = PrimaryPurple)
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(currentTarget.proteinName, style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(6.dp))
                Text(currentTarget.description, style = MaterialTheme.typography.bodyMedium)

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MetricStatTile(
                        label = "UNIPROT",
                        value = currentTarget.uniprotId,
                        badgeColor = BackgroundWhite,
                        modifier = Modifier.weight(1f)
                    )
                    MetricStatTile(
                        label = "PDB ID",
                        value = currentTarget.pdbId,
                        badgeColor = BackgroundWhite,
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                SurfaceCard(containerColor = CardLightGrey, contentPadding = 12.dp) {
                    Text("Key Active-Site Residues", style = MaterialTheme.typography.labelSmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(currentTarget.activeSiteResidues, style = MaterialTheme.typography.bodyMedium.copy(color = PrimaryPurple))
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            PrimaryActionButton(
                text = "Continue to Analysis Input",
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = { onTargetConfirmed(currentTarget) }
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
