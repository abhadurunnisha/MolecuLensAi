package com.example.moleculensai.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moleculensai.model.Molecule3D
import com.example.moleculensai.model.ShapFeature
import com.example.moleculensai.ui.theme.AccentMint
import com.example.moleculensai.ui.theme.AccentMintStrong
import com.example.moleculensai.ui.theme.AtomCarbon
import com.example.moleculensai.ui.theme.AtomChlorine
import com.example.moleculensai.ui.theme.AtomFluorine
import com.example.moleculensai.ui.theme.AtomHydrogen
import com.example.moleculensai.ui.theme.AtomNitrogen
import com.example.moleculensai.ui.theme.AtomOxygen
import com.example.moleculensai.ui.theme.AtomSulfur
import com.example.moleculensai.ui.theme.BorderSubtle
import com.example.moleculensai.ui.theme.CardLightGrey
import com.example.moleculensai.ui.theme.ErrorRose
import com.example.moleculensai.ui.theme.PrimaryPurple
import com.example.moleculensai.ui.theme.PrimaryPurpleLight
import com.example.moleculensai.ui.theme.SecondaryLavender
import com.example.moleculensai.ui.theme.SuccessGreen
import com.example.moleculensai.ui.theme.TextPrimary
import com.example.moleculensai.ui.theme.TextSecondary
import com.example.moleculensai.ui.theme.WarningOrange
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

fun atomColor(element: String): Color = when (element.uppercase()) {
    "O" -> AtomOxygen
    "N" -> AtomNitrogen
    "H" -> AtomHydrogen
    "S" -> AtomSulfur
    "F" -> AtomFluorine
    "CL" -> AtomChlorine
    else -> AtomCarbon
}

@Composable
fun MolecularNetworkIllustration(
    modifier: Modifier = Modifier,
    nodePrimary: Color = AccentMint,
    nodeSecondary: Color = PrimaryPurpleLight,
    lineColor: Color = Color.White.copy(alpha = 0.55f)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val nodes = listOf(
            Offset(w * 0.16f, h * 0.52f),
            Offset(w * 0.30f, h * 0.22f),
            Offset(w * 0.50f, h * 0.14f),
            Offset(w * 0.68f, h * 0.34f),
            Offset(w * 0.60f, h * 0.68f),
            Offset(w * 0.38f, h * 0.78f),
            Offset(w * 0.84f, h * 0.16f),
            Offset(w * 0.88f, h * 0.56f),
            Offset(w * 0.72f, h * 0.86f)
        )
        val bonds = listOf(
            0 to 1, 1 to 2, 2 to 3, 3 to 4, 4 to 5, 5 to 0,
            1 to 5, 3 to 6, 4 to 7, 4 to 8, 6 to 7
        )
        bonds.forEach { (a, b) ->
            drawLine(
                color = lineColor,
                start = nodes[a],
                end = nodes[b],
                strokeWidth = 2.4.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
        val palette = listOf(
            nodePrimary, nodeSecondary, nodePrimary, nodeSecondary,
            AccentMintStrong, nodeSecondary, ErrorRose, WarningOrange, nodePrimary
        )
        nodes.forEachIndexed { i, p ->
            drawCircle(
                color = palette[i].copy(alpha = 0.28f),
                radius = 15.dp.toPx(),
                center = p
            )
            drawCircle(
                color = palette[i],
                radius = 8.5.dp.toPx(),
                center = p
            )
            drawCircle(
                color = Color.White,
                radius = 8.5.dp.toPx(),
                center = p,
                style = Stroke(width = 1.6.dp.toPx())
            )
        }
    }
}

@Composable
fun ChemistryFlaskIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val liquid = Path().apply {
            moveTo(w * 0.31f, h * 0.60f)
            quadraticTo(w * 0.50f, h * 0.54f, w * 0.69f, h * 0.60f)
            lineTo(w * 0.82f, h * 0.85f)
            quadraticTo(w * 0.86f, h * 0.94f, w * 0.72f, h * 0.94f)
            lineTo(w * 0.28f, h * 0.94f)
            quadraticTo(w * 0.14f, h * 0.94f, w * 0.18f, h * 0.85f)
            close()
        }
        drawPath(
            path = liquid,
            brush = Brush.verticalGradient(listOf(AccentMint, PrimaryPurpleLight.copy(alpha = 0.45f)))
        )

        val outline = Path().apply {
            moveTo(w * 0.36f, h * 0.08f)
            lineTo(w * 0.64f, h * 0.08f)
            moveTo(w * 0.42f, h * 0.08f)
            lineTo(w * 0.42f, h * 0.40f)
            lineTo(w * 0.17f, h * 0.84f)
            quadraticTo(w * 0.12f, h * 0.94f, w * 0.28f, h * 0.94f)
            lineTo(w * 0.72f, h * 0.94f)
            quadraticTo(w * 0.88f, h * 0.94f, w * 0.83f, h * 0.84f)
            lineTo(w * 0.58f, h * 0.40f)
            lineTo(w * 0.58f, h * 0.08f)
        }
        drawPath(
            path = outline,
            color = PrimaryPurple,
            style = Stroke(width = 3.2.dp.toPx(), cap = StrokeCap.Round)
        )

        // Floating molecular bubbles
        drawCircle(AccentMintStrong, radius = 5.dp.toPx(), center = Offset(w * 0.44f, h * 0.73f))
        drawCircle(PrimaryPurple, radius = 4.dp.toPx(), center = Offset(w * 0.58f, h * 0.80f))
        drawCircle(PrimaryPurpleLight, radius = 3.5.dp.toPx(), center = Offset(w * 0.52f, h * 0.46f))
        drawCircle(AccentMintStrong, radius = 2.5.dp.toPx(), center = Offset(w * 0.47f, h * 0.30f))
    }
}

