package com.example.moleculensai.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profiles")
data class UserEntity(
    @PrimaryKey val email: String,
    val fullName: String,
    val passwordHash: String,
    val institution: String,
    val researchField: String,
    val designation: String,
    val isActiveSession: Boolean = false
)

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val query: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "analysis_history")
data class AnalysisHistoryEntity(
    @PrimaryKey val id: String,
    val compoundId: String,
    val compoundName: String,
    val cid: String,
    val smiles: String,
    val targetProtein: String,
    val activityLabel: String,
    val toxicityLabel: String,
    val ensembleConfidence: Float,
    val timestamp: Long = System.currentTimeMillis(),
    val isDemoData: Boolean = true
)

@Entity(tableName = "chat_messages")
data class ChatMessageEntity(
    @PrimaryKey val id: String,
    val text: String,
    val isUser: Boolean,
    val tagsCsv: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
