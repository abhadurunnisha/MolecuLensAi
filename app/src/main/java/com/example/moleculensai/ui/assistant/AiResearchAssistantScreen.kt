package com.example.moleculensai.ui.assistant

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.DemoModeBanner
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 21 — AI Research Assistant
 */
@Composable
fun AiResearchAssistantScreen(
    activeCompoundName: String,
    isDemoMode: Boolean,
    onAskQuestion: (String) -> Unit,
    onOpenChatThread: () -> Unit,
    onOpenSimilarCompounds: () -> Unit,
    onBack: () -> Unit
) {
    var input by remember { mutableStateOf("") }

    val suggestedPrompts = listOf(
        "Explain the SHAP feature contributions for $activeCompoundName",
        "Suggest similar compounds with lower toxicity risk",
        "Summarize the hepatotoxicity and hERG safety flags",
        "How does the Morgan ECFP4 fingerprint represent this scaffold?"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        AppTopBar(
            title = "AI Research Assistant",
            subtitle = "Context: $activeCompoundName",
            onBack = onBack,
            trailing = {
                IconButton(onClick = onOpenChatThread) {
                    Icon(Icons.Rounded.ChatBubbleOutline, "Open chat history", tint = PrimaryPurple)
                }
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            DemoModeBanner(isDemoMode = isDemoMode)
            Spacer(modifier = Modifier.height(16.dp))

            // Hero greeting
            SurfaceCard(containerColor = SecondaryLavender, borderColor = null, contentPadding = 18.dp) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(PrimaryPurple),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, null, tint = Color.White, modifier = Modifier.size(24.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Ask MolecuLens AI", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Interpret predictions, explore structure-activity relationships, or discover safer analogs.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            Text("Quick Research Actions", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(10.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = AccentMint,
                    borderColor = null,
                    onClick = { onAskQuestion("Explain the prediction results for $activeCompoundName") },
                    contentPadding = 14.dp
                ) {
                    Icon(Icons.Rounded.AutoAwesome, null, tint = AccentMintStrong)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Explain Results", style = MaterialTheme.typography.titleSmall)
                    Text("SHAP & model reasoning", style = MaterialTheme.typography.bodySmall)
                }
                SurfaceCard(
                    modifier = Modifier.weight(1f),
                    containerColor = CardLightGrey,
                    onClick = onOpenSimilarCompounds,
                    contentPadding = 14.dp
                ) {
                    Icon(Icons.Rounded.CompareArrows, null, tint = PrimaryPurple)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Suggest Analogs", style = MaterialTheme.typography.titleSmall)
                    Text("Tanimoto similarity list", style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            Text("Suggested Questions", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(10.dp))

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                suggestedPrompts.forEach { question ->
                    SurfaceCard(
                        containerColor = CardLightGrey,
                        onClick = { onAskQuestion(question) },
                        contentPadding = 14.dp
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = question,
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextPrimary),
                                modifier = Modifier.weight(1f)
                            )
                            Icon(Icons.Rounded.ChevronRight, null, tint = TextSecondary)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Bottom question input bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(BackgroundWhite)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                placeholder = { Text("Ask a research question...") },
                singleLine = true,
                shape = RoundedCornerShape(24.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardLightGrey,
                    unfocusedContainerColor = CardLightGrey,
                    focusedBorderColor = PrimaryPurple,
                    unfocusedBorderColor = BorderSubtle,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(if (input.isNotBlank()) PrimaryPurple else BorderSubtle)
                    .clickable(enabled = input.isNotBlank()) {
                        onAskQuestion(input.trim())
                        input = ""
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.AutoMirrored.Rounded.Send, "Send question", tint = Color.White, modifier = Modifier.size(20.dp))
            }
        }
    }
}
