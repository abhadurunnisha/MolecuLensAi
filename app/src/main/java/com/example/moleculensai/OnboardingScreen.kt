
package com.example.moleculensai

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Colour palette
private val Navy = Color(0xFF142D4B)
private val Teal = Color(0xFF16B9A8)
private val Grey = Color(0xFF788496)
private val Background = Color(0xFFFAFAFE)

@Composable
fun OnboardingScreen(
    onNext: () -> Unit = {},
    onLogin: () -> Unit = {},
    onSignUp: () -> Unit = {}
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(horizontal = 24.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        // Research workflow heading
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "RESEARCH WORKFLOW",
                color = Color(0xFF579C92),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = "|  01",
                color = Color(0xFF9AA3B2),
                fontSize = 11.sp
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Illustration card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.95f)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFE1F5F0),
                            Color(0xFFEAE9F9),
                            Color(0xFFF0ECFC)
                        )
                    ),
                    shape = RoundedCornerShape(22.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Box(
                modifier = Modifier
                    .size(105.dp)
                    .background(
                        Color.White.copy(alpha = 0.85f),
                        RoundedCornerShape(24.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                FlaskIllustration(
                    modifier = Modifier.size(65.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Main heading
        Text(
            text = "Discover\npotential drugs",
            color = Navy,
            fontSize = 29.sp,
            lineHeight = 36.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Description
        Text(
            text = "Explore AI-assisted analysis for drug activity\nand toxicity prediction.",
            color = Grey,
            fontSize = 13.sp,
            lineHeight = 21.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Page indicators
        Row(
            horizontalArrangement = Arrangement.spacedBy(7.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .width(23.dp)
                    .height(5.dp)
                    .background(Teal, CircleShape)
            )

            repeat(2) {
                Box(
                    modifier = Modifier
                        .size(5.dp)
                        .background(
                            Color(0xFFD9DCE5),
                            CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.weight(0.55f))

        // Next button
        Button(
            onClick = onNext,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Navy
            )
        ) {

            Text(
                text = "Next",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Login and signup
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Log In",
                color = Teal,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    onLogin()
                }
            )

            Text(
                text = "  •  ",
                color = Grey,
                fontSize = 13.sp
            )

            Text(
                text = "Sign Up",
                color = Teal,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.clickable {
                    onSignUp()
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}


// Chemistry flask illustration
@Composable
fun FlaskIllustration(
    modifier: Modifier = Modifier
) {

    Canvas(modifier = modifier) {

        val w = size.width
        val h = size.height

        // Flask outline
        val flaskPath = Path().apply {

            moveTo(w * 0.40f, h * 0.08f)
            lineTo(w * 0.60f, h * 0.08f)

            moveTo(w * 0.45f, h * 0.08f)
            lineTo(w * 0.45f, h * 0.43f)

            lineTo(w * 0.18f, h * 0.84f)

            quadraticTo(
                w * 0.13f,
                h * 0.96f,
                w * 0.30f,
                h * 0.96f
            )

            lineTo(w * 0.70f, h * 0.96f)

            quadraticTo(
                w * 0.87f,
                h * 0.96f,
                w * 0.82f,
                h * 0.84f
            )

            lineTo(w * 0.55f, h * 0.43f)
            lineTo(w * 0.55f, h * 0.08f)
        }

        drawPath(
            path = flaskPath,
            color = Navy,
            style = Stroke(width = 2.5.dp.toPx())
        )

        // Liquid inside flask
        val liquidPath = Path().apply {

            moveTo(w * 0.31f, h * 0.70f)
            lineTo(w * 0.69f, h * 0.70f)
            lineTo(w * 0.80f, h * 0.86f)

            quadraticTo(
                w * 0.84f,
                h * 0.93f,
                w * 0.70f,
                h * 0.93f
            )

            lineTo(w * 0.30f, h * 0.93f)

            quadraticTo(
                w * 0.16f,
                h * 0.93f,
                w * 0.20f,
                h * 0.86f
            )

            close()
        }

        drawPath(
            path = liquidPath,
            color = Color(0xFFB8E9DF)
        )

        // Flask bubbles
        drawCircle(
            color = Teal,
            radius = 2.5.dp.toPx(),
            center = Offset(w * 0.42f, h * 0.60f)
        )

        drawCircle(
            color = Color(0xFF9B83D4),
            radius = 2.dp.toPx(),
            center = Offset(w * 0.60f, h * 0.54f)
        )
    }
}
