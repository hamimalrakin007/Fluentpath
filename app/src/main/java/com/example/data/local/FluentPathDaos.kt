package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LearnerProfileDao {
    @Query("SELECT * FROM learner_profile WHERE id = 1")
    fun observeProfile(): Flow<LearnerProfileEntity?>

    @Query("SELECT * FROM learner_profile WHERE id = 1")
    suspend fun getProfileOnce(): LearnerProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: LearnerProfileEntity)
}

@Dao
interface VocabCardDao {
    @Query("SELECT * FROM vocab_cards ORDER BY nextReviewEpochMs ASC, id ASC")
    fun observeAllCards(): Flow<List<VocabCardEntity>>

    @Query("SELECT COUNT(*) FROM vocab_cards")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(cards: List<VocabCardEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(card: VocabCardEntity)

    @Query("SELECT word FROM vocab_cards WHERE LOWER(word) LIKE :prefix || '%' ORDER BY word ASC LIMIT :limit")
    suspend fun searchWordsByPrefix(prefix: String, limit: Int = 6): List<String>

    @Update
    suspend fun update(card: VocabCardEntity)

    @Query("DELETE FROM vocab_cards")
    suspend fun deleteAll()
}

@Dao
interface WeaknessDao {
    @Query("SELECT * FROM weakness_records ORDER BY masteryPercent ASC, occurrences DESC")
    fun observeAllWeaknesses(): Flow<List<WeaknessRecordEntity>>

    @Query("SELECT * FROM weakness_records WHERE category = :category LIMIT 1")
    suspend fun findByCategory(category: String): WeaknessRecordEntity?

    @Query("SELECT category FROM weakness_records")
    suspend fun getAllCategoriesOnce(): List<String>

    @Query("SELECT COUNT(*) FROM weakness_records")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<WeaknessRecordEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: WeaknessRecordEntity)

    @Query("DELETE FROM weakness_records")
    suspend fun deleteAll()
}

@Dao
interface PracticeSessionDao {
    @Query("SELECT * FROM practice_sessions ORDER BY timestampMs DESC LIMIT 30")
    fun observeRecentSessions(): Flow<List<PracticeSessionEntity>>

    @Query("SELECT * FROM practice_sessions ORDER BY timestampMs DESC")
    fun observeAllSessions(): Flow<List<PracticeSessionEntity>>

    @Query("SELECT * FROM practice_sessions ORDER BY timestampMs DESC")
    suspend fun getAllSessionsOnce(): List<PracticeSessionEntity>

    @Query("SELECT COUNT(*) FROM practice_sessions")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: PracticeSessionEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sessions: List<PracticeSessionEntity>)

    @Query("DELETE FROM practice_sessions WHERE module != 'Placement Test'")
    suspend fun deleteNonPlacementSessions()

    @Query("DELETE FROM practice_sessions")
    suspend fun deleteAll()
}

@Dao
interface WritingDraftDao {
    @Query("SELECT * FROM writing_drafts ORDER BY updatedAtMs DESC LIMIT 15")
    fun observeDrafts(): Flow<List<WritingDraftEntity>>

    @Query("SELECT * FROM writing_drafts ORDER BY updatedAtMs DESC")
    fun observeAllDrafts(): Flow<List<WritingDraftEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(draft: WritingDraftEntity)

    @Query("DELETE FROM writing_drafts")
    suspend fun deleteAll()
}

@Dao
interface DictionaryCacheDao {
    @Query("SELECT * FROM dictionary_cache ORDER BY cachedAtMs DESC LIMIT 40")
    fun observeRecentEntries(): Flow<List<DictionaryCacheEntity>>

    @Query("SELECT * FROM dictionary_cache WHERE normalizedWord = :normalizedWord LIMIT 1")
    suspend fun findExact(normalizedWord: String): DictionaryCacheEntity?

    @Query("SELECT word FROM dictionary_cache WHERE normalizedWord LIKE :prefix || '%' ORDER BY cachedAtMs DESC LIMIT :limit")
    suspend fun searchCachedWords(prefix: String, limit: Int = 8): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entry: DictionaryCacheEntity)

    @Query("DELETE FROM dictionary_cache")
    suspend fun deleteAll()
}

