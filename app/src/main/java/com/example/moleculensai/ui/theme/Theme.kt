package com.example.moleculensai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MolecuLensLightColorScheme = lightColorScheme(
    primary = PrimaryPurple,
    onPrimary = Color.White,
    primaryContainer = SecondaryLavender,
    onPrimaryContainer = PrimaryPurpleDark,
    secondary = AccentMintStrong,
    onSecondary = Color.White,
    secondaryContainer = AccentMint,
    onSecondaryContainer = TextPrimary,
    tertiary = PrimaryPurpleLight,
    onTertiary = Color.White,
    background = BackgroundWhite,
    onBackground = TextPrimary,
    surface = BackgroundWhite,
    onSurface = TextPrimary,
    surfaceVariant = CardLightGrey,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    outlineVariant = BorderSubtle,
    error = ErrorRose,
    onError = Color.White,
    errorContainer = ErrorRoseBg,
    onErrorContainer = ErrorRose
)

@Composable
fun MolecuLensAiTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MolecuLensLightColorScheme,
        typography = Typography,
        content = content
    )
}
