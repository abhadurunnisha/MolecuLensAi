package com.example.moleculensai.ui.profile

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.MetricStatTile
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.ErrorRoseBg
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * User Profile Screen — Profile tab destination inside the persistent bottom navigation bar.
 */
@Composable
fun UserProfileScreen(
    userProfile: UserProfile,
    savedAnalysesCount: Int,
    isDemoMode: Boolean,
    onEditProfile: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAdminPortal: () -> Unit,
    onLogout: () -> Unit
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
    ) {
        AppTopBar(
            title = "Profile",
            subtitle = "Researcher account & workspace"
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Researcher hero card
            SurfaceCard(
                containerColor = PrimaryPurple,
                borderColor = null,
                contentPadding = 18.dp
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(SecondaryLavender),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = "User avatar",
                            tint = PrimaryPurple,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = userProfile.fullName.ifBlank { "Researcher" },
                            style = MaterialTheme.typography.titleLarge.copy(color = Color.White)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = userProfile.email.ifBlank { "researcher@moleculens.ai" },
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        StatusPill(
                            text = if (isDemoMode) "Preview Mode" else "Backend Connected",
                            backgroundColor = Color.White.copy(alpha = 0.2f),
                            contentColor = Color.White
                        )
                    }
                }
            }

            // Quick stats
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricStatTile(
                    label = "SAVED ANALYSES",
                    value = "$savedAnalysesCount",
                    badgeColor = SecondaryLavender,
                    valueColor = PrimaryPurple,
                    modifier = Modifier.weight(1f)
                )
                MetricStatTile(
                    label = "ROLE",
                    value = userProfile.designation.ifBlank { "Researcher" },
                    badgeColor = CardLightGrey,
                    modifier = Modifier.weight(1.3f)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text("Researcher Details", style = MaterialTheme.typography.titleMedium)

            SurfaceCard(containerColor = CardLightGrey, contentPadding = 16.dp) {
                ProfileDetailRow(
                    icon = Icons.Rounded.AccountBalance,
                    label = "Institution",
                    value = userProfile.institution.ifBlank { "Independent Research Lab" }
                )
                Spacer(modifier = Modifier.height(12.dp))
                ProfileDetailRow(
                    icon = Icons.Rounded.Biotech,
                    label = "Research Field",
                    value = userProfile.researchField.ifBlank { "Computational Chemistry" }
                )
                Spacer(modifier = Modifier.height(12.dp))
                ProfileDetailRow(
                    icon = Icons.Rounded.Badge,
                    label = "Designation",
                    value = userProfile.designation.ifBlank { "Research Scholar" }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text("Account & Tools", style = MaterialTheme.typography.titleMedium)

            ProfileActionRow(
                icon = Icons.Rounded.Edit,
                title = "Edit Profile",
                subtitle = "Update institution, field & designation",
                onClick = onEditProfile
            )
            ProfileActionRow(
                icon = Icons.Rounded.Description,
                title = "Research Reports",
                subtitle = "Review and export PDF analysis reports",
                onClick = onOpenReports
            )
            ProfileActionRow(
                icon = Icons.Rounded.Settings,
                title = "Settings & Backend",
                subtitle = "Password, FastAPI endpoint & privacy",
                onClick = onOpenSettings
            )
            ProfileActionRow(
                icon = Icons.Rounded.AdminPanelSettings,
                title = "Admin Portal",
                subtitle = "Platform metrics & ML model registry",
                onClick = onOpenAdminPortal
            )

            Spacer(modifier = Modifier.height(4.dp))

            SurfaceCard(
                containerColor = ErrorRoseBg,
                borderColor = ErrorRose.copy(alpha = 0.25f),
                onClick = { showLogoutDialog = true },
                contentPadding = 16.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.AutoMirrored.Rounded.Logout, contentDescription = null, tint = ErrorRose)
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

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Confirm Logout") },
            text = { Text("Sign out of your active MolecuLens AI session?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogout()
                    }
                ) {
                    Text("Logout", color = ErrorRose)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun ProfileDetailRow(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SecondaryLavender),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = PrimaryPurple,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, style = MaterialTheme.typography.bodySmall)
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
            )
        }
    }
}

@Composable
private fun ProfileActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    SurfaceCard(
        containerColor = CardLightGrey,
        onClick = onClick,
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
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PrimaryPurple,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                )
                Text(text = subtitle, style = MaterialTheme.typography.bodySmall)
            }
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = TextSecondary)
        }
    }
}
