package com.example.moleculensai.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        SearchHistoryEntity::class,
        AnalysisHistoryEntity::class,
        ChatMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MolecuLensDatabase : RoomDatabase() {
    abstract fun dao(): MolecuLensDao

    companion object {
        @Volatile
        private var instance: MolecuLensDatabase? = null

        fun getInstance(context: Context): MolecuLensDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    MolecuLensDatabase::class.java,
                    "moleculens_ai.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
