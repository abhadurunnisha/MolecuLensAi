package com.example.moleculensai.ui.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.components.MolecuLensLogoBadge
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.MolecuLensAiTheme
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.PrimaryPurpleDark
import com.example.moleculensai.ui.theme.PrimaryPurpleLight
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary
import kotlinx.coroutines.launch
import kotlin.math.abs

private const val ONBOARDING_PAGE_COUNT = 3
private val OnboardingButtonEnd = Color(0xFF7955D5)
private val OnboardingSoftTint = Color(0xFFF6F3FC)

/**
 * Connected 3-screen onboarding flow displayed immediately after SplashScreen
 * and before LoginScreen.
 *
 * Page 0: Discover Potential Drugs
 * Page 1: Visualize Molecules in 3D
 * Page 2: Understand AI Predictions
 */
@Composable
fun OnboardingFlow(
    onFinishedToLogin: () -> Unit,
    initialPage: Int = 0
) {
    val safeInitialPage = initialPage.coerceIn(0, ONBOARDING_PAGE_COUNT - 1)
    val pagerState = rememberPagerState(
        initialPage = safeInitialPage,
        pageCount = { ONBOARDING_PAGE_COUNT }
    )
    val coroutineScope = rememberCoroutineScope()

    fun goToPage(target: Int) {
        val clamped = target.coerceIn(0, ONBOARDING_PAGE_COUNT - 1)
        if (clamped != pagerState.currentPage) {
            coroutineScope.launch {
                pagerState.animateScrollToPage(
                    page = clamped,
                    animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    // Step backward inside onboarding before allowing system back to exit
    BackHandler(enabled = pagerState.currentPage > 0) {
        goToPage(pagerState.currentPage - 1)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(BackgroundWhite, OnboardingSoftTint, BackgroundWhite)
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ==================== TOP BRAND & SKIP BAR ====================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    MolecuLensLogoBadge(
                        size = 34.dp,
                        containerColor = PrimaryPurple,
                        iconTint = Color.White
                    )
                    Column {
                        Text(
                            text = "MolecuLens AI",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = "0${pagerState.currentPage + 1} / 0$ONBOARDING_PAGE_COUNT",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = PrimaryPurple,
                                letterSpacing = 1.sp
                            )
                        )
                    }
                }

                if (pagerState.currentPage < ONBOARDING_PAGE_COUNT - 1) {
                    Text(
                        text = "Skip",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = TextSecondary,
                            fontWeight = FontWeight.SemiBold
                        ),
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onFinishedToLogin)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                } else {
                    Spacer(modifier = Modifier.width(56.dp))
                }
            }

            // ==================== SWIPEABLE ONBOARDING PAGES ====================
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                beyondViewportPageCount = 1
            ) { page ->
                val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction)
                    .let { abs(it).coerceIn(0f, 1f) }
                val alpha = 1f - pageOffset * 0.35f
                val scale = 1f - pageOffset * 0.06f

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            this.alpha = alpha
                            scaleX = scale
                            scaleY = scale
                        },
                    contentAlignment = Alignment.Center
                ) {
                    when (page) {
                        0 -> DiscoverPotentialDrugsPage()
                        1 -> VisualizeMolecules3DPage()
                        else -> UnderstandAiPredictionsPage()
                    }
                }
            }

            // ==================== PROGRESS INDICATOR ====================
            OnboardingStepIndicator(
                totalSteps = ONBOARDING_PAGE_COUNT,
                currentStep = pagerState.currentPage
            )

            Spacer(modifier = Modifier.height(26.dp))

            // ==================== NAVIGATION CONTROLS ====================
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (pagerState.currentPage > 0) {
                    IconButton(
                        onClick = { goToPage(pagerState.currentPage - 1) },
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(CardLightGrey)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Previous page",
                            tint = TextPrimary
                        )
                    }
                }

                val isLastPage = pagerState.currentPage == ONBOARDING_PAGE_COUNT - 1
                OnboardingGradientButton(
                    text = if (isLastPage) "Get Started" else "Next",
                    isLastPage = isLastPage,
                    onClick = {
                        if (isLastPage) {
                            onFinishedToLogin()
                        } else {
                            goToPage(pagerState.currentPage + 1)
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

/**
 * Reusable Onboarding Page 01 — Discover Potential Drugs
 */
@Composable
fun DiscoverPotentialDrugsPage() {
    OnboardingPageLayout(
        eyebrow = "AI DRUG SCREENING",
        title = "Discover Potential Drugs",
        description = "AI-powered analysis for drug activity and toxicity prediction.",
        illustration = {
            FlaskAndCapsuleIllustration(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            )
        }
    )
}

/**
 * Reusable Onboarding Page 02 — Visualize Molecules in 3D
 */
@Composable
fun VisualizeMolecules3DPage() {
    OnboardingPageLayout(
        eyebrow = "INTERACTIVE STRUCTURE",
        title = "Visualize Molecules in 3D",
        description = "Explore and analyse molecular structures interactively.",
        illustration = {
            Molecule3DScientificIllustration(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp)
            )
        }
    )
}

/**
 * Reusable Onboarding Page 03 — Understand AI Predictions
 */
@Composable
fun UnderstandAiPredictionsPage() {
    OnboardingPageLayout(
        eyebrow = "EXPLAINABLE AI",
        title = "Understand AI Predictions",
        description = "Get explainable results using SHAP and feature analysis.",
        illustration = {
            AnalyticsMagnifierIllustration(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            )
        }
    )
}

@Composable
private fun OnboardingPageLayout(
    eyebrow: String,
    title: String,
    description: String,
    illustration: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Soft lavender circular scientific illustration stage
        Box(
            modifier = Modifier
                .fillMaxWidth(0.84f)
                .widthIn(max = 310.dp)
                .aspectRatio(1f),
            contentAlignment = Alignment.Center
        ) {
            // Subtle outer halo
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(SecondaryLavender.copy(alpha = 0.45f))
            )
            // Primary soft lavender circle
            Box(
                modifier = Modifier
                    .fillMaxSize(0.88f)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color(0xFFF6F2FC), SecondaryLavender)
                        )
                    )
            ) {
                // Accent mint bokeh orb
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .align(Alignment.TopEnd)
                        .padding(top = 6.dp, end = 10.dp)
                        .clip(CircleShape)
                        .background(AccentMint.copy(alpha = 0.85f))
                )
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .align(Alignment.BottomStart)
                        .padding(bottom = 12.dp, start = 16.dp)
                        .clip(CircleShape)
                        .background(PrimaryPurpleLight.copy(alpha = 0.25f))
                )
                illustration()
            }
        }

        Spacer(modifier = Modifier.height(34.dp))

        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(AccentMint)
                .padding(horizontal = 14.dp, vertical = 5.dp)
        ) {
            Text(
                text = eyebrow,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = PrimaryPurple,
                    letterSpacing = 1.1.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge.copy(
                color = TextPrimary,
                fontSize = 27.sp,
                lineHeight = 34.sp,
                fontWeight = FontWeight.Bold
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge.copy(
                color = TextSecondary,
                fontSize = 15.sp,
                lineHeight = 23.sp
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )
    }
}

@Composable
private fun OnboardingStepIndicator(
    totalSteps: Int,
    currentStep: Int
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(totalSteps) { index ->
            val isActive = index == currentStep
            val width by animateDpAsState(
                targetValue = if (isActive) 28.dp else 8.dp,
                animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing),
                label = "onboarding_indicator_width"
            )
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(width)
                    .clip(CircleShape)
                    .background(if (isActive) PrimaryPurple else BorderSubtle)
            )
        }
    }
}

