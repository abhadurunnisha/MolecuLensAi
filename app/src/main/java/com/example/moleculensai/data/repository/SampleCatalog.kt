package com.example.moleculensai.data.repository

import com.example.moleculensai.model.ActivityPrediction
import com.example.moleculensai.model.AdminStats
import com.example.moleculensai.model.Atom3D
import com.example.moleculensai.model.Bond3D
import com.example.moleculensai.model.CombinedAnalysisResult
import com.example.moleculensai.model.Compound
import com.example.moleculensai.model.FingerprintData
import com.example.moleculensai.model.ModelMetrics
import com.example.moleculensai.model.Molecule3D
import com.example.moleculensai.model.RecommendedCompound
import com.example.moleculensai.model.ShapFeature
import com.example.moleculensai.model.SimilarCompound
import com.example.moleculensai.model.TargetProtein
import com.example.moleculensai.model.ToxicityPrediction
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * Curated reference catalog of well-known small-molecule drugs (PubChem / ChEMBL identifiers)
 * plus clearly labeled offline DEMO prediction generators used ONLY when the Python FastAPI
 * ML backend is unreachable.
 */
object SampleCatalog {

    val researchFields = listOf(
        "Computational Chemistry",
        "Medicinal Chemistry",
        "Bioinformatics",
        "Pharmacology",
        "Toxicology",
        "Molecular Biology",
        "AI / Machine Learning"
    )

    val designations = listOf(
        "Research Scholar",
        "Graduate Student",
        "Undergraduate Student",
        "Postdoctoral Fellow",
        "Principal Investigator",
        "Senior Scientist",
        "Faculty Member"
    )

