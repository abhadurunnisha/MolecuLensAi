package com.example.moleculensai.ui.authentication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.Check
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SelectableDropdownField
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.model.UserProfile
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.TextPrimary

/**
 * Screen 08 — Profile Setup
 */
@Composable
fun ProfileSetupScreen(
    currentProfile: UserProfile,
    onSaveProfile: (institution: String, researchField: String, designation: String) -> Unit,
    onBack: () -> Unit
) {
    var institution by remember { mutableStateOf(currentProfile.institution) }
    var researchField by remember {
        mutableStateOf(currentProfile.researchField.ifBlank { SampleCatalog.researchFields.first() })
    }
    var designation by remember {
        mutableStateOf(currentProfile.designation.ifBlank { SampleCatalog.designations.first() })
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        AppTopBar(title = "Profile Setup", subtitle = "Personalize your workspace", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(AccentMint)
                    .align(Alignment.CenterHorizontally),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Badge,
                    contentDescription = null,
                    tint = PrimaryPurple,
                    modifier = Modifier.size(34.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Researcher Details",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "These details appear on your exported PDF research reports and dashboard greeting.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Institution / Organization", style = MaterialTheme.typography.labelMedium)
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = institution,
                onValueChange = { institution = it },
                placeholder = { Text("e.g., Institute of Pharmaceutical Sciences") },
                leadingIcon = { Icon(Icons.Rounded.AccountBalance, null, tint = PrimaryPurple) },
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

            Spacer(modifier = Modifier.height(18.dp))

            SelectableDropdownField(
                label = "Research Field",
                selectedValue = researchField,
                options = SampleCatalog.researchFields,
                onOptionSelected = { researchField = it }
            )

            Spacer(modifier = Modifier.height(18.dp))

            SelectableDropdownField(
                label = "Designation",
                selectedValue = designation,
                options = SampleCatalog.designations,
                onOptionSelected = { designation = it }
            )

            Spacer(modifier = Modifier.height(30.dp))

            PrimaryActionButton(
                text = "Save Profile",
                icon = Icons.Rounded.Check,
                onClick = { onSaveProfile(institution.ifBlank { "Independent Research Lab" }, researchField, designation) }
            )
        }
    }
}