@Composable
private fun OnboardingGradientButton(
    text: String,
    isLastPage: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        label = "onboarding_btn_scale"
    )

    Button(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.White
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 3.dp,
            pressedElevation = 1.dp
        ),
        contentPadding = PaddingValues(0.dp),
        modifier = modifier
            .height(56.dp)
            .scale(scale)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        listOf(PrimaryPurple, OnboardingButtonEnd)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = Pair(text, isLastPage),
                transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(140)) },
                label = "onboarding_btn_label"
            ) { (label, last) ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.2.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = if (last) Icons.Rounded.AutoAwesome else Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
    }
}

/**
 * Custom 3D-style illustration: Scientific laboratory flask filled with purple liquid
 * and a pharmaceutical capsule resting beside it.
 */
@Composable
private fun FlaskAndCapsuleIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Ground shadow ellipse
        drawOval(
            color = PrimaryPurple.copy(alpha = 0.14f),
            topLeft = Offset(w * 0.11f, h * 0.85f),
            size = Size(w * 0.78f, h * 0.085f)
        )

        // Flask glass body interior
        val glassBody = Path().apply {
            moveTo(w * 0.31f, h * 0.15f)
            lineTo(w * 0.49f, h * 0.15f)
            lineTo(w * 0.49f, h * 0.39f)
            lineTo(w * 0.67f, h * 0.76f)
            quadraticTo(w * 0.72f, h * 0.87f, w * 0.59f, h * 0.87f)
            lineTo(w * 0.21f, h * 0.87f)
            quadraticTo(w * 0.08f, h * 0.87f, w * 0.13f, h * 0.76f)
            lineTo(w * 0.31f, h * 0.39f)
            close()
        }
        drawPath(
            path = glassBody,
            brush = Brush.horizontalGradient(
                colors = listOf(Color.White, Color(0xFFF3EFFB), Color.White.copy(alpha = 0.9f)),
                startX = w * 0.12f,
                endX = w * 0.68f
            )
        )

        // Purple liquid fill inside flask
        val liquid = Path().apply {
            moveTo(w * 0.22f, h * 0.57f)
            quadraticTo(w * 0.40f, h * 0.62f, w * 0.58f, h * 0.57f)
            lineTo(w * 0.66f, h * 0.75f)
            quadraticTo(w * 0.70f, h * 0.85f, w * 0.58f, h * 0.85f)
            lineTo(w * 0.22f, h * 0.85f)
            quadraticTo(w * 0.10f, h * 0.85f, w * 0.14f, h * 0.75f)
            close()
        }
        drawPath(
            path = liquid,
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF8C6CE2), PrimaryPurple, PrimaryPurpleDark),
                startY = h * 0.56f,
                endY = h * 0.86f
            )
        )

        // Liquid meniscus surface highlight
        drawOval(
            color = Color(0xFFB59CF2),
            topLeft = Offset(w * 0.22f, h * 0.54f),
            size = Size(w * 0.36f, h * 0.06f)
        )

        // Flask glass rim
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(Color(0xFFE5DFF3), Color.White, Color(0xFFD8D0EC))),
            topLeft = Offset(w * 0.27f, h * 0.115f),
            size = Size(w * 0.26f, h * 0.055f),
            cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
        )
        drawRoundRect(
            color = PrimaryPurple.copy(alpha = 0.65f),
            topLeft = Offset(w * 0.27f, h * 0.115f),
            size = Size(w * 0.26f, h * 0.055f),
            cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx()),
            style = Stroke(width = 2.dp.toPx())
        )

        // Flask outline
        drawPath(
            path = glassBody,
            color = PrimaryPurple.copy(alpha = 0.78f),
            style = Stroke(width = 2.4.dp.toPx(), join = StrokeJoin.Round, cap = StrokeCap.Round)
        )

        // Glossy glass reflection stripe
        val sheen = Path().apply {
            moveTo(w * 0.34f, h * 0.43f)
            lineTo(w * 0.21f, h * 0.74f)
        }
        drawPath(
            path = sheen,
            color = Color.White.copy(alpha = 0.55f),
            style = Stroke(width = 4.dp.toPx(), cap = StrokeCap.Round)
        )

        // Measurement ticks
        for (i in 0..2) {
            val ty = h * (0.64f + i * 0.065f)
            drawLine(
                color = Color.White.copy(alpha = 0.5f),
                start = Offset(w * 0.45f, ty),
                end = Offset(w * 0.52f, ty),
                strokeWidth = 1.8.dp.toPx(),
                cap = StrokeCap.Round
            )
        }

        // Effervescent bubbles inside & above liquid
        drawCircle(Color.White.copy(alpha = 0.65f), radius = w * 0.028f, center = Offset(w * 0.33f, h * 0.72f))
        drawCircle(Color.White.copy(alpha = 0.5f), radius = w * 0.020f, center = Offset(w * 0.44f, h * 0.67f))
        drawCircle(Color(0xFFB59CF2), radius = w * 0.026f, center = Offset(w * 0.38f, h * 0.45f))
        drawCircle(AccentMintStrong.copy(alpha = 0.75f), radius = w * 0.022f, center = Offset(w * 0.42f, h * 0.33f))
        drawCircle(PrimaryPurpleLight.copy(alpha = 0.65f), radius = w * 0.017f, center = Offset(w * 0.37f, h * 0.24f))

        // Pharmaceutical 3D capsule beside the flask
        rotate(degrees = -34f, pivot = Offset(w * 0.78f, h * 0.72f)) {
            val capW = w * 0.31f
            val capH = h * 0.145f
            val left = w * 0.78f - capW / 2f
            val top = h * 0.72f - capH / 2f

            // Capsule shadow border
            drawRoundRect(
                color = PrimaryPurpleDark.copy(alpha = 0.25f),
                topLeft = Offset(left + 3f, top + 5f),
                size = Size(capW, capH),
                cornerRadius = CornerRadius(capH / 2f, capH / 2f)
            )
            // White/lavender full capsule base
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color.White, Color(0xFFE6DFF7)),
                    startY = top,
                    endY = top + capH
                ),
                topLeft = Offset(left, top),
                size = Size(capW, capH),
                cornerRadius = CornerRadius(capH / 2f, capH / 2f)
            )
            // Deep purple left half
            val halfCap = Path().apply {
                addRoundRect(
                    androidx.compose.ui.geometry.RoundRect(
                        left = left,
                        top = top,
                        right = left + capW * 0.54f,
                        bottom = top + capH,
                        topLeftCornerRadius = CornerRadius(capH / 2f, capH / 2f),
                        bottomLeftCornerRadius = CornerRadius(capH / 2f, capH / 2f),
                        topRightCornerRadius = CornerRadius(0f, 0f),
                        bottomRightCornerRadius = CornerRadius(0f, 0f)
                    )
                )
            }
            drawPath(
                path = halfCap,
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF8C6CE2), PrimaryPurple, PrimaryPurpleDark),
                    startY = top,
                    endY = top + capH
                )
            )
            // Capsule outline
            drawRoundRect(
                color = PrimaryPurple.copy(alpha = 0.55f),
                topLeft = Offset(left, top),
                size = Size(capW, capH),
                cornerRadius = CornerRadius(capH / 2f, capH / 2f),
                style = Stroke(width = 1.6.dp.toPx())
            )
            // Specular highlight along top of capsule
            drawLine(
                color = Color.White.copy(alpha = 0.72f),
                start = Offset(left + capW * 0.16f, top + capH * 0.25f),
                end = Offset(left + capW * 0.82f, top + capH * 0.25f),
                strokeWidth = 3.2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

/**
 * Custom 3D-style illustration: Connected purple spherical atoms with scientific bonds
 * representing a pharmaceutical molecule.
 */
@Composable
private fun Molecule3DScientificIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val cy = h * 0.5f

        // Elliptical scientific orbital guides
        rotate(degrees = -22f, pivot = Offset(cx, cy)) {
            drawOval(
                color = PrimaryPurple.copy(alpha = 0.18f),
                topLeft = Offset(cx - w * 0.44f, cy - h * 0.18f),
                size = Size(w * 0.88f, h * 0.36f),
                style = Stroke(width = 1.8.dp.toPx())
            )
        }
        rotate(degrees = 32f, pivot = Offset(cx, cy)) {
            drawOval(
                color = AccentMintStrong.copy(alpha = 0.28f),
                topLeft = Offset(cx - w * 0.40f, cy - h * 0.16f),
                size = Size(w * 0.80f, h * 0.32f),
                style = Stroke(width = 1.8.dp.toPx())
            )
        }

        // Aromatic ring + side substituents
        val atoms = listOf(
            Offset(cx, cy - h * 0.21f),           // 0 top
            Offset(cx + w * 0.19f, cy - h * 0.10f), // 1 top-right
            Offset(cx + w * 0.19f, cy + h * 0.12f), // 2 bottom-right
            Offset(cx, cy + h * 0.23f),           // 3 bottom
            Offset(cx - w * 0.19f, cy + h * 0.12f), // 4 bottom-left
            Offset(cx - w * 0.19f, cy - h * 0.10f), // 5 top-left
            Offset(cx + w * 0.36f, cy - h * 0.23f), // 6 side O
            Offset(cx - w * 0.36f, cy + h * 0.24f), // 7 side N
            Offset(cx, cy - h * 0.40f),           // 8 top substituent
            Offset(cx + w * 0.33f, cy + h * 0.28f)  // 9 bottom-right substituent
        )

        val bonds = listOf(
            Triple(0, 1, 2),
            Triple(1, 2, 1),
            Triple(2, 3, 2),
            Triple(3, 4, 1),
            Triple(4, 5, 2),
            Triple(5, 0, 1),
            Triple(1, 6, 1),
            Triple(4, 7, 1),
            Triple(0, 8, 1),
            Triple(2, 9, 1)
        )

        bonds.forEach { (aIdx, bIdx, order) ->
            val a = atoms[aIdx]
            val b = atoms[bIdx]
            val bondColor = PrimaryPurple.copy(alpha = 0.72f)
            if (order == 2) {
                val dx = b.x - a.x
                val dy = b.y - a.y
                val len = kotlin.math.sqrt(dx * dx + dy * dy).coerceAtLeast(1f)
                val ox = -dy / len * 3.2.dp.toPx()
                val oy = dx / len * 3.2.dp.toPx()
                drawLine(bondColor, Offset(a.x + ox, a.y + oy), Offset(b.x + ox, b.y + oy), strokeWidth = 2.6.dp.toPx(), cap = StrokeCap.Round)
                drawLine(bondColor, Offset(a.x - ox, a.y - oy), Offset(b.x - ox, b.y - oy), strokeWidth = 2.6.dp.toPx(), cap = StrokeCap.Round)
            } else {
                drawLine(bondColor, a, b, strokeWidth = 3.8.dp.toPx(), cap = StrokeCap.Round)
                drawLine(Color.White.copy(alpha = 0.45f), Offset(a.x - 1f, a.y - 1f), Offset(b.x - 1f, b.y - 1f), strokeWidth = 1.1.dp.toPx(), cap = StrokeCap.Round)
            }
        }

        // Draw center glow
        drawCircle(
            color = PrimaryPurple.copy(alpha = 0.08f),
            radius = w * 0.16f,
            center = Offset(cx, cy)
        )

        val atomSpecs = listOf(
            Pair(PrimaryPurple, w * 0.068f),
            Pair(Color(0xFF7955D5), w * 0.072f),
            Pair(PrimaryPurpleDark, w * 0.064f),
            Pair(PrimaryPurpleLight, w * 0.068f),
            Pair(Color(0xFF6A45C8), w * 0.072f),
            Pair(PrimaryPurple, w * 0.064f),
            Pair(AccentMintStrong, w * 0.056f),
            Pair(Color(0xFF9C7CEB), w * 0.058f),
            Pair(AccentMintStrong, w * 0.048f),
            Pair(PrimaryPurpleLight, w * 0.052f)
        )

        atoms.forEachIndexed { idx, center ->
            val (baseColor, r) = atomSpecs[idx]
            // Soft drop shadow
            drawCircle(
                color = PrimaryPurpleDark.copy(alpha = 0.18f),
                radius = r,
                center = Offset(center.x + 2.dp.toPx(), center.y + 4.dp.toPx())
            )
            // 3D sphere shading
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.94f), baseColor, baseColor.copy(alpha = 0.96f)),
                    center = Offset(center.x - r * 0.34f, center.y - r * 0.34f),
                    radius = r * 1.45f
                ),
                radius = r,
                center = center
            )
            // Crisp specular dot
            drawCircle(
                color = Color.White.copy(alpha = 0.72f),
                radius = r * 0.22f,
                center = Offset(center.x - r * 0.32f, center.y - r * 0.34f)
            )
        }
    }
}

