
package com.example.moleculensai

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SplashScreen() {

    val navy = Color(0xFF142D4B)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(navy)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.weight(1f))

        // App icon
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(
                    Color(0xFF16C5B1),
                    RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("◉", color = navy, fontSize = 23.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Molecular illustration
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(
                    Color(0xFF203B60),
                    RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .padding(12.dp)
            ) {

                val w = size.width
                val h = size.height

                val points = listOf(
                    Offset(w * .20f, h * .50f),
                    Offset(w * .32f, h * .22f),
                    Offset(w * .50f, h * .12f),
                    Offset(w * .68f, h * .35f),
                    Offset(w * .62f, h * .65f),
                    Offset(w * .42f, h * .75f),
                    Offset(w * .82f, h * .12f),
                    Offset(w * .86f, h * .55f),
                    Offset(w * .72f, h * .82f)
                )

                val connections = listOf(
                    0 to 1, 1 to 2, 2 to 3,
                    3 to 4, 4 to 5, 5 to 0,
                    3 to 6, 4 to 7, 4 to 8
                )

                connections.forEach { (a, b) ->
                    drawLine(
                        Color(0xFFD7E6F4),
                        points[a],
                        points[b],
                        strokeWidth = 2.dp.toPx()
                    )
                }

                val colors = listOf(
                    Color(0xFF16C5B1),
                    Color(0xFF9B83D4),
                    Color(0xFF16C5B1),
                    Color(0xFF9B83D4),
                    Color(0xFF16C5B1),
                    Color(0xFF9B83D4),
                    Color(0xFFE87980),
                    Color(0xFFE87980),
                    Color(0xFFE87980)
                )

                points.forEachIndexed { index, point ->
                    drawCircle(
                        color = colors[index],
                        radius = 8.dp.toPx(),
                        center = point
                    )

                    drawCircle(
                        color = Color.White,
                        radius = 8.dp.toPx(),
                        center = point,
                        style = Stroke(1.dp.toPx())
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "MolecuLens AI",
            color = Color.White,
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Discover Smarter. Predict Safer.",
            color = Color(0xFFD9E3F1),
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "DRUG DISCOVERY RESEARCH ASSISTANT",
            color = Color(0xFFB8C8DA),
            fontSize = 9.sp,
            letterSpacing = 1.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.weight(1.2f))
    }
}
