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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.components.ChemistryFlaskIllustration
import com.example.moleculensai.components.OnboardingPageIndicator
import com.example.moleculensai.components.PrimaryActionButton
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextSecondary

/**
 * Screen 02 — Onboarding: Discover Potential Drugs
 */
@Composable
fun OnboardingDiscoverScreen(
    onNext: () -> Unit,
    onLogin: () -> Unit,
    onSignUp: () -> Unit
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
                    text = "RESEARCH WORKFLOW",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PrimaryPurple,
                        letterSpacing = 1.2.sp
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "| 01",
                    style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary)
                )
            }
            Text(
                text = "Skip",
                style = MaterialTheme.typography.labelMedium.copy(color = TextSecondary),
                modifier = Modifier
                    .clickable(onClick = onLogin)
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
                        listOf(AccentMint, SecondaryLavender, Color(0xFFF3EFFB))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(164.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color.White.copy(alpha = 0.88f)),
                contentAlignment = Alignment.Center
            ) {
                ChemistryFlaskIllustration(modifier = Modifier.size(106.dp))
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Discover\npotential drugs",
            style = MaterialTheme.typography.displaySmall.copy(lineHeight = 38.sp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Screen pharmaceutical compounds using AI-powered drug activity and toxicity prediction workflows built on modular FastAPI & RDKit models.",
            style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
        )

        Spacer(modifier = Modifier.height(22.dp))

        OnboardingPageIndicator(totalPages = 3, currentPage = 0)

        Spacer(modifier = Modifier.height(28.dp))

        PrimaryActionButton(
            text = "Next",
            onClick = onNext,
            icon = Icons.AutoMirrored.Rounded.ArrowForward
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Log In",
                style = MaterialTheme.typography.labelLarge.copy(color = PrimaryPurple),
                modifier = Modifier.clickable(onClick = onLogin)
            )
            Text(
                text = "   •   ",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Sign Up",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = PrimaryPurple,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.clickable(onClick = onSignUp)
            )
        }
    }
}
