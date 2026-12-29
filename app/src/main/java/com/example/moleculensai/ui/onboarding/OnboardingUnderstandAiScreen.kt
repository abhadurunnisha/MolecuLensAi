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
import androidx.compose.material.icons.rounded.AutoAwesome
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.components.AiAnalyticsIllustration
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
 * Screen 04 — Onboarding: Understand AI Predictions
 */
@Composable
fun OnboardingUnderstandAiScreen(
    onGetStarted: () -> Unit,
    onLogin: () -> Unit,
    onBack: () -> Unit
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
                    text = "EXPLAINABLE AI",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = PrimaryPurple,
                        letterSpacing = 1.2.sp
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "| 03",
                    style = MaterialTheme.typography.labelSmall.copy(color = TextSecondary)
                )
            }
            Text(
                text = "Log In",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = PrimaryPurple,
                    fontWeight = FontWeight.SemiBold
                ),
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
                        listOf(AccentMint.copy(alpha = 0.85f), SecondaryLavender)
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.92f))
                    .padding(18.dp),
                contentAlignment = Alignment.Center
            ) {
                AiAnalyticsIllustration(modifier = Modifier.fillMaxSize())
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "Understand\nAI predictions",
            style = MaterialTheme.typography.displaySmall.copy(lineHeight = 38.sp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Interpret Random Forest and XGBoost decisions with SHAP feature importance, compare compound analogs, and export structured PDF reports.",
            style = MaterialTheme.typography.bodyLarge.copy(color = TextSecondary)
        )

        Spacer(modifier = Modifier.height(22.dp))

        OnboardingPageIndicator(totalPages = 3, currentPage = 2)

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
                text = "Get Started",
                onClick = onGetStarted,
                modifier = Modifier.weight(1f),
                icon = Icons.Rounded.AutoAwesome
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
