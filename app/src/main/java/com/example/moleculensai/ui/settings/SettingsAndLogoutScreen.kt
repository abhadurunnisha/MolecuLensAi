package com.example.moleculensai.ui.settings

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.data.remote.ApiClient
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.ErrorRoseBg
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.SuccessGreen
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 30 — Settings and Logout
 */
@Composable
fun SettingsAndLogoutScreen(
    userProfile: UserProfile,
    onChangePassword: (oldPwd: String, newPwd: String) -> Unit,
    onUpdateBackendUrl: (String) -> Unit,
    onLogout: () -> Unit,
    onBack: () -> Unit
) {
    var activeDialog by remember { mutableStateOf<String?>(null) }
    var oldPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var backendUrl by remember { mutableStateOf(ApiClient.baseUrl()) }
    var toastMessage by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(title = "Settings & Logout", subtitle = userProfile.email.ifBlank { "Account" }, onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (toastMessage != null) {
                SurfaceCard(containerColor = SecondaryLavender, borderColor = null, contentPadding = 12.dp) {
                    Text(toastMessage!!, style = MaterialTheme.typography.bodySmall.copy(color = SuccessGreen, fontWeight = FontWeight.SemiBold))
                }
            }

            SettingsRow(
                icon = Icons.Rounded.Lock,
                title = "Change Password",
                subtitle = "Update your local account password",
                onClick = { activeDialog = "password" }
            )
            SettingsRow(
                icon = Icons.Rounded.Cloud,
                title = "FastAPI Backend Endpoint",
                subtitle = backendUrl,
                onClick = { activeDialog = "backend" }
            )
            SettingsRow(
                icon = Icons.Rounded.Security,
                title = "Privacy & Security",
                subtitle = "Local Room storage & SHA-256 credential hashing",
                onClick = { activeDialog = "privacy" }
            )
            SettingsRow(
                icon = Icons.Rounded.Info,
                title = "App Information",
                subtitle = "MolecuLens AI v1.0 • Jetpack Compose & Material 3",
                onClick = { activeDialog = "about" }
            )
            SettingsRow(
                icon = Icons.AutoMirrored.Rounded.HelpOutline,
                title = "Help & Support",
                subtitle = "Documentation & FastAPI setup instructions",
                onClick = { activeDialog = "help" }
            )

            Spacer(modifier = Modifier.height(10.dp))

            SurfaceCard(
                containerColor = ErrorRoseBg,
                borderColor = ErrorRose.copy(alpha = 0.25f),
                onClick = { activeDialog = "logout" },
                contentPadding = 16.dp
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
        }
    }

    when (activeDialog) {
        "password" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Change Password") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = oldPassword,
                        onValueChange = { oldPassword = it },
                        label = { Text("Current Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        label = { Text("New Password (min 6 chars)") },
                        visualTransformation = PasswordVisualTransformation(),
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (newPassword.length >= 6) {
                        onChangePassword(oldPassword, newPassword)
                        toastMessage = "Password update requested."
                        oldPassword = ""
                        newPassword = ""
                        activeDialog = null
                    }
                }) { Text("Save", color = PrimaryPurple) }
            },
            dismissButton = {
                TextButton(onClick = { activeDialog = null }) { Text("Cancel") }
            }
        )

        "backend" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("FastAPI Backend URL") },
            text = {
                Column {
                    Text(
                        "Enter the base URL for your Python FastAPI ML server (e.g., http://10.0.2.2:8000/ for emulator).",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = backendUrl,
                        onValueChange = { backendUrl = it },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onUpdateBackendUrl(backendUrl.trim())
                    toastMessage = "Backend URL updated."
                    activeDialog = null
                }) { Text("Apply", color = PrimaryPurple) }
            },
            dismissButton = {
                TextButton(onClick = { activeDialog = null }) { Text("Cancel") }
            }
        )

        "privacy" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Privacy & Security") },
            text = {
                Text(
                    "Your researcher profile, search history, analyses, and AI chat thread are stored locally on-device using Room Database. Offline passwords are hashed with SHA-256. Connect HTTPS FastAPI endpoints for production deployments."
                )
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("OK", color = PrimaryPurple) } }
        )

        "about" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("About MolecuLens AI") },
            text = {
                Text(
                    "MolecuLens AI v1.0\n\nExplainable AI-Based Drug Discovery, Toxicity Prediction & Intelligent Research Assistance System.\n\nBuilt with Kotlin, Jetpack Compose, Material 3, MVVM, Navigation Compose, Room, and Retrofit."
                )
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Close", color = PrimaryPurple) } }
        )

        "help" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Help & Support") },
            text = {
                Text(
                    "When the Python FastAPI server is offline, MolecuLens AI operates transparently in Preview Mode using a curated reference compound catalog and illustrative demo predictions.\n\nFastAPI endpoints expected:\n• GET /health\n• GET /api/v1/compounds/search\n• POST /api/v1/predict/analyze\n• POST /api/v1/assistant/chat\n• GET /api/v1/admin/models"
                )
            },
            confirmButton = { TextButton(onClick = { activeDialog = null }) { Text("Got it", color = PrimaryPurple) } }
        )

        "logout" -> AlertDialog(
            onDismissRequest = { activeDialog = null },
            title = { Text("Confirm Logout") },
            text = { Text("Sign out of your active MolecuLens AI session?") },
            confirmButton = {
                TextButton(onClick = {
                    activeDialog = null
                    onLogout()
                }) { Text("Logout", color = ErrorRose) }
            },
            dismissButton = {
                TextButton(onClick = { activeDialog = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun SettingsRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    SurfaceCard(containerColor = CardLightGrey, onClick = onClick, contentPadding = 16.dp) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null, tint = PrimaryPurple)
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold))
                Text(subtitle, style = MaterialTheme.typography.bodySmall)
            }
            Icon(Icons.Rounded.ChevronRight, null, tint = TextSecondary)
        }
    }
}