@Composable
fun Molecule3DIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f

        // Orbit rings
        drawOval(
            color = PrimaryPurple.copy(alpha = 0.22f),
            topLeft = Offset(cx - w * 0.38f, cy - h * 0.16f),
            size = Size(w * 0.76f, h * 0.32f),
            style = Stroke(width = 2.dp.toPx())
        )
        drawOval(
            color = AccentMintStrong.copy(alpha = 0.30f),
            topLeft = Offset(cx - w * 0.24f, cy - h * 0.36f),
            size = Size(w * 0.48f, h * 0.72f),
            style = Stroke(width = 2.dp.toPx())
        )

        val p = listOf(
            Offset(cx, cy),
            Offset(cx - w * 0.24f, cy - h * 0.16f),
            Offset(cx + w * 0.25f, cy - h * 0.14f),
            Offset(cx - w * 0.18f, cy + h * 0.24f),
            Offset(cx + w * 0.22f, cy + h * 0.22f),
            Offset(cx, cy - h * 0.30f)
        )
        val bonds = listOf(0 to 1, 0 to 2, 0 to 3, 0 to 4, 1 to 5, 2 to 5)
        bonds.forEach { (a, b) ->
            drawLine(
                color = PrimaryPurple.copy(alpha = 0.7f),
                start = p[a],
                end = p[b],
                strokeWidth = 3.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
        val colors = listOf(PrimaryPurple, AccentMintStrong, ErrorRose, WarningOrange, PrimaryPurpleLight, AccentMintStrong)
        val radii = listOf(18.dp, 12.dp, 13.dp, 11.dp, 12.dp, 9.dp)
        p.forEachIndexed { idx, pt ->
            val r = radii[idx].toPx()
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White, colors[idx]),
                    center = Offset(pt.x - r * 0.3f, pt.y - r * 0.3f),
                    radius = r * 1.4f
                ),
                radius = r,
                center = pt
            )
        }
    }
}

@Composable
fun AiAnalyticsIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val centerY = h * 0.50f

        // Center axis for SHAP bars
        drawLine(
            color = TextSecondary.copy(alpha = 0.35f),
            start = Offset(w * 0.50f, h * 0.10f),
            end = Offset(w * 0.50f, h * 0.90f),
            strokeWidth = 2.dp.toPx()
        )
        val bars = listOf(0.36f, -0.24f, 0.28f, -0.32f, 0.18f)
        val barHeight = h * 0.10f
        val gap = h * 0.055f
        val startY = h * 0.16f

        bars.forEachIndexed { idx, frac ->
            val top = startY + idx * (barHeight + gap)
            val color = if (frac >= 0) SuccessGreen else ErrorRose
            val barW = w * abs(frac)
            val left = if (frac >= 0) w * 0.50f else w * 0.50f - barW
            drawRoundRect(
                color = color,
                topLeft = Offset(left, top),
                size = Size(barW, barHeight),
                cornerRadius = CornerRadius(10.dp.toPx(), 10.dp.toPx())
            )
        }

        // Small highlight pulse
        drawCircle(
            color = PrimaryPurple.copy(alpha = 0.12f),
            radius = 22.dp.toPx(),
            center = Offset(w * 0.50f, centerY)
        )
    }
}