    val compounds: List<Compound> = listOf(
        Compound(
            id = "cmp_aspirin",
            name = "Aspirin",
            cid = "2244",
            formula = "C9H8O4",
            molecularWeight = 180.16,
            smiles = "CC(=O)OC1=CC=CC=C1C(=O)O",
            sourceDatabase = "PubChem",
            category = "NSAID / Antiplatelet",
            description = "Acetylsalicylic acid, a widely studied salicylate derivative inhibiting cyclooxygenase enzymes.",
            logP = 1.19,
            hBondDonors = 1,
            hBondAcceptors = 4,
            tpsa = 63.6,
            structureKey = "aspirin"
        ),
        Compound(
            id = "cmp_ibuprofen",
            name = "Ibuprofen",
            cid = "3672",
            formula = "C13H18O2",
            molecularWeight = 206.28,
            smiles = "CC(C)CC1=CC=C(C=C1)C(C)C(=O)O",
            sourceDatabase = "PubChem",
            category = "NSAID",
            description = "A propionic acid derivative commonly used as a benchmark analgesic and anti-inflammatory scaffold.",
            logP = 3.97,
            hBondDonors = 1,
            hBondAcceptors = 2,
            tpsa = 37.3,
            structureKey = "ibuprofen"
        ),
        Compound(
            id = "cmp_paracetamol",
            name = "Acetaminophen",
            cid = "1983",
            formula = "C8H9NO2",
            molecularWeight = 151.16,
            smiles = "CC(=O)NC1=CC=C(C=C1)O",
            sourceDatabase = "PubChem",
            category = "Analgesic / Antipyretic",
            description = "Also known as paracetamol; useful reference compound in hepatotoxicity modeling studies.",
            logP = 0.46,
            hBondDonors = 2,
            hBondAcceptors = 2,
            tpsa = 49.3,
            structureKey = "paracetamol"
        ),
        Compound(
            id = "cmp_caffeine",
            name = "Caffeine",
            cid = "2519",
            formula = "C8H10N4O2",
            molecularWeight = 194.19,
            smiles = "CN1C=NC2=C1C(=O)N(C(=O)N2C)C",
            sourceDatabase = "ChEMBL",
            category = "CNS Stimulant",
            description = "Methylxanthine alkaloid that acts as an adenosine receptor antagonist.",
            logP = -0.07,
            hBondDonors = 0,
            hBondAcceptors = 3,
            tpsa = 58.4,
            structureKey = "caffeine"
        ),
        Compound(
            id = "cmp_metformin",
            name = "Metformin",
            cid = "4091",
            formula = "C4H11N5",
            molecularWeight = 129.16,
            smiles = "CN(C)C(=N)NC(=N)N",
            sourceDatabase = "ChEMBL",
            category = "Antidiabetic (Biguanide)",
            description = "First-line oral antihyperglycemic agent with high polarity and low lipophilicity.",
            logP = -1.43,
            hBondDonors = 3,
            hBondAcceptors = 2,
            tpsa = 91.5,
            structureKey = "metformin"
        ),
        Compound(
            id = "cmp_atorvastatin",
            name = "Atorvastatin",
            cid = "60823",
            formula = "C33H35FN2O5",
            molecularWeight = 558.64,
            smiles = "CC(C)C1=C(C(=C(N1CC[C@H](C[C@H](CC(=O)O)O)O)C2=CC=C(C=C2)F)C3=CC=CC=C3)C(=O)NC4=CC=CC=C4",
            sourceDatabase = "ChEMBL",
            category = "HMG-CoA Reductase Inhibitor",
            description = "Synthetic statin containing pyrrole, fluorophenyl, and dihydroxyheptanoic acid moieties.",
            logP = 5.7,
            hBondDonors = 4,
            hBondAcceptors = 5,
            tpsa = 111.8,
            structureKey = "atorvastatin"
        ),
        Compound(
            id = "cmp_ciprofloxacin",
            name = "Ciprofloxacin",
            cid = "2764",
            formula = "C17H18FN3O3",
            molecularWeight = 331.34,
            smiles = "C1CC1N2C=C(C(=O)C3=CC(=C(C=C32)N4CCNCC4)F)C(=O)O",
            sourceDatabase = "PubChem",
            category = "Fluoroquinolone Antibiotic",
            description = "Broad-spectrum antibacterial targeting bacterial DNA gyrase and topoisomerase IV.",
            logP = 0.28,
            hBondDonors = 2,
            hBondAcceptors = 6,
            tpsa = 74.6,
            structureKey = "ciprofloxacin"
        ),
        Compound(
            id = "cmp_imatinib",
            name = "Imatinib",
            cid = "5291",
            formula = "C29H31N7O",
            molecularWeight = 493.60,
            smiles = "CC1=C(C=C(C=C1)NC(=O)C2=CC=C(C=C2)CN3CCN(CC3)C)NC4=NC=CC(=N4)C5=CN=CC=C5",
            sourceDatabase = "ChEMBL",
            category = "Tyrosine Kinase Inhibitor",
            description = "Targeted antineoplastic agent selective for BCR-ABL kinase.",
            logP = 3.5,
            hBondDonors = 2,
            hBondAcceptors = 7,
            tpsa = 86.3,
            structureKey = "imatinib"
        ),
        Compound(
            id = "cmp_warfarin",
            name = "Warfarin",
            cid = "54678486",
            formula = "C19H16O4",
            molecularWeight = 308.33,
            smiles = "CC(=O)CC(C1=CC=CC=C1)C2=C(C3=CC=CC=C3OC2=O)O",
            sourceDatabase = "PubChem",
            category = "Anticoagulant",
            description = "Vitamin K epoxide reductase inhibitor with a classic narrow therapeutic index.",
            logP = 2.7,
            hBondDonors = 1,
            hBondAcceptors = 4,
            tpsa = 67.5,
            structureKey = "warfarin"
        ),
        Compound(
            id = "cmp_salicylic",
            name = "Salicylic Acid",
            cid = "338",
            formula = "C7H6O3",
            molecularWeight = 138.12,
            smiles = "C1=CC=C(C(=C1)C(=O)O)O",
            sourceDatabase = "PubChem",
            category = "Phenolic Acid / Metabolite",
            description = "Active deacetylated metabolite of aspirin with high structural similarity.",
            logP = 2.26,
            hBondDonors = 2,
            hBondAcceptors = 3,
            tpsa = 57.5,
            structureKey = "aspirin"
        ),
        Compound(
            id = "cmp_naproxen",
            name = "Naproxen",
            cid = "156391",
            formula = "C14H14O3",
            molecularWeight = 230.26,
            smiles = "CC(C1=CC2=C(C=C1)C=C(C=C2)OC)C(=O)O",
            sourceDatabase = "ChEMBL",
            category = "NSAID",
            description = "Naphthalene-derived non-selective COX inhibitor related to ibuprofen.",
            logP = 3.18,
            hBondDonors = 1,
            hBondAcceptors = 3,
            tpsa = 46.5,
            structureKey = "ibuprofen"
        ),
        Compound(
            id = "cmp_diclofenac",
            name = "Diclofenac",
            cid = "3033",
            formula = "C14H11Cl2NO2",
            molecularWeight = 296.15,
            smiles = "C1=CC=C(C(=C1)CC(=O)O)NC2=C(C=CC=C2Cl)Cl",
            sourceDatabase = "ChEMBL",
            category = "NSAID",
            description = "Phenylacetic acid derivative containing dual chlorine substituents on the aniline ring.",
            logP = 4.51,
            hBondDonors = 2,
            hBondAcceptors = 2,
            tpsa = 49.3,
            structureKey = "warfarin"
        )
    )

