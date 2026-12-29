package com.example.moleculensai.ui.compound

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ZoomIn
import androidx.compose.material.icons.rounded.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.moleculensai.components.AppTopBar
import com.example.moleculensai.components.InteractiveMolecule3DCanvas
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.components.SurfaceCard
import com.example.moleculensai.components.atomColor
import com.example.moleculensai.data.repository.SampleCatalog
import com.example.moleculensai.model.Compound
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary

/**
 * Screen 19 — 3D Molecular View
 */
@Composable
fun Molecular3DViewScreen(
    compound: Compound,
    onBack: () -> Unit
) {
    val molecule = remember(compound.id, compound.smiles) { SampleCatalog.build3DMolecule(compound) }
    var yaw by remember { mutableFloatStateOf(24f) }
    var pitch by remember { mutableFloatStateOf(-18f) }
    var zoom by remember { mutableFloatStateOf(1.05f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        AppTopBar(
            title = "3D Molecular View",
            subtitle = "${compound.name} • Drag to rotate, pinch to zoom",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(SecondaryLavender, AccentMint.copy(alpha = 0.65f))
                        )
                    )
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, gestureZoom, _ ->
                            yaw += pan.x * 0.45f
                            pitch = (pitch + pan.y * 0.45f).coerceIn(-85f, 85f)
                            zoom = (zoom * gestureZoom).coerceIn(0.6f, 2.2f)
                        }
                    }
            ) {
                InteractiveMolecule3DCanvas(
                    molecule = molecule,
                    yawDegrees = yaw,
                    pitchDegrees = pitch,
                    zoom = zoom,
                    modifier = Modifier.fillMaxSize()
                )

                // Floating controls
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(14.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(BackgroundWhite.copy(alpha = 0.92f))
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { zoom = (zoom - 0.15f).coerceAtLeast(0.6f) }) {
                        Icon(Icons.Rounded.ZoomOut, "Zoom out", tint = PrimaryPurple)
                    }
                    Text(
                        text = "${(zoom * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium.copy(color = TextPrimary)
                    )
                    IconButton(onClick = { zoom = (zoom + 0.15f).coerceAtMost(2.2f) }) {
                        Icon(Icons.Rounded.ZoomIn, "Zoom in", tint = PrimaryPurple)
                    }
                    IconButton(onClick = {
                        yaw = 24f
                        pitch = -18f
                        zoom = 1.05f
                    }) {
                        Icon(Icons.Rounded.Refresh, "Reset view", tint = PrimaryPurple)
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Legend
            SurfaceCard(containerColor = CardLightGrey, contentPadding = 14.dp) {
                Text("Atom Visualization Legend", style = MaterialTheme.typography.labelMedium)
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("C" to "Carbon", "O" to "Oxygen", "N" to "Nitrogen", "H" to "Hydrogen", "F" to "Halogen").forEach { (sym, label) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(atomColor(sym))
                            )
                            Text(label, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            PrimaryActionButton(
                text = "Rotate 45°",
                onClick = { yaw += 45f }
            )
        }
    }
}