@Composable
fun Structure2DPreview(
    smiles: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    listOf(SecondaryLavender.copy(alpha = 0.65f), AccentMint.copy(alpha = 0.55f))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            val w = size.width
            val h = size.height
            val cx = w * 0.48f
            val cy = h * 0.52f
            val r = minOf(w, h) * 0.29f

            // Primary benzene hexagon
            val hex = (0 until 6).map { i ->
                val a = Math.toRadians((i * 60 - 30).toDouble()).toFloat()
                Offset(cx + cos(a) * r, cy + sin(a) * r)
            }
            for (i in 0 until 6) {
                drawLine(
                    color = PrimaryPurple,
                    start = hex[i],
                    end = hex[(i + 1) % 6],
                    strokeWidth = 2.6.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
            // Inner aromaticity circle
            drawCircle(
                color = PrimaryPurple.copy(alpha = 0.45f),
                radius = r * 0.56f,
                center = Offset(cx, cy),
                style = Stroke(width = 1.6.dp.toPx())
            )

            // Side chains derived deterministically from SMILES
            val hasOxygen = smiles.contains("O", ignoreCase = true)
            val hasNitrogen = smiles.contains("N", ignoreCase = true)
            val hasHalogen = smiles.contains("F") || smiles.contains("Cl")

            val ext1 = Offset(hex[0].x + r * 0.85f, hex[0].y - r * 0.4f)
            drawLine(PrimaryPurple, hex[0], ext1, strokeWidth = 2.4.dp.toPx())
            drawCircle(if (hasOxygen) AtomOxygen else AtomCarbon, radius = 6.dp.toPx(), center = ext1)

            val ext2 = Offset(hex[3].x - r * 0.82f, hex[3].y + r * 0.32f)
            drawLine(PrimaryPurple, hex[3], ext2, strokeWidth = 2.4.dp.toPx())
            drawCircle(if (hasNitrogen) AtomNitrogen else AtomCarbon, radius = 6.dp.toPx(), center = ext2)

            if (smiles.length > 16 || hasHalogen) {
                val ext3 = Offset(hex[1].x + r * 0.65f, hex[1].y + r * 0.55f)
                drawLine(PrimaryPurple, hex[1], ext3, strokeWidth = 2.2.dp.toPx())
                drawCircle(if (hasHalogen) AtomFluorine else AccentMintStrong, radius = 5.5.dp.toPx(), center = ext3)
            }
        }
    }
}

@Composable
fun InteractiveMolecule3DCanvas(
    molecule: Molecule3D,
    yawDegrees: Float,
    pitchDegrees: Float,
    zoom: Float,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val scale = (minOf(size.width, size.height) * 0.145f) * zoom

        val yaw = Math.toRadians(yawDegrees.toDouble())
        val pitch = Math.toRadians(pitchDegrees.toDouble())

        data class Projected(val x: Float, val y: Float, val z: Float, val element: String, val index: Int)

        val projected = molecule.atoms.mapIndexed { idx, atom ->
            // Rotate around Y axis
            val rx = atom.x * cos(yaw).toFloat() - atom.z * sin(yaw).toFloat()
            val rz1 = atom.x * sin(yaw).toFloat() + atom.z * cos(yaw).toFloat()
            // Rotate around X axis
            val ry = atom.y * cos(pitch).toFloat() - rz1 * sin(pitch).toFloat()
            val rz = atom.y * sin(pitch).toFloat() + rz1 * cos(pitch).toFloat()

            val perspective = 5.5f / (5.5f - rz * 0.5f)
            Projected(
                x = cx + rx * scale * perspective,
                y = cy + ry * scale * perspective,
                z = rz,
                element = atom.element,
                index = idx
            )
        }

        // Draw bonds back-to-front
        val sortedBonds = molecule.bonds.sortedBy { (projected[it.from].z + projected[it.to].z) / 2f }
        sortedBonds.forEach { bond ->
            val a = projected[bond.from]
            val b = projected[bond.to]
            val bondColor = PrimaryPurple.copy(alpha = 0.65f)
            if (bond.order == 2) {
                val dx = b.x - a.x
                val dy = b.y - a.y
                val len = kotlin.math.sqrt(dx * dx + dy * dy).coerceAtLeast(1f)
                val ox = -dy / len * 3.2.dp.toPx()
                val oy = dx / len * 3.2.dp.toPx()
                drawLine(bondColor, Offset(a.x + ox, a.y + oy), Offset(b.x + ox, b.y + oy), strokeWidth = 2.dp.toPx())
                drawLine(bondColor, Offset(a.x - ox, a.y - oy), Offset(b.x - ox, b.y - oy), strokeWidth = 2.dp.toPx())
            } else {
                drawLine(bondColor, Offset(a.x, a.y), Offset(b.x, b.y), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
            }
        }

        // Draw atoms back-to-front with sphere shading
        projected.sortedBy { it.z }.forEach { atom ->
            val baseColor = atomColor(atom.element)
            val baseRadius = when (atom.element) {
                "H" -> 9.dp
                "F", "Cl" -> 14.dp
                "O", "N" -> 15.dp
                else -> 13.dp
            }
            val depthFactor = (1f + atom.z * 0.14f).coerceIn(0.75f, 1.35f)
            val r = (baseRadius.toPx() * depthFactor * zoom.coerceIn(0.7f, 1.6f))

            drawCircle(
                color = baseColor.copy(alpha = 0.20f),
                radius = r * 1.25f,
                center = Offset(atom.x, atom.y)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.92f), baseColor),
                    center = Offset(atom.x - r * 0.30f, atom.y - r * 0.30f),
                    radius = r * 1.45f
                ),
                radius = r,
                center = Offset(atom.x, atom.y)
            )
        }
    }
}