    val targets: List<TargetProtein> = listOf(
        TargetProtein(
            id = "tgt_cox2",
            disease = "Inflammation & Pain",
            proteinName = "Cyclooxygenase-2 (COX-2)",
            uniprotId = "P35354",
            geneSymbol = "PTGS2",
            organism = "Homo sapiens",
            pdbId = "5IKR",
            description = "Inducible enzyme mediating prostaglandin biosynthesis during inflammatory responses.",
            activeSiteResidues = "Arg120, Tyr355, Ser530, Val523"
        ),
        TargetProtein(
            id = "tgt_cox1",
            disease = "Inflammation & Pain",
            proteinName = "Cyclooxygenase-1 (COX-1)",
            uniprotId = "P23219",
            geneSymbol = "PTGS1",
            organism = "Homo sapiens",
            pdbId = "6Y3C",
            description = "Constitutive isoform involved in platelet aggregation and gastric mucosal homeostasis.",
            activeSiteResidues = "Arg120, Tyr385, Ser530, Ile523"
        ),
        TargetProtein(
            id = "tgt_bcr_abl",
            disease = "Oncology (Leukemia)",
            proteinName = "Tyrosine-Protein Kinase ABL1",
            uniprotId = "P00519",
            geneSymbol = "ABL1",
            organism = "Homo sapiens",
            pdbId = "2HYY",
            description = "Fusion kinase driver in chronic myeloid leukemia targeted by ATP-competitive inhibitors.",
            activeSiteResidues = "Thr315, Met318, Glu286, Asp381"
        ),
        TargetProtein(
            id = "tgt_hmgcr",
            disease = "Cardiovascular Disease",
            proteinName = "HMG-CoA Reductase",
            uniprotId = "P04035",
            geneSymbol = "HMGCR",
            organism = "Homo sapiens",
            pdbId = "1HWK",
            description = "Rate-limiting enzyme in the mevalonate pathway governing cholesterol biosynthesis.",
            activeSiteResidues = "Glu559, Asp690, Lys691, Arg590"
        ),
        TargetProtein(
            id = "tgt_a2a",
            disease = "Neurological Disorders",
            proteinName = "Adenosine Receptor A2A",
            uniprotId = "P29274",
            geneSymbol = "ADORA2A",
            organism = "Homo sapiens",
            pdbId = "5NM4",
            description = "G-protein-coupled receptor involved in sleep-wake regulation and neuroprotection.",
            activeSiteResidues = "Asn253, Phe168, Glu169, His278"
        ),
        TargetProtein(
            id = "tgt_ampk",
            disease = "Metabolic Disease (Type 2 Diabetes)",
            proteinName = "AMP-Activated Protein Kinase",
            uniprotId = "Q13131",
            geneSymbol = "PRKAA1",
            organism = "Homo sapiens",
            pdbId = "4CFF",
            description = "Central cellular energy sensor modulating glucose uptake and fatty acid oxidation.",
            activeSiteResidues = "Val96, Asp157, Lys45, Glu64"
        ),
        TargetProtein(
            id = "tgt_gyrase",
            disease = "Infectious Disease",
            proteinName = "DNA Gyrase Subunit A",
            uniprotId = "P0AES4",
            geneSymbol = "gyrA",
            organism = "Escherichia coli",
            pdbId = "2XCT",
            description = "Essential bacterial topoisomerase relieving DNA supercoiling during replication.",
            activeSiteResidues = "Ser83, Asp87, Tyr122"
        )
    )

    val diseases: List<String> = targets.map { it.disease }.distinct()

