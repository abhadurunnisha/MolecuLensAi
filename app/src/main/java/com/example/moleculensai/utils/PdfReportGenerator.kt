package com.example.moleculensai.utils

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.moleculensai.model.CombinedAnalysisResult
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfReportGenerator {

    fun generateReportPdf(
        context: Context,
        result: CombinedAnalysisResult,
        researcherName: String
    ): Result<File> = runCatching {
        val document = PdfDocument()
        val pageWidth = 595 // A4 width in points
        val pageHeight = 842 // A4 height in points
        val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, 1).create()
        val page = document.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        val purple = Color.rgb(89, 54, 177)
        val darkNavy = Color.rgb(32, 36, 58)
        val muted = Color.rgb(119, 117, 138)
        val lightBg = Color.rgb(247, 247, 250)
        val lavender = Color.rgb(237, 231, 246)
        val green = Color.rgb(50, 168, 117)
        val rose = Color.rgb(232, 93, 117)

        val bgPaint = Paint().apply { color = Color.WHITE }
        canvas.drawRect(0f, 0f, pageWidth.toFloat(), pageHeight.toFloat(), bgPaint)

        // Header banner
        val bannerPaint = Paint().apply { color = purple }
        canvas.drawRect(0f, 0f, pageWidth.toFloat(), 92f, bannerPaint)

        val titlePaint = Paint().apply {
            color = Color.WHITE
            textSize = 22f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }
        val subtitlePaint = Paint().apply {
            color = Color.rgb(230, 224, 248)
            textSize = 11f
            isAntiAlias = true
        }
        canvas.drawText("MolecuLens AI — Research Analysis Report", 36f, 44f, titlePaint)
        val dateStr = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(result.timestamp))
        canvas.drawText("Prepared for: ${researcherName.ifBlank { "Researcher" }}  |  Generated: $dateStr", 36f, 68f, subtitlePaint)

        val sectionPaint = Paint().apply {
            color = purple
            textSize = 13f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }
        val bodyPaint = Paint().apply {
            color = darkNavy
            textSize = 10.5f
            isAntiAlias = true
        }
        val bodyBoldPaint = Paint().apply {
            color = darkNavy
            textSize = 10.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }
        val mutedPaint = Paint().apply {
            color = muted
            textSize = 9.5f
            isAntiAlias = true
        }
        val cardPaint = Paint().apply { color = lightBg }

        var y = 118f

        // Demo mode transparency banner
        if (result.isDemoData) {
            val warnPaint = Paint().apply { color = lavender }
            canvas.drawRoundRect(RectF(36f, y, pageWidth - 36f, y + 32f), 8f, 8f, warnPaint)
            val warnText = Paint().apply {
                color = purple
                textSize = 9f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                isAntiAlias = true
            }
            canvas.drawText(
                "PREVIEW MODE: FastAPI ML backend offline. Metrics below represent illustrative demo data — not validated clinical findings.",
                48f,
                y + 19f,
                warnText
            )
            y += 48f
        }

        // Section 1: Compound Info
        canvas.drawText("1. Compound Summary", 36f, y, sectionPaint)
        y += 10f
        canvas.drawRoundRect(RectF(36f, y, pageWidth - 36f, y + 92f), 10f, 10f, cardPaint)
        canvas.drawText("Name: ${result.compound.name}   (${result.compound.sourceDatabase})", 50f, y + 22f, bodyBoldPaint)
        canvas.drawText("CID / ID: ${result.compound.cid}", 50f, y + 40f, bodyPaint)
        canvas.drawText("Formula: ${result.compound.formula}   |   MW: ${String.format(Locale.US, "%.2f", result.compound.molecularWeight)} g/mol", 260f, y + 40f, bodyPaint)
        canvas.drawText("Target Protein: ${result.target.proteinName} (${result.target.geneSymbol})", 50f, y + 58f, bodyPaint)
        val smilesTrim = if (result.compound.smiles.length > 68) result.compound.smiles.take(65) + "..." else result.compound.smiles
        canvas.drawText("SMILES: $smilesTrim", 50f, y + 76f, mutedPaint)
        y += 116f

        // Section 2: Predictions
        canvas.drawText("2. Activity & Toxicity Summary", 36f, y, sectionPaint)
        y += 10f
        canvas.drawRoundRect(RectF(36f, y, 290f, y + 92f), 10f, 10f, cardPaint)
        canvas.drawRoundRect(RectF(305f, y, pageWidth - 36f, y + 92f), 10f, 10f, cardPaint)

        canvas.drawText("Activity Prediction", 50f, y + 22f, bodyBoldPaint)
        canvas.drawText("Ensemble: ${result.activity.finalPrediction}", 50f, y + 42f, bodyPaint)
        canvas.drawText("Random Forest: ${(result.activity.randomForestConfidence * 100).toInt()}% (${result.activity.randomForestLabel})", 50f, y + 60f, mutedPaint)
        canvas.drawText("XGBoost: ${(result.activity.xgBoostConfidence * 100).toInt()}% (${result.activity.xgBoostLabel})", 50f, y + 76f, mutedPaint)

        canvas.drawText("Toxicity Assessment", 319f, y + 22f, bodyBoldPaint)
        canvas.drawText("Risk Class: ${result.toxicity.classification}", 319f, y + 42f, bodyPaint)
        canvas.drawText("Confidence: ${(result.toxicity.confidenceScore * 100).toInt()}%", 319f, y + 60f, mutedPaint)
        canvas.drawText("hERG: ${result.toxicity.hergRisk} | Liver: ${result.toxicity.hepatotoxicityRisk}", 319f, y + 76f, mutedPaint)
        y += 116f

        // Section 3: Fingerprint
        canvas.drawText("3. Molecular Fingerprint", 36f, y, sectionPaint)
        y += 10f
        canvas.drawRoundRect(RectF(36f, y, pageWidth - 36f, y + 54f), 10f, 10f, cardPaint)
        canvas.drawText(
            "${result.fingerprint.algorithm}  |  Length: ${result.fingerprint.bitLength} bits  |  Active Bits: ${result.fingerprint.activeBits}  |  Density: ${String.format(Locale.US, "%.2f%%", result.fingerprint.density * 100)}",
            50f,
            y + 31f,
            bodyPaint
        )
        y += 78f

        // Section 4: SHAP Feature Contributions
        canvas.drawText("4. Top SHAP Feature Contributions", 36f, y, sectionPaint)
        y += 14f
        val barBaseX = 330f
        result.shapFeatures.take(6).forEach { feature ->
            canvas.drawText(feature.name.take(36), 40f, y + 12f, bodyPaint)
            val maxBarWidth = 140f
            val normalized = (feature.impactValue.coerceIn(-0.6f, 0.6f) / 0.6f) * maxBarWidth
            val barPaint = Paint().apply { color = if (normalized >= 0) green else rose }
            if (normalized >= 0) {
                canvas.drawRoundRect(RectF(barBaseX, y + 3f, barBaseX + normalized, y + 15f), 4f, 4f, barPaint)
            } else {
                canvas.drawRoundRect(RectF(barBaseX + normalized, y + 3f, barBaseX, y + 15f), 4f, 4f, barPaint)
            }
            val valStr = String.format(Locale.US, "%+.3f", feature.impactValue)
            canvas.drawText(valStr, pageWidth - 82f, y + 12f, mutedPaint)
            y += 24f
        }
        // Center axis line for SHAP bars
        val axisPaint = Paint().apply { color = muted; strokeWidth = 1f }
        canvas.drawLine(barBaseX, y - 144f, barBaseX, y - 4f, axisPaint)
        y += 18f

        // Section 5: Similar Compounds
        canvas.drawText("5. Similar Compounds (Tanimoto)", 36f, y, sectionPaint)
        y += 12f
        canvas.drawRoundRect(RectF(36f, y, pageWidth - 36f, y + 110f), 10f, 10f, cardPaint)
        var simY = y + 22f
        result.similarCompounds.take(4).forEach { sim ->
            canvas.drawText("${sim.compound.name} (CID: ${sim.compound.cid})", 50f, simY, bodyBoldPaint)
            canvas.drawText(
                "${(sim.tanimotoSimilarity * 100).toInt()}% similar  |  ${sim.activityLabel}  |  ${sim.toxicityLabel}",
                290f,
                simY,
                mutedPaint
            )
            simY += 23f
        }
        y += 132f

        // Section 6: Overall Assessment
        canvas.drawText("6. Overall Research Assessment", 36f, y, sectionPaint)
        y += 12f
        canvas.drawRoundRect(RectF(36f, y, pageWidth - 36f, y + 66f), 10f, 10f, cardPaint)
        canvas.drawText("Recommendation Tag: ${result.recommendationTag}", 50f, y + 22f, bodyBoldPaint)
        val assessLine1 = result.overallAssessment.take(88)
        val assessLine2 = if (result.overallAssessment.length > 88) result.overallAssessment.drop(88).take(88) else ""
        canvas.drawText(assessLine1, 50f, y + 40f, mutedPaint)
        if (assessLine2.isNotEmpty()) {
            canvas.drawText(assessLine2, 50f, y + 54f, mutedPaint)
        }

        // Footer
        val footerPaint = Paint().apply {
            color = muted
            textSize = 8.5f
            isAntiAlias = true
        }
        canvas.drawText(
            "MolecuLens AI — Explainable AI Drug Discovery & Toxicity Assistant  |  Modular FastAPI + RDKit + SHAP Architecture",
            36f,
            pageHeight - 28f,
            footerPaint
        )

        document.finishPage(page)

        val reportsDir = File(context.getExternalFilesDir(null) ?: context.filesDir, "reports")
        if (!reportsDir.exists()) reportsDir.mkdirs()
        val safeName = result.compound.name.replace(Regex("[^A-Za-z0-9]"), "_")
        val file = File(reportsDir, "MolecuLens_${safeName}_Report.pdf")
        FileOutputStream(file).use { document.writeTo(it) }
        document.close()
        file
    }

    fun shareOrOpenPdf(context: Context, pdfFile: File) {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            pdfFile
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/pdf")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        val chooser = Intent.createChooser(intent, "Open Research Report").apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(chooser) }
    }
}