@Composable
fun FingerprintBitGrid(
    bits: List<Boolean>,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(CardLightGrey)
            .padding(10.dp)
    ) {
        val cols = 16
        val rows = (bits.size + cols - 1) / cols
        val cellW = size.width / cols
        val cellH = size.height / rows
        val gap = 2.dp.toPx()

        bits.forEachIndexed { idx, active ->
            val r = idx / cols
            val c = idx % cols
            drawRoundRect(
                color = if (active) PrimaryPurple else BorderSubtle.copy(alpha = 0.8f),
                topLeft = Offset(c * cellW + gap, r * cellH + gap),
                size = Size((cellW - gap * 2).coerceAtLeast(2f), (cellH - gap * 2).coerceAtLeast(2f)),
                cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
            )
        }
    }
}

@Composable
fun ShapDivergingBarChart(
    features: List<ShapFeature>,
    modifier: Modifier = Modifier
) {
    val maxAbs = features.maxOfOrNull { abs(it.impactValue) }?.coerceAtLeast(0.1f) ?: 0.5f

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        features.forEach { feature ->
            val positive = feature.impactValue >= 0f
            val fraction = (abs(feature.impactValue) / maxAbs).coerceIn(0.06f, 1f)
            val barColor = if (positive) SuccessGreen else ErrorRose

            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = feature.name,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = String.format("%+.3f", feature.impactValue),
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = barColor,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape)
                        .background(CardLightGrey)
                ) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterEnd) {
                            if (!positive) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(fraction)
                                        .height(10.dp)
                                        .clip(CircleShape)
                                        .background(barColor)
                                )
                            }
                        }
                        Box(
                            modifier = Modifier
                                .width(1.5.dp)
                                .height(10.dp)
                                .background(TextSecondary.copy(alpha = 0.45f))
                        )
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                            if (positive) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(fraction)
                                        .height(10.dp)
                                        .clip(CircleShape)
                                        .background(barColor)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = feature.description,
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp)
                )
            }
        }
    }
}

@Composable
fun ConfidenceProgressBar(
    label: String,
    confidence: Float,
    color: Color = PrimaryPurple,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.labelMedium)
            Text(
                text = "${(confidence * 100).toInt()}%",
                style = MaterialTheme.typography.labelMedium.copy(color = color, fontWeight = FontWeight.Bold)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(9.dp)
                .clip(CircleShape)
                .background(BorderSubtle.copy(alpha = 0.7f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(confidence.coerceIn(0f, 1f))
                    .height(9.dp)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun AdminAnalyticsChart(
    values: List<Float>,
    labels: List<String> = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        ) {
            if (values.isEmpty()) return@Canvas
            val maxVal = values.maxOrNull()?.coerceAtLeast(0.1f) ?: 1f
            val stepX = size.width / (values.size - 1).coerceAtLeast(1)

            // Horizontal guide lines
            for (i in 0..3) {
                val y = size.height * (i / 3f)
                drawLine(
                    color = BorderSubtle,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            val linePath = Path()
            val fillPath = Path()
            val pts = values.mapIndexed { idx, v ->
                val x = idx * stepX
                val y = size.height - (v / maxVal) * (size.height * 0.85f) - 8.dp.toPx()
                Offset(x, y)
            }

            pts.forEachIndexed { idx, pt ->
                if (idx == 0) {
                    linePath.moveTo(pt.x, pt.y)
                    fillPath.moveTo(pt.x, size.height)
                    fillPath.lineTo(pt.x, pt.y)
                } else {
                    linePath.lineTo(pt.x, pt.y)
                    fillPath.lineTo(pt.x, pt.y)
                }
            }
            fillPath.lineTo(pts.last().x, size.height)
            fillPath.close()

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(listOf(PrimaryPurple.copy(alpha = 0.28f), Color.Transparent))
            )
            drawPath(
                path = linePath,
                color = PrimaryPurple,
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round)
            )
            pts.forEach { pt ->
                drawCircle(Color.White, radius = 5.dp.toPx(), center = pt)
                drawCircle(PrimaryPurple, radius = 3.5.dp.toPx(), center = pt)
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            labels.forEach { lbl ->
                Text(text = lbl, style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
