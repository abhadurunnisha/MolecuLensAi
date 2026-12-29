package com.example.moleculensai.ui.compound

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Analytics
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SecondaryActionButton
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.Structure2DPreview
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.TargetProtein
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.utils.Validators

/**
 * Screen 14 — Input Compound (SMILES / Molecular File Upload)
 */
@Composable
fun InputCompoundScreen(
    compound: Compound,
    target: TargetProtein,
    onAnalyse: (compoundName: String, smiles: String) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(compound.name) }
    var smiles by remember { mutableStateOf(compound.smiles) }
    var uploadedFileName by remember { mutableStateOf<String?>(null) }
    var validationError by remember { mutableStateOf<String?>(null) }

    val filePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            uploadedFileName = uri.lastPathSegment?.substringAfterLast("/") ?: "structure.sdf"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        AppTopBar(
            title = "Input Compound",
            subtitle = "Target: ${target.geneSymbol}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp)
        ) {
            Text("Compound Name", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text("e.g., Candidate Molecule A") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardLightGrey,
                    unfocusedContainerColor = CardLightGrey,
                    focusedBorderColor = PrimaryPurple,
                    unfocusedBorderColor = BorderSubtle,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("SMILES String Input", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = smiles,
                onValueChange = {
                    smiles = it
                    validationError = null
                },
                placeholder = { Text("CC(=O)OC1=CC=CC=C1C(=O)O") },
                minLines = 2,
                maxLines = 4,
                shape = RoundedCornerShape(14.dp),
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontFamily = FontFamily.Monospace,
                    color = TextPrimary
                ),
                isError = validationError != null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CardLightGrey,
                    unfocusedContainerColor = CardLightGrey,
                    focusedBorderColor = PrimaryPurple,
                    unfocusedBorderColor = BorderSubtle
                ),
                modifier = Modifier.fillMaxWidth()
            )

            if (validationError != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(validationError!!, style = MaterialTheme.typography.bodySmall.copy(color = ErrorRose))
            }

            Spacer(modifier = Modifier.height(16.dp))

            SecondaryActionButton(
                text = if (uploadedFileName == null) "Upload Molecular File (.SDF / .MOL / .SMI)" else "Replace File: $uploadedFileName",
                icon = Icons.Rounded.UploadFile,
                onClick = { filePicker.launch(arrayOf("*/*")) }
            )

            if (uploadedFileName != null) {
                Spacer(modifier = Modifier.height(10.dp))
                SurfaceCard(containerColor = AccentMint, borderColor = null, contentPadding = 12.dp) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.UploadFile, null, tint = PrimaryPurple)
                            Text(uploadedFileName!!, style = MaterialTheme.typography.labelMedium)
                        }
                        StatusPill(text = "Attached", backgroundColor = BackgroundWhite, contentColor = PrimaryPurple)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Live Molecular Structure Preview", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Structure2DPreview(
                smiles = smiles.ifBlank { compound.smiles },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            PrimaryActionButton(
                text = "Analyse Compound",
                icon = Icons.Rounded.Analytics,
                onClick = {
                    if (!Validators.isValidSmiles(smiles)) {
                        validationError = "Enter a valid SMILES notation containing chemical symbols."
                    } else {
                        onAnalyse(name.ifBlank { "Custom Compound" }, smiles.trim())
                    }
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
