package com.example.moleculensai.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Recommend
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.MolecuLensBottomBar
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.riskColors
import com.example.moleculensai.model.AnalysisHistorySummary
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.PrimaryPurpleLight
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 09 — Home Dashboard
 */
@Composable
fun HomeDashboardScreen(
    userProfile: UserProfile,
    history: List<AnalysisHistorySummary>,
    isDemoMode: Boolean,
    onOpenMenu: () -> Unit,
    onAnalyseCompound: () -> Unit,
    onSearchCompounds: () -> Unit,
    onMyAnalysis: () -> Unit,
    onChatAssistant: () -> Unit,
    onReports: () -> Unit,
    on3DView: () -> Unit,
    onCompare: () -> Unit,
    onRecommended: () -> Unit,
    onHistoryItemClick: (AnalysisHistorySummary) -> Unit
) {
    val firstName = userProfile.fullName.substringBefore(" ").ifBlank { "Researcher" }

    Scaffold(
        containerColor = BackgroundWhite,
        bottomBar = {
            MolecuLensBottomBar(
                currentTab = "home",
                onNavigateHome = {},
                onNavigateAnalyse = onAnalyseCompound,
                onNavigateResults = onMyAnalysis,
                onNavigateAssistant = onChatAssistant,
                onNavigateReports = onReports
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Good morning,",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Dr. $firstName",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Text(
                        text = "${userProfile.researchField} • ${userProfile.designation}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                IconButton(
                    onClick = onOpenMenu,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SecondaryLavender)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Menu,
                        contentDescription = "Open navigation menu",
                        tint = PrimaryPurple
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            DemoModeBanner(isDemoMode = isDemoMode)
            Spacer(modifier = Modifier.height(16.dp))

            // Hero CTA card
            SurfaceCard(
                onClick = onSearchCompounds,
                containerColor = PrimaryPurple,
                borderColor = null,
                contentPadding = 0.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(PrimaryPurple, PrimaryPurpleLight)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            StatusPill(
                                text = "PUBCHEM & CHEMBL",
                                backgroundColor = Color.White.copy(alpha = 0.2f),
                                contentColor = Color.White
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Start Compound Analysis",
                                style = MaterialTheme.typography.titleLarge.copy(color = Color.White)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Search by name, CID or enter a SMILES string for activity, toxicity & SHAP insights.",
                                style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.85f))
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(AccentMint),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Search,
                                contentDescription = null,
                                tint = PrimaryPurple,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Core Workspace", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DashboardActionTile(
                    title = "Analyse\nCompound",
                    subtitle = "SMILES / File",
                    icon = Icons.Rounded.Science,
                    bg = SecondaryLavender,
                    iconTint = PrimaryPurple,
                    modifier = Modifier.weight(1f),
                    onClick = onAnalyseCompound
                )
                DashboardActionTile(
                    title = "My\nAnalysis",
                    subtitle = "${history.size} saved runs",
                    icon = Icons.Rounded.Analytics,
                    bg = AccentMint,
                    iconTint = AccentMintStrong,
                    modifier = Modifier.weight(1f),
                    onClick = onMyAnalysis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                DashboardActionTile(
                    title = "Chat\nAssistant",
                    subtitle = "Ask Explainable AI",
                    icon = Icons.Rounded.ChatBubbleOutline,
                    bg = CardLightGrey,
                    iconTint = PrimaryPurple,
                    modifier = Modifier.weight(1f),
                    onClick = onChatAssistant
                )
                DashboardActionTile(
                    title = "Research\nReports",
                    subtitle = "Export PDF",
                    icon = Icons.Rounded.Description,
                    bg = CardLightGrey,
                    iconTint = AccentMintStrong,
                    modifier = Modifier.weight(1f),
                    onClick = onReports
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Explore Tools", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CompactToolChip(
                    label = "3D View",
                    icon = Icons.Rounded.ViewInAr,
                    modifier = Modifier.weight(1f),
                    onClick = on3DView
                )
                CompactToolChip(
                    label = "Compare",
                    icon = Icons.Rounded.CompareArrows,
                    modifier = Modifier.weight(1f),
                    onClick = onCompare
                )
                CompactToolChip(
                    label = "Suggested",
                    icon = Icons.Rounded.Recommend,
                    modifier = Modifier.weight(1f),
                    onClick = onRecommended
                )
            }

            Spacer(modifier = Modifier.height(22.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent Analyses", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "${history.size} total",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Spacer(modifier = Modifier.height(10.dp))

            if (history.isEmpty()) {
                SurfaceCard(containerColor = CardLightGrey) {
                    Text("No saved analyses yet", style = MaterialTheme.typography.titleSmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Tap \"Start Compound Analysis\" to run your first prediction and store it in your local Room database.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    history.take(4).forEach { item ->
                        val (toxBg, toxFg) = riskColors(item.toxicityLabel)
                        SurfaceCard(
                            onClick = { onHistoryItemClick(item) },
                            containerColor = CardLightGrey,
                            contentPadding = 14.dp
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.compoundName, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        text = "CID ${item.cid} • ${item.targetProtein}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                StatusPill(
                                    text = item.toxicityLabel,
                                    backgroundColor = toxBg,
                                    contentColor = toxFg
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DashboardActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    bg: Color,
    iconTint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    SurfaceCard(
        modifier = modifier,
        containerColor = bg,
        borderColor = null,
        onClick = onClick,
        contentPadding = 16.dp
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(alpha = 0.85f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = iconTint, modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
        )
    }
}

@Composable
private fun CompactToolChip(
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    SurfaceCard(
        modifier = modifier,
        containerColor = CardLightGrey,
        onClick = onClick,
        contentPadding = 12.dp
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Icon(icon, null, tint = PrimaryPurple, modifier = Modifier.size(22.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelMedium)
        }
    }
}