    fun generateDemoAnalysis(
        compound: Compound,
        target: TargetProtein
    ): CombinedAnalysisResult {
        val seed = abs(compound.smiles.hashCode() * 31 + target.id.hashCode())
        val rng = Random(seed)

        val bitLength = 2048
        val activeBits = (compound.smiles.length * 2 + 18 + rng.nextInt(0, 14)).coerceIn(18, 128)
        val previewBits = List(96) { idx ->
            ((seed + idx * 17) % 100) < ((activeBits * 100) / 260).coerceIn(15, 65)
        }

        val fingerprint = FingerprintData(
            compoundName = compound.name,
            algorithm = "Morgan (ECFP4)",
            radius = 2,
            bitLength = bitLength,
            activeBits = activeBits,
            density = activeBits.toFloat() / bitLength.toFloat(),
            previewBits = previewBits,
            keyFeatures = buildList {
                if (compound.smiles.contains("C1=CC=C")) add("Aromatic ring system (r=2)")
                if (compound.smiles.contains("C(=O)O")) add("Carboxylic acid moiety")
                if (compound.smiles.contains("(=O)")) add("Carbonyl H-bond acceptor")
                if (compound.smiles.contains("N")) add("Nitrogen pharmacophore motif")
                if (compound.smiles.contains("F") || compound.smiles.contains("Cl")) add("Halogenated ring substituent")
                if (size < 3) add("Aliphatic branching fragment")
            },
            isDemoData = true
        )

        val rfConf = 0.72f + rng.nextFloat() * 0.22f
        val xgbConf = 0.74f + rng.nextFloat() * 0.21f
        val ensemble = (rfConf + xgbConf) / 2f
        val isLikelyActive = (compound.molecularWeight < 580) && (seed % 5 != 0)
        val activityLabel = if (isLikelyActive) "Potentially Active" else "Moderate / Uncertain"

        val activity = ActivityPrediction(
            randomForestLabel = if (rfConf > 0.76f && isLikelyActive) "Active" else "Moderate",
            randomForestConfidence = rfConf,
            xgBoostLabel = if (xgbConf > 0.77f && isLikelyActive) "Active" else "Moderate",
            xgBoostConfidence = xgbConf,
            finalPrediction = activityLabel,
            ensembleConfidence = ensemble,
            estimatedPic50 = String.format("%.2f (demo est.)", 5.4 + rng.nextDouble() * 2.3),
            notes = "Illustrative ensemble preview comparing Random Forest and XGBoost outputs. Connect your FastAPI RDKit/ML service for live inference.",
            isDemoData = true
        )

        val toxScore = when {
            compound.name.contains("Warfarin", true) -> 0.68f
            compound.name.contains("Diclofenac", true) -> 0.56f
            compound.name.contains("Acetaminophen", true) -> 0.44f
            compound.molecularWeight > 450 -> 0.48f
            else -> 0.16f + rng.nextFloat() * 0.24f
        }
        val toxClass = when {
            toxScore < 0.35f -> "Low Risk"
            toxScore < 0.60f -> "Moderate Risk"
            else -> "Elevated Risk"
        }

        val toxicity = ToxicityPrediction(
            classification = toxClass,
            riskScore = toxScore,
            confidenceScore = 0.76f + rng.nextFloat() * 0.18f,
            hergRisk = if (toxScore > 0.58f) "Watch" else "Low",
            hepatotoxicityRisk = if (compound.name.contains("Acetaminophen", true) || toxScore > 0.50f) "Moderate" else "Low",
            mutagenicityRisk = if (toxScore > 0.65f) "Moderate" else "Low",
            summary = "Demo toxicological risk profile across hERG, hepatotoxicity, and mutagenicity endpoints. Requires experimental validation.",
            isDemoData = true
        )

        val shapFeatures = listOf(
            ShapFeature(
                name = "Aromatic Ring Count",
                impactValue = 0.24f + rng.nextFloat() * 0.16f,
                description = "Pi-stacking potential within ${target.geneSymbol} hydrophobic pocket.",
                category = "Substructure"
            ),
            ShapFeature(
                name = "Hydrogen Bond Acceptors (${compound.hBondAcceptors})",
                impactValue = 0.14f + rng.nextFloat() * 0.14f,
                description = "Supports polar contacts with ${target.activeSiteResidues.substringBefore(",")}.",
                category = "Physicochemical"
            ),
            ShapFeature(
                name = "Morgan Bit #1422 (Carbonyl)",
                impactValue = 0.10f + rng.nextFloat() * 0.12f,
                description = "Recurring pharmacophore bit linked to active training examples.",
                category = "Topological"
            ),
            ShapFeature(
                name = "LogP Lipophilicity (${String.format("%.2f", compound.logP)})",
                impactValue = if (compound.logP in 0.5..4.0) 0.12f else -0.18f,
                description = "Membrane permeability vs. non-specific binding tradeoff.",
                category = "Physicochemical"
            ),
            ShapFeature(
                name = "Molecular Weight (${compound.molecularWeight.toInt()} Da)",
                impactValue = if (compound.molecularWeight <= 450) 0.08f else -0.22f,
                description = "Lipinski Rule-of-5 size compatibility factor.",
                category = "Physicochemical"
            ),
            ShapFeature(
                name = "Steric Bulk / TPSA (${compound.tpsa.toInt()} A^2)",
                impactValue = -(0.08f + rng.nextFloat() * 0.16f),
                description = "Elevated polar surface area can reduce passive diffusion.",
                category = "Topological"
            ),
            ShapFeature(
                name = "Reactive / Alert Motif",
                impactValue = -(0.12f + rng.nextFloat() * 0.18f),
                description = "Substructure penalty associated with off-target or metabolic liability.",
                category = "Substructure"
            )
        ).sortedByDescending { abs(it.impactValue) }

        val similarCompounds = compounds
            .filter { it.id != compound.id }
            .map { other ->
                val sim = computeHeuristicSimilarity(compound, other)
                SimilarCompound(
                    compound = other,
                    tanimotoSimilarity = sim,
                    sharedSubstructures = (sim * 18).toInt().coerceAtLeast(2),
                    activityLabel = if (sim > 0.58f) "Active (demo)" else "Moderate (demo)",
                    toxicityLabel = if (other.molecularWeight > 420 || other.name.contains("Warfarin")) "Moderate" else "Low"
                )
            }
            .sortedByDescending { it.tanimotoSimilarity }
            .take(5)

        val recommended = similarCompounds.mapIndexed { idx, sim ->
            RecommendedCompound(
                compound = sim.compound,
                similarityScore = sim.tanimotoSimilarity,
                activityStatus = sim.activityLabel,
                toxicityStatus = sim.toxicityLabel,
                rationale = when (idx) {
                    0 -> "Closest structural analog in demo library with favorable drug-likeness."
                    1 -> "Balanced polarity (TPSA ${sim.compound.tpsa}) and complementary ring scaffold."
                    else -> "Alternative chemotype worth prioritizing for comparative wet-lab screening."
                },
                priorityRank = idx + 1
            )
        }

        val tag = when {
            isLikelyActive && toxScore < 0.35f -> "Promising Candidate (Demo)"
            isLikelyActive && toxScore < 0.60f -> "Proceed with Caution (Demo)"
            else -> "Further Optimization (Demo)"
        }

        return CombinedAnalysisResult(
            analysisId = "ANL-${(10000 + seed % 89999)}",
            compound = compound,
            target = target,
            fingerprint = fingerprint,
            activity = activity,
            toxicity = toxicity,
            shapFeatures = shapFeatures,
            similarCompounds = similarCompounds,
            recommendedCompounds = recommended,
            overallAssessment = "Demo ensemble output for ${compound.name} against ${target.proteinName} indicates $activityLabel with $toxClass toxicity profile. Connect FastAPI ML backend for real predictions.",
            recommendationTag = tag,
            isDemoData = true
        )
    }