/**
 * Custom 3D-style illustration: Purple analytics bar chart with trend line
 * and overlapping magnifying glass for SHAP / Explainable AI analysis.
 */
@Composable
private fun AnalyticsMagnifierIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Analytics card shadow
        drawRoundRect(
            color = PrimaryPurple.copy(alpha = 0.12f),
            topLeft = Offset(w * 0.08f, h * 0.17f),
            size = Size(w * 0.76f, h * 0.66f),
            cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx())
        )
        // White analytics card background
        drawRoundRect(
            color = Color.White,
            topLeft = Offset(w * 0.06f, h * 0.14f),
            size = Size(w * 0.76f, h * 0.66f),
            cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx())
        )
        drawRoundRect(
            color = PrimaryPurple.copy(alpha = 0.14f),
            topLeft = Offset(w * 0.06f, h * 0.14f),
            size = Size(w * 0.76f, h * 0.66f),
            cornerRadius = CornerRadius(18.dp.toPx(), 18.dp.toPx()),
            style = Stroke(width = 1.4.dp.toPx())
        )

        // Subtle horizontal chart gridlines
        for (i in 0..3) {
            val y = h * (0.28f + i * 0.13f)
            drawLine(
                color = BorderSubtle,
                start = Offset(w * 0.13f, y),
                end = Offset(w * 0.75f, y),
                strokeWidth = 1.2.dp.toPx()
            )
        }

        // Analytics bars (purple gradient + mint accent bar)
        val barHeights = listOf(0.22f, 0.36f, 0.28f, 0.45f, 0.34f)
        val barWidth = w * 0.075f
        val barGap = w * 0.045f
        val baseBottom = h * 0.71f
        val firstLeft = w * 0.16f

        val nodePoints = mutableListOf<Offset>()
        barHeights.forEachIndexed { idx, frac ->
            val left = firstLeft + idx * (barWidth + barGap)
            val bh = h * frac
            val top = baseBottom - bh
            val brush = if (idx == 3) {
                Brush.verticalGradient(listOf(AccentMintStrong, Color(0xFF4CC6B5)))
            } else {
                Brush.verticalGradient(listOf(Color(0xFF8C6CE2), PrimaryPurple))
            }
            drawRoundRect(
                brush = brush,
                topLeft = Offset(left, top),
                size = Size(barWidth, bh),
                cornerRadius = CornerRadius(7.dp.toPx(), 7.dp.toPx())
            )
            nodePoints.add(Offset(left + barWidth / 2f, top - h * 0.03f))
        }

        // Smooth trend line linking bar tops
        val trendPath = Path().apply {
            nodePoints.forEachIndexed { idx, pt ->
                if (idx == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
            }
        }
        drawPath(
            path = trendPath,
            color = PrimaryPurpleDark.copy(alpha = 0.65f),
            style = Stroke(width = 2.2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
        nodePoints.forEach { pt ->
            drawCircle(Color.White, radius = 4.5.dp.toPx(), center = pt)
            drawCircle(PrimaryPurple, radius = 3.dp.toPx(), center = pt)
        }

        // Overlapping 3D Magnifying Glass
        val lensCenter = Offset(w * 0.66f, h * 0.56f)
        val lensRadius = w * 0.165f

        // Handle shadow + handle
        val handleStart = Offset(lensCenter.x + lensRadius * 0.68f, lensCenter.y + lensRadius * 0.68f)
        val handleEnd = Offset(w * 0.92f, h * 0.87f)
        drawLine(
            color = PrimaryPurpleDark.copy(alpha = 0.25f),
            start = Offset(handleStart.x + 2f, handleStart.y + 4f),
            end = Offset(handleEnd.x + 2f, handleEnd.y + 4f),
            strokeWidth = 13.dp.toPx(),
            cap = StrokeCap.Round
        )
        drawLine(
            brush = Brush.linearGradient(listOf(PrimaryPurpleDark, PrimaryPurple, OnboardingButtonEnd)),
            start = handleStart,
            end = handleEnd,
            strokeWidth = 11.dp.toPx(),
            cap = StrokeCap.Round
        )
        // Collar ring on handle
        drawCircle(
            color = AccentMint,
            radius = 5.5.dp.toPx(),
            center = Offset(
                handleStart.x + (handleEnd.x - handleStart.x) * 0.16f,
                handleStart.y + (handleEnd.y - handleStart.y) * 0.16f
            )
        )

        // Lens glass fill
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White.copy(alpha = 0.72f), AccentMint.copy(alpha = 0.48f)),
                center = Offset(lensCenter.x - lensRadius * 0.28f, lensCenter.y - lensRadius * 0.28f),
                radius = lensRadius * 1.4f
            ),
            radius = lensRadius,
            center = lensCenter
        )
        // Diagonal glass reflection sheen
        drawLine(
            color = Color.White.copy(alpha = 0.82f),
            start = Offset(lensCenter.x - lensRadius * 0.48f, lensCenter.y - lensRadius * 0.14f),
            end = Offset(lensCenter.x - lensRadius * 0.12f, lensCenter.y - lensRadius * 0.50f),
            strokeWidth = 4.dp.toPx(),
            cap = StrokeCap.Round
        )
        // Lens outer rim
        drawCircle(
            color = PrimaryPurpleDark.copy(alpha = 0.2f),
            radius = lensRadius + 2.dp.toPx(),
            center = Offset(lensCenter.x + 2f, lensCenter.y + 4f),
            style = Stroke(width = 6.dp.toPx())
        )
        drawCircle(
            brush = Brush.linearGradient(listOf(PrimaryPurple, OnboardingButtonEnd)),
            radius = lensRadius,
            center = lensCenter,
            style = Stroke(width = 6.dp.toPx())
        )
    }
}

@Preview(name = "Onboarding 1 - Discover", device = Devices.PHONE, showSystemUi = true)
@Composable
private fun OnboardingFlowPage1Preview() {
    MolecuLensAiTheme {
        OnboardingFlow(onFinishedToLogin = {}, initialPage = 0)
    }
}

@Preview(name = "Onboarding 2 - 3D View", device = Devices.PHONE, showSystemUi = true)
@Composable
private fun OnboardingFlowPage2Preview() {
    MolecuLensAiTheme {
        OnboardingFlow(onFinishedToLogin = {}, initialPage = 1)
    }
}

@Preview(name = "Onboarding 3 - AI Predictions", device = Devices.PHONE, showSystemUi = true)
@Composable
private fun OnboardingFlowPage3Preview() {
    MolecuLensAiTheme {
        OnboardingFlow(onFinishedToLogin = {}, initialPage = 2)
    }
}
