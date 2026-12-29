package com.example.moleculensai.ui.onboarding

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.components.Molecule3DIllustration
import com.example.moleculensai.components.OnboardingPageIndicator
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 03 — Onboarding: Visualize Molecules in 3D
 */
@Composable
fun OnboardingVisualize3DScreen(
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "STRUCTURAL INSIGHT",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PrimaryPurple,
                        letterSpacing = 1.2.sp
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "| 02",
                    style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary)
                )
            }
            Text(
                text = "Skip",
                style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary),
                modifier = Modifier
                    .clickable(onClick = onSkip)
                    .padding(4.dp)
            )
        }

        Spacer(modifier = Modifier.height(22.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clip(RoundedCornerShape(26.dp))
                .background(
                    Brush.linearGradient(
                        listOf(SecondaryLavender, Color(0xFFF6F4FD), AccentMint.copy(alpha = 0.7f))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Molecule3DIllustration(modifier = Modifier.size(210.dp))
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Visualize molecules\nin 3D",
            style = MaterialTheme.typography.displaySmall.copy(lineHeight = 38.sp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Rotate, zoom, and inspect molecular geometries, atoms, and chemical bonds alongside Morgan ECFP4 structural fingerprints.",
            style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
        )

        Spacer(modifier = Modifier.height(22.dp))

        OnboardingPageIndicator(totalPages = 3, currentPage = 1)

        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(CardLightGrey)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
            PrimaryActionButton(
                text = "Next",
                onClick = onNext,
                modifier = Modifier.weight(1f),
                icon = Icons.AutoMirrored.Rounded.ArrowForward
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
