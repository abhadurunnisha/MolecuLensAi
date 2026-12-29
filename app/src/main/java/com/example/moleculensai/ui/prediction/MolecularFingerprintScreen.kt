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
import androidx.compose.material.icons.rounded.Fingerprint
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.FingerprintBitGrid
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.FingerprintData
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender

/**
 * Screen 15 — Molecular Fingerprint
 */
@Composable
fun MolecularFingerprintScreen(
    fingerprint: FingerprintData,
    onContinueToActivity: () -> Unit,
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
            title = "Molecular Fingerprint",
            subtitle = fingerprint.compoundName,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            DemoModeBanner(isDemoMode = fingerprint.isDemoData)
            Spacer(modifier = Modifier.height(16.dp))

            SurfaceCard(containerColor = SecondaryLavender.copy(alpha = 0.6f), borderColor = null) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.Fingerprint, null, tint = PrimaryPurple)
                    Column {
                        Text(fingerprint.algorithm, style = MaterialTheme.typography.titleLarge)
                        Text("Circular radius = ${fingerprint.radius} atom hops", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricStatTile(
                    label = "BIT LENGTH",
                    value = "${fingerprint.bitLength}",
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "ACTIVE BITS",
                    value = "${fingerprint.activeBits}",
                    badgeColor = AccentMint,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "DENSITY",
                    value = String.format("%.2f%%", fingerprint.density * 100),
                    badgeColor = SecondaryLavender,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Encoded Bit Vector Preview (first 96 positions)", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            FingerprintBitGrid(bits = fingerprint.previewBits)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Purple squares indicate active substructure bits (1); grey squares represent inactive positions (0).",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Detected Molecular Features", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                fingerprint.keyFeatures.forEachIndexed { idx, feature ->
                    SurfaceCard(containerColor = CardLightGrey, contentPadding = 12.dp) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(feature, style = MaterialTheme.typography.bodyLarge)
                            StatusPill(text = "Feature #${idx + 1}")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            PrimaryActionButton(
                text = "View Activity Prediction",
                icon = Icons.AutoMirrored.Rounded.ArrowForward,
                onClick = onContinueToActivity
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