    private fun computeHeuristicSimilarity(a: Compound, b: Compound): Float {
        val setA = a.smiles.windowed(2, 1, partialWindows = false).toSet()
        val setB = b.smiles.windowed(2, 1, partialWindows = false).toSet()
        if (setA.isEmpty() || setB.isEmpty()) return 0.35f
        val intersection = setA.intersect(setB).size.toFloat()
        val union = setA.union(setB).size.toFloat()
        val base = (intersection / union).coerceIn(0.15f, 0.94f)
        val bonus = if (a.category.take(5) == b.category.take(5)) 0.14f else 0f
        return (base + bonus).coerceIn(0.22f, 0.94f)
    }

    fun getSampleAdminStats(): AdminStats = AdminStats(
        totalResearchers = 1284,
        totalCompounds = 18420,
        totalPredictions = 64930,
        systemUptime = "99.8%",
        dailyPredictionsTrend = listOf(0.42f, 0.58f, 0.51f, 0.69f, 0.84f, 0.78f, 0.92f),
        activeModelsCount = 4,
        isDemoData = true
    )

    fun getSampleModelMetrics(): List<ModelMetrics> = listOf(
        ModelMetrics(
            id = "mdl_rf_act",
            name = "Random Forest — Bioactivity",
            version = "v2.4.1",
            framework = "scikit-learn",
            status = "Active (Demo)",
            lastUpdated = "12 Nov 2026",
            accuracy = 0.89f,
            precision = 0.87f,
            recall = 0.85f,
            f1Score = 0.86f,
            trainingDataset = "ChEMBL v34 (Morgan ECFP4)",
            isDemoData = true
        ),
        ModelMetrics(
            id = "mdl_xgb_act",
            name = "XGBoost — Bioactivity",
            version = "v3.1.0",
            framework = "xgboost",
            status = "Active (Demo)",
            lastUpdated = "24 Nov 2026",
            accuracy = 0.91f,
            precision = 0.90f,
            recall = 0.88f,
            f1Score = 0.89f,
            trainingDataset = "ChEMBL v34 + RDKit Descriptors",
            isDemoData = true
        ),
        ModelMetrics(
            id = "mdl_rf_tox",
            name = "Random Forest — Toxicity",
            version = "v1.9.3",
            framework = "scikit-learn",
            status = "Staging (Demo)",
            lastUpdated = "02 Dec 2026",
            accuracy = 0.84f,
            precision = 0.81f,
            recall = 0.80f,
            f1Score = 0.80f,
            trainingDataset = "Tox21 & ClinTox Benchmark",
            isDemoData = true
        ),
        ModelMetrics(
            id = "mdl_xgb_tox",
            name = "XGBoost — Toxicity (ADMET)",
            version = "v2.2.0",
            framework = "xgboost",
            status = "Active (Demo)",
            lastUpdated = "10 Dec 2026",
            accuracy = 0.87f,
            precision = 0.85f,
            recall = 0.83f,
            f1Score = 0.84f,
            trainingDataset = "Tox21 + hERG + DILIrank",
            isDemoData = true
        )
    )

