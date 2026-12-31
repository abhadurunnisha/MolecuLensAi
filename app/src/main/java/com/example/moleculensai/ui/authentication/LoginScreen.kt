package com.example.moleculensai.ui.authentication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.components.MolecuLensLogoBadge
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.BackgroundWhite
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.ErrorRoseBg
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary
import com.example.moleculensai.utils.Validators

private val LoginGradientEnd = Color(0xFF7955D5)

/**
 * Screen 06 — Login Screen
 *
 * Authenticates researchers through the ViewModel/repository layer without hardcoded credentials.
 * Ready to back with Firebase Authentication or the FastAPI `/auth/login` endpoint inside
 * `MolecuLensRepository.loginUser(...)`.
 */
@Composable
fun LoginScreen(
    errorMessage: String?,
    isLoading: Boolean = false,
    rememberMe: Boolean = false,
    rememberedEmail: String = "",
    onRememberMeChange: (Boolean) -> Unit = {},
    onClearError: () -> Unit = {},
    onLogin: (email: String, password: String) -> Unit,
    onForgotPassword: () -> Unit,
    onNavigateToSignUp: () -> Unit,
    onNavigateToAdminLogin: (() -> Unit)? = null,
    onBack: () -> Unit
) {
    var email by rememberSaveable { mutableStateOf(rememberedEmail) }
    var password by rememberSaveable { mutableStateOf("") }
    var showPassword by rememberSaveable { mutableStateOf(false) }
    var localRememberMe by rememberSaveable { mutableStateOf(rememberMe) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(rememberedEmail) {
        if (email.isBlank() && rememberedEmail.isNotBlank()) {
            email = rememberedEmail
        }
    }

    LaunchedEffect(rememberMe) {
        localRememberMe = rememberMe
    }

    fun submitLogin() {
        if (isLoading) return
        val trimmedEmail = email.trim()
        var valid = true

        if (trimmedEmail.isEmpty()) {
            emailError = "Please enter your registered email address."
            valid = false
        } else if (!Validators.isValidEmail(trimmedEmail)) {
            emailError = "Please enter a valid email address."
            valid = false
        } else {
            emailError = null
        }

        if (password.isEmpty()) {
            passwordError = "Please enter your password."
            valid = false
        } else if (!Validators.isValidPassword(password)) {
            passwordError = "Password must be at least 6 characters."
            valid = false
        } else {
            passwordError = null
        }

        if (valid) {
            keyboardController?.hide()
            onClearError()
            onLogin(trimmedEmail, password)
        }
    }

    val inputColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = BackgroundWhite,
        unfocusedContainerColor = BackgroundWhite,
        errorContainerColor = BackgroundWhite,
        focusedBorderColor = PrimaryPurple,
        unfocusedBorderColor = BorderSubtle,
        errorBorderColor = ErrorRose,
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        cursorColor = PrimaryPurple
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        // ==================== TOP BAR WITH BACK BUTTON ====================
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                enabled = !isLoading,
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardLightGrey)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
        }

        // ==================== SCROLLABLE CONTENT ====================
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 22.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // ==================== BRAND HEADER SECTION ====================
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = SecondaryLavender.copy(alpha = 0.55f),
                border = BorderStroke(1.dp, PrimaryPurple.copy(alpha = 0.1f)),
                shadowElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MolecuLensLogoBadge(
                        size = 54.dp,
                        containerColor = PrimaryPurple,
                        iconTint = Color.White
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "MolecuLens AI",
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Drug Discovery Research Assistant",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = PrimaryPurple,
                                fontWeight = FontWeight.Medium
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(AccentMint),
                        contentAlignment = Alignment.Center
                    ) {
                        CompactMoleculeIllustration(modifier = Modifier.size(44.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            // ==================== WELCOME SECTION ====================
            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.headlineLarge.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp
                )
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Login to continue your research work.",
                style = MaterialTheme.typography.bodyLarge.copy(
                    color = TextSecondary
                )
            )

            Spacer(modifier = Modifier.height(22.dp))

            // ==================== LOGIN FORM CARD ====================
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = CardLightGrey,
                border = BorderStroke(1.dp, BorderSubtle),
                shadowElevation = 2.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    // Backend / invalid credentials error banner
                    AnimatedVisibility(
                        visible = !errorMessage.isNullOrBlank(),
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            shape = RoundedCornerShape(14.dp),
                            color = ErrorRoseBg,
                            border = BorderStroke(1.dp, ErrorRose.copy(alpha = 0.35f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ErrorOutline,
                                    contentDescription = null,
                                    tint = ErrorRose,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = errorMessage.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = ErrorRose,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    }

                    // Email Address Field
                    Text(
                        text = "Email Address",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            if (emailError != null) emailError = null
                            if (!errorMessage.isNullOrBlank()) onClearError()
                        },
                        enabled = !isLoading,
                        placeholder = {
                            Text(
                                text = "Enter your registered email",
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Email,
                                contentDescription = null,
                                tint = if (emailError != null) ErrorRose else PrimaryPurple
                            )
                        },
                        isError = emailError != null,
                        supportingText = emailError?.let { msg ->
                            {
                                Text(
                                    text = msg,
                                    style = MaterialTheme.typography.bodySmall.copy(color = ErrorRose)
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusManager.moveFocus(FocusDirection.Down) }
                        ),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = inputColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Password Field
                    Text(
                        text = "Password",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            if (passwordError != null) passwordError = null
                            if (!errorMessage.isNullOrBlank()) onClearError()
                        },
                        enabled = !isLoading,
                        placeholder = {
                            Text(
                                text = "Enter your password",
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Lock,
                                contentDescription = null,
                                tint = if (passwordError != null) ErrorRose else PrimaryPurple
                            )
                        },
                        trailingIcon = {
                            IconButton(
                                onClick = { showPassword = !showPassword },
                                enabled = !isLoading
                            ) {
                                Icon(
                                    imageVector = if (showPassword) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showPassword) "Hide password" else "Show password",
                                    tint = TextSecondary
                                )
                            }
                        },
                        isError = passwordError != null,
                        supportingText = passwordError?.let { msg ->
                            {
                                Text(
                                    text = msg,
                                    style = MaterialTheme.typography.bodySmall.copy(color = ErrorRose)
                                )
                            }
                        },
                        visualTransformation = if (showPassword) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = { submitLogin() }
                        ),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = inputColors,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Remember Me & Forgot Password row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(enabled = !isLoading) {
                                    val next = !localRememberMe
                                    localRememberMe = next
                                    onRememberMeChange(next)
                                }
                                .padding(end = 6.dp)
                        ) {
                            Checkbox(
                                checked = localRememberMe,
                                onCheckedChange = { checked ->
                                    localRememberMe = checked
                                    onRememberMeChange(checked)
                                },
                                enabled = !isLoading,
                                colors = CheckboxDefaults.colors(
                                    checkedColor = PrimaryPurple,
                                    uncheckedColor = TextSecondary,
                                    checkmarkColor = Color.White
                                )
                            )
                            Text(
                                text = "Remember Me",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Medium
                                )
                            )
                        }

                        Text(
                            text = "Forgot Password?",
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = PrimaryPurple,
                                fontWeight = FontWeight.SemiBold
                            ),
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable(enabled = !isLoading, onClick = onForgotPassword)
                                .padding(horizontal = 4.dp, vertical = 6.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Gradient Login Button with press animation & loading indicator
                    GradientLoginButton(
                        text = "Login",
                        isLoading = isLoading,
                        onClick = ::submitLogin
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ==================== BOTTOM SECTION ====================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
                )
                Text(
                    text = "Create Account",
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = PrimaryPurple,
                        fontWeight = FontWeight.Bold
                    ),
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(enabled = !isLoading, onClick = onNavigateToSignUp)
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }

            if (onNavigateToAdminLogin != null) {
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(50))
                        .background(SecondaryLavender.copy(alpha = 0.65f))
                        .clickable(enabled = !isLoading, onClick = onNavigateToAdminLogin)
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AdminPanelSettings,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Administrator Portal",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = PrimaryPurple,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Shield,
                    contentDescription = null,
                    tint = AccentMintStrong,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Verified researcher authentication • SHA-256 protected",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun GradientLoginButton(
    text: String,
    isLoading: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed && !isLoading) 0.97f else 1f,
        label = "login_button_scale"
    )

    val gradientBrush = Brush.horizontalGradient(
        colors = listOf(PrimaryPurple, LoginGradientEnd)
    )

    Button(
        onClick = onClick,
        enabled = !isLoading,
        interactionSource = interactionSource,
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            contentColor = Color.White,
            disabledContentColor = Color.White.copy(alpha = 0.9f)
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 3.dp,
            pressedElevation = 1.dp,
            disabledElevation = 0.dp
        ),
        contentPadding = PaddingValues(0.dp),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
            .scale(scale)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = gradientBrush,
                    alpha = if (isLoading) 0.8f else 1f,
                    shape = RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (isLoading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.5.dp,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Signing in...",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp
                        )
                    )
                }
            } else {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        letterSpacing = 0.3.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun CompactMoleculeIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val center = Offset(w * 0.48f, h * 0.50f)
        val topLeft = Offset(w * 0.24f, h * 0.26f)
        val topRight = Offset(w * 0.78f, h * 0.24f)
        val bottomLeft = Offset(w * 0.20f, h * 0.74f)
        val bottomRight = Offset(w * 0.76f, h * 0.76f)
        val ringSide = Offset(w * 0.88f, h * 0.50f)

        val bondColor = PrimaryPurple.copy(alpha = 0.48f)
        val stroke = w * 0.055f

        drawLine(bondColor, center, topLeft, strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(bondColor, center, topRight, strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(bondColor, center, bottomLeft, strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(bondColor, center, bottomRight, strokeWidth = stroke, cap = StrokeCap.Round)
        drawLine(bondColor, topRight, ringSide, strokeWidth = stroke * 0.85f, cap = StrokeCap.Round)
        drawLine(bondColor, bottomRight, ringSide, strokeWidth = stroke * 0.85f, cap = StrokeCap.Round)

        // Subtle outer ring highlight on center atom
        drawCircle(color = Color.White.copy(alpha = 0.85f), radius = w * 0.145f, center = center)
        drawCircle(color = PrimaryPurple, radius = w * 0.11f, center = center)

        drawCircle(color = AccentMintStrong, radius = w * 0.085f, center = topLeft)
        drawCircle(color = PrimaryPurple.copy(alpha = 0.85f), radius = w * 0.08f, center = topRight)
        drawCircle(color = ErrorRose.copy(alpha = 0.85f), radius = w * 0.07f, center = bottomLeft)
        drawCircle(color = AccentMintStrong, radius = w * 0.075f, center = bottomRight)
        drawCircle(color = Color.White, radius = w * 0.068f, center = ringSide)
        drawCircle(color = PrimaryPurple.copy(alpha = 0.6f), radius = w * 0.045f, center = ringSide)
    }
}
