package com.example.moleculensai.ui.compound

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCircleOutline
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.StatusPill
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.model.Compound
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
 * Screen 11 — Compound Search
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CompoundSearchScreen(
    searchResults: List<Compound>,
    recentSearches: List<String>,
    selectedDatabase: String,
    onSearch: (query: String, database: String) -> Unit,
    onCompoundClick: (Compound) -> Unit,
    onInputCustomSmiles: () -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    val databases = listOf("All", "PubChem", "ChEMBL")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        AppTopBar(
            title = "Compound Search",
            subtitle = "PubChem & ChEMBL catalog",
            onBack = onBack,
            trailing = {
                IconButton(onClick = onInputCustomSmiles) {
                    Icon(Icons.Rounded.AddCircleOutline, "Custom SMILES input", tint = PrimaryPurple)
                }
            }
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    onSearch(it, selectedDatabase)
                },
                placeholder = { Text("Search name, CID, or SMILES...") },
                leadingIcon = { Icon(Icons.Rounded.Search, null, tint = PrimaryPurple) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = {
                            query = ""
                            onSearch("", selectedDatabase)
                        }) {
                            Icon(Icons.Rounded.Close, "Clear", tint = TextSecondary)
                        }
                    }
                },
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

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                databases.forEach { db ->
                    val selected = selectedDatabase.equals(db, ignoreCase = true)
                    FilterChip(
                        selected = selected,
                        onClick = { onSearch(query, db) },
                        label = {
                            Text(
                                text = db,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = if (selected) Color.White else TextPrimary
                                )
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = PrimaryPurple,
                            containerColor = CardLightGrey
                        ),
                        border = null
                    )
                }
            }

            if (recentSearches.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.History, null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Recent Searches", style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary))
                }
                Spacer(modifier = Modifier.height(6.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    recentSearches.take(5).forEach { recent ->
                        StatusPill(
                            text = recent,
                            backgroundColor = SecondaryLavender,
                            contentColor = PrimaryPurple,
                            modifier = Modifier.clickable {
                                query = recent
                                onSearch(recent, selectedDatabase)
                            }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text(
                    text = "${searchResults.size} compounds found",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }
            items(searchResults, key = { it.id }) { compound ->
                val isPubChem = compound.sourceDatabase.equals("PubChem", true)
                SurfaceCard(
                    onClick = { onCompoundClick(compound) },
                    containerColor = CardLightGrey,
                    contentPadding = 14.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = compound.name,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                                StatusPill(
                                    text = compound.sourceDatabase,
                                    backgroundColor = if (isPubChem) SecondaryLavender else AccentMint,
                                    contentColor = if (isPubChem) PrimaryPurple else AccentMintStrong
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "CID ${compound.cid} • ${compound.formula} • ${String.format("%.2f", compound.molecularWeight)} g/mol",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = compound.category,
                                style = MaterialTheme.typography.bodySmall.copy(color = PrimaryPurple)
                            )
                        }
                        Icon(Icons.Rounded.ChevronRight, null, tint = TextSecondary)
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}