    fun build3DMolecule(compound: Compound): Molecule3D {
        val atoms = mutableListOf<Atom3D>()
        val bonds = mutableListOf<Bond3D>()

        // Build an aromatic core ring (hexagon) slightly buckled in 3D space
        val ringCount = 6
        for (i in 0 until ringCount) {
            val angle = Math.toRadians((i * 60).toDouble()).toFloat()
            val elem = if (i == 2 && compound.smiles.contains("N")) "N" else "C"
            atoms.add(
                Atom3D(
                    x = cos(angle) * 1.15f,
                    y = sin(angle) * 1.15f,
                    z = (if (i % 2 == 0) 0.14f else -0.14f),
                    element = elem
                )
            )
            bonds.add(Bond3D(i, (i + 1) % ringCount, if (i % 2 == 0) 2 else 1))
        }

        // Substituent branch 1 (e.g., carbonyl + hydroxyl)
        atoms.add(Atom3D(2.15f, 0.55f, 0.35f, "C"))
        bonds.add(Bond3D(0, 6, 1))
        atoms.add(Atom3D(2.85f, -0.35f, 0.72f, "O"))
        bonds.add(Bond3D(6, 7, 2))
        atoms.add(Atom3D(2.55f, 1.65f, -0.20f, "O"))
        bonds.add(Bond3D(6, 8, 1))

        // Substituent branch 2 based on functional groups
        atoms.add(Atom3D(-2.05f, -0.65f, -0.45f, if (compound.smiles.contains("O")) "O" else "C"))
        bonds.add(Bond3D(3, 9, 1))
        atoms.add(Atom3D(-2.75f, 0.38f, -0.95f, "C"))
        bonds.add(Bond3D(9, 10, 1))

        if (compound.smiles.contains("F")) {
            atoms.add(Atom3D(0.05f, -2.25f, 0.52f, "F"))
            bonds.add(Bond3D(4, atoms.lastIndex, 1))
        } else if (compound.smiles.contains("Cl")) {
            atoms.add(Atom3D(0.05f, -2.25f, 0.52f, "Cl"))
            bonds.add(Bond3D(4, atoms.lastIndex, 1))
        } else {
            atoms.add(Atom3D(-0.15f, -2.22f, 0.58f, "C"))
            bonds.add(Bond3D(4, atoms.lastIndex, 1))
            atoms.add(Atom3D(0.75f, -2.85f, 0.92f, "H"))
            bonds.add(Bond3D(atoms.lastIndex - 1, atoms.lastIndex, 1))
        }

        if (compound.smiles.contains("N")) {
            atoms.add(Atom3D(-0.55f, 2.20f, 0.65f, "N"))
            bonds.add(Bond3D(1, atoms.lastIndex, 1))
            atoms.add(Atom3D(-1.35f, 2.75f, 0.25f, "H"))
            bonds.add(Bond3D(atoms.lastIndex - 1, atoms.lastIndex, 1))
        } else {
            atoms.add(Atom3D(-0.55f, 2.15f, 0.65f, "H"))
            bonds.add(Bond3D(1, atoms.lastIndex, 1))
        }

        return Molecule3D(atoms = atoms, bonds = bonds)
    }

