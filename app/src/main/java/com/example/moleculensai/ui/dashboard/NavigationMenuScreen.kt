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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.ErrorRoseBg
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 10 — Navigation Menu
 */
@Composable
fun NavigationMenuScreen(
    userProfile: UserProfile,
    onClose: () -> Unit,
    onHome: () -> Unit,
    onAnalyseCompound: () -> Unit,
    onMyAnalysis: () -> Unit,
    onChatAssistant: () -> Unit,
    onReports: () -> Unit,
    onSettings: () -> Unit,
    onAdminPortal: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Navigation Menu", style = MaterialTheme.typography.headlineSmall)
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardLightGrey)
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Close menu", tint = TextPrimary)
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Profile header card
        SurfaceCard(
            containerColor = PrimaryPurple,
            borderColor = null,
            contentPadding = 18.dp
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(AccentMint),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Person,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(28.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = userProfile.fullName.ifBlank { "Researcher" },
                        style = MaterialTheme.typography.titleLarge.copy(color = Color.White)
                    )
                    Text(
                        text = userProfile.email.ifBlank { "researcher@moleculens.ai" },
                        style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.85f))
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${userProfile.designation} • ${userProfile.institution.ifBlank { "MolecuLens Lab" }}",
                        style = MaterialTheme.typography.labelSmall.copy(color = AccentMint)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        val items = listOf(
            Triple("Home", "Overview & recent analyses", Icons.Rounded.Home) to onHome,
            Triple("Analyse Compound", "Search, SMILES & target setup", Icons.Rounded.Science) to onAnalyseCompound,
            Triple("My Analysis", "Activity, toxicity & SHAP results", Icons.Rounded.Analytics) to onMyAnalysis,
            Triple("Chat Assistant", "Interactive AI explanations", Icons.Rounded.ChatBubbleOutline) to onChatAssistant,
            Triple("Reports", "Generate & download PDF reports", Icons.Rounded.Description) to onReports,
            Triple("Settings", "Password, privacy & app info", Icons.Rounded.Settings) to onSettings,
            Triple("Admin Portal", "System stats & model metrics", Icons.Rounded.AdminPanelSettings) to onAdminPortal
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items.forEach { (meta, action) ->
                val (title, subtitle, icon) = meta
                SurfaceCard(
                    containerColor = CardLightGrey,
                    onClick = action,
                    contentPadding = 14.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(SecondaryLavender),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, null, tint = PrimaryPurple, modifier = Modifier.size(20.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                            Text(subtitle, style = MaterialTheme.typography.bodySmall)
                        }
                        Icon(Icons.Rounded.ChevronRight, null, tint = TextSecondary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        SurfaceCard(
            containerColor = ErrorRoseBg,
            borderColor = ErrorRose.copy(alpha = 0.25f),
            onClick = onLogout,
            contentPadding = 14.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.AutoMirrored.Rounded.Logout, null, tint = ErrorRose)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Logout",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = ErrorRose,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}
