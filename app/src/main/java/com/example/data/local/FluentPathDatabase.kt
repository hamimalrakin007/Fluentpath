package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        LearnerProfileEntity::class,
        VocabCardEntity::class,
        WeaknessRecordEntity::class,
        PracticeSessionEntity::class,
        WritingDraftEntity::class,
        DictionaryCacheEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class FluentPathDatabase : RoomDatabase() {
    abstract fun learnerProfileDao(): LearnerProfileDao
    abstract fun vocabCardDao(): VocabCardDao
    abstract fun weaknessDao(): WeaknessDao
    abstract fun practiceSessionDao(): PracticeSessionDao
    abstract fun writingDraftDao(): WritingDraftDao
    abstract fun dictionaryCacheDao(): DictionaryCacheDao

    companion object {
        @Volatile
        private var INSTANCE: FluentPathDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `dictionary_cache` (
                        `normalizedWord` TEXT NOT NULL,
                        `word` TEXT NOT NULL,
                        `partOfSpeech` TEXT NOT NULL,
                        `ipa` TEXT NOT NULL,
                        `primaryMeaning` TEXT NOT NULL,
                        `bengaliSummary` TEXT NOT NULL,
                        `entryJson` TEXT NOT NULL,
                        `sourceUrl` TEXT NOT NULL,
                        `cachedAtMs` INTEGER NOT NULL,
                        PRIMARY KEY(`normalizedWord`)
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): FluentPathDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    FluentPathDatabase::class.java,
                    "fluentpath_ai_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