    fun generateLocalAssistantReply(
        prompt: String,
        analysis: CombinedAnalysisResult?
    ): Pair<String, List<String>> {
        val lower = prompt.lowercase()
        val cmpName = analysis?.compound?.name ?: "the selected compound"
        val tgtName = analysis?.target?.proteinName ?: "the selected target protein"

        return when {
            lower.contains("shap") || lower.contains("explain") || lower.contains("why") -> {
                val top = analysis?.shapFeatures?.take(2)?.joinToString(" and ") {
                    "${it.name} (${String.format("%+.2f", it.impactValue)})"
                } ?: "Aromatic Ring Count and Hydrogen Bond Acceptors"
                "In this preview explanation for $cmpName against $tgtName, the strongest model drivers are $top. Positive SHAP values push the ensemble toward higher predicted activity, while negative values highlight steric or lipophilicity penalties. Connect your Python FastAPI SHAP service for live TreeExplainer attributions." to listOf("SHAP", "Explainability")
            }

            lower.contains("similar") || lower.contains("analog") || lower.contains("recommend") -> {
                val sims = analysis?.similarCompounds?.take(3)?.joinToString(", ") {
                    "${it.compound.name} (${(it.tanimotoSimilarity * 100).toInt()}%)"
                } ?: "Salicylic Acid, Ibuprofen, and Naproxen"
                "Based on structural similarity in the reference catalog, top analogs to explore alongside $cmpName include: $sims. Open the Molecular Similarity or Compound Comparison screen to inspect physicochemical tradeoffs." to listOf("Similarity", "Analogs")
            }

            lower.contains("toxic") || lower.contains("safe") || lower.contains("risk") -> {
                val tox = analysis?.toxicity?.classification ?: "Low-to-Moderate Risk (demo)"
                val herg = analysis?.toxicity?.hergRisk ?: "Low"
                val liver = analysis?.toxicity?.hepatotoxicityRisk ?: "Low"
                "The preview toxicity readout for $cmpName is $tox (hERG: $herg, Hepatotoxicity: $liver). Note: these are illustrative offline indicators — always confirm safety profiles via ADMETlab, Tox21 models on FastAPI, and experimental assays." to listOf("Toxicity", "Safety")
            }

            lower.contains("fingerprint") || lower.contains("morgan") || lower.contains("ecfp") -> {
                val bits = analysis?.fingerprint?.activeBits ?: 48
                "Morgan (ECFP4) fingerprints encode circular chemical environments of radius 2 into a 2048-bit binary vector. For $cmpName, the preview encodes $bits active bits representing substructures such as aromatic rings and polar groups." to listOf("ECFP4", "RDKit")
            }

            else -> {
                "I'm the MolecuLens AI Research Assistant (running in offline demo mode until the FastAPI backend is connected). I can help interpret SHAP features, summarize toxicity risks, explain Morgan fingerprints, or suggest similar analogs for $cmpName." to listOf("Research", "Demo Mode")
            }
        }
    }
}
