package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.data.local.LearnerProfileEntity
import com.example.data.local.PracticeSessionEntity
import com.example.data.local.VocabCardEntity
import com.example.data.local.WeaknessRecordEntity
import kotlin.math.roundToInt

enum class BadgeCategory(val label: String) {
    ALL("All"),
    MOCK_TESTS("Speaking Mocks"),
    PRACTICE("Practice"),
    EARNED("Earned")
}

enum class BadgeTier(
    val label: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val xpReward: Int
) {
    BRONZE("Bronze", Color(0xFFD97745), Color(0xFF9A4820), 100),
    SILVER("Silver", Color(0xFF4CC9F0), Color(0xFF2563EB), 180),
    GOLD("Gold", Color(0xFFFFC857), Color(0xFFE08E00), 300),
    EMERALD("Emerald", Color(0xFF2EC4B6), Color(0xFF0E7C7B), 220),
    PLATINUM("Platinum", Color(0xFFA78BFA), Color(0xFF38E8FF), 450)
}

data class RewardBadge(
    val id: String,
    val title: String,
    val subtitle: String,
    val criteriaText: String,
    val category: BadgeCategory,
    val tier: BadgeTier,
    val icon: ImageVector,
    val currentValue: Int,
    val targetValue: Int
) {
    val isUnlocked: Boolean get() = currentValue >= targetValue
    val progressFraction: Float get() = (currentValue.toFloat() / targetValue.coerceAtLeast(1)).coerceIn(0f, 1f)
    val progressLabel: String get() = "${currentValue.coerceAtMost(targetValue)} / $targetValue"
}

data class RewardMilestone(
    val level: Int,
    val title: String,
    val description: String,
    val requirementLabel: String,
    val icon: ImageVector,
    val accentColor: Color,
    val progressFraction: Float,
    val isCompleted: Boolean
)

data class GoalCompletionSnapshot(
    val overallPercent: Int,
    val dailyTimePercent: Int,
    val vocabGoalPercent: Int,
    val bandReadinessPercent: Int,
    val practiceGoalPercent: Int,
    val todayMinutes: Int,
    val dailyTargetMinutes: Int,
    val dueVocabCount: Int,
    val mockTestsCompleted: Int,
    val totalSessionsCompleted: Int
)

data class ProfileRewardsSummary(
    val goalSnapshot: GoalCompletionSnapshot,
    val badges: List<RewardBadge>,
    val milestones: List<RewardMilestone>,
    val earnedBadgeCount: Int,
    val totalXp: Int,
    val currentRankTitle: String,
    val nextMilestoneTitle: String?
)

object RewardsEngine {

    fun isSpeakingMockSession(session: PracticeSessionEntity): Boolean {
        return session.title.contains("Examiner Mock", ignoreCase = true) ||
            session.title.contains("Mock", ignoreCase = true) && session.module.equals("Speaking", ignoreCase = true)
    }

    fun computeGoalSnapshot(
        profile: LearnerProfileEntity,
        sessions: List<PracticeSessionEntity>,
        vocabCards: List<VocabCardEntity>,
        weaknesses: List<WeaknessRecordEntity>,
        nowMs: Long = System.currentTimeMillis()
    ): GoalCompletionSnapshot {
        val dayAgo = nowMs - 86_400_000L
        val todayMinutes = sessions
            .filter { it.timestampMs >= dayAgo }
            .sumOf { it.durationMinutes }
        val dailyTarget = profile.dailyStudyMinutes.coerceAtLeast(1)
        val dailyRatio = (todayMinutes.toFloat() / dailyTarget).coerceIn(0f, 1f)

        val dueVocabCount = vocabCards.count { it.nextReviewEpochMs <= nowMs }
        val vocabRatio = if (vocabCards.isEmpty()) {
            0f
        } else {
            val reviewedCards = vocabCards.count { it.reviewCount > 0 && it.nextReviewEpochMs > nowMs }
            (reviewedCards.toFloat() / vocabCards.size).coerceIn(0f, 1f)
        }

        val bandFloor = 4.0
        val targetSpan = (profile.targetOverallBand - bandFloor).coerceAtLeast(1.0)
        val bandRatio = if (sessions.isEmpty()) {
            0f
        } else {
            ((profile.estimatedOverallBand - bandFloor) / targetSpan).toFloat().coerceIn(0f, 1f)
        }

        val practicedWeaknesses = weaknesses.filter { it.occurrences > 1 || it.masteryPercent > 35 }
        val avgWeaknessMastery = if (practicedWeaknesses.isEmpty()) 0f else (practicedWeaknesses.map { it.masteryPercent }.average() / 100.0).toFloat()
        val todaySessionBonus = if (sessions.any { it.timestampMs >= dayAgo }) 0.35f else 0f
        val practiceRatio = if (sessions.isEmpty()) 0f else (avgWeaknessMastery * 0.65f + todaySessionBonus).coerceIn(0f, 1f)

        // Weighted goal completion percentage (0..100%) grounded in actual logged sessions
        val weighted = if (sessions.isEmpty()) {
            0f
        } else {
            (
                dailyRatio * 0.45f +
                    vocabRatio * 0.20f +
                    bandRatio * 0.20f +
                    practiceRatio * 0.15f
                ).coerceIn(0f, 1f)
        }

        val overallPct = (weighted * 100f).roundToInt().coerceIn(0, 100)
        val mockCount = sessions.count { isSpeakingMockSession(it) }

        return GoalCompletionSnapshot(
            overallPercent = overallPct,
            dailyTimePercent = (dailyRatio * 100f).roundToInt(),
            vocabGoalPercent = (vocabRatio * 100f).roundToInt(),
            bandReadinessPercent = (bandRatio * 100f).roundToInt(),
            practiceGoalPercent = (practiceRatio * 100f).roundToInt(),
            todayMinutes = todayMinutes,
            dailyTargetMinutes = dailyTarget,
            dueVocabCount = dueVocabCount,
            mockTestsCompleted = mockCount,
            totalSessionsCompleted = sessions.size
        )
    }

    fun evaluateProfileRewards(
        profile: LearnerProfileEntity,
        sessions: List<PracticeSessionEntity>,
        vocabCards: List<VocabCardEntity>,
        weaknesses: List<WeaknessRecordEntity>,
        nowMs: Long = System.currentTimeMillis()
    ): ProfileRewardsSummary {
        val goal = computeGoalSnapshot(profile, sessions, vocabCards, weaknesses, nowMs)
        val mockSessions = sessions.filter { isSpeakingMockSession(it) }
        val mockCount = mockSessions.size
        val highestSpeakingBand = maxOf(
            profile.estSpeakingBand,
            sessions.filter { it.module.equals("Speaking", ignoreCase = true) }
                .mapNotNull { it.estimatedBand }
                .maxOrNull() ?: 0.0
        )
        val distinctCoreModules = sessions
            .map { it.module }
            .filter { it in setOf("Speaking", "Writing", "Reading", "Listening") }
            .distinct()
            .size
        val roleplayCount = sessions.count { it.module.equals("Roleplay", ignoreCase = true) }
        val reviewedVocabCount = vocabCards.count { it.reviewCount > 0 }
        val grammarDrillsCount = sessions.count { it.module.equals("Grammar", ignoreCase = true) } +
            weaknesses.count { it.masteryPercent >= 70 }

        val badges = listOf(
            RewardBadge(
                id = "first_mock",
                title = "Examiner Debut",
                subtitle = "1st Speaking Mock",
                criteriaText = "Complete your first timed IELTS Speaking Mock Test in the Examiner Simulator.",
                category = BadgeCategory.MOCK_TESTS,
                tier = BadgeTier.BRONZE,
                icon = Icons.Rounded.Gavel,
                currentValue = mockCount,
                targetValue = 1
            ),
            RewardBadge(
                id = "mock_veteran",
                title = "Mock Veteran",
                subtitle = "3 Speaking Mocks",
                criteriaText = "Complete 3 full timed IELTS Speaking Mock Tests to master exam pacing.",
                category = BadgeCategory.MOCK_TESTS,
                tier = BadgeTier.GOLD,
                icon = Icons.Rounded.WorkspacePremium,
                currentValue = mockCount,
                targetValue = 3
            ),
            RewardBadge(
                id = "band_7_voice",
                title = "Band 7.0+ Voice",
                subtitle = "High Speaking Band",
                criteriaText = "Reach an estimated Speaking Band of 7.0 or higher in a mock or Speaking Lab.",
                category = BadgeCategory.MOCK_TESTS,
                tier = BadgeTier.PLATINUM,
                icon = Icons.Rounded.Mic,
                currentValue = (highestSpeakingBand * 10).roundToInt(),
                targetValue = 70
            ),
            RewardBadge(
                id = "fluency_spark",
                title = "Practice Spark",
                subtitle = "3 Logged Sessions",
                criteriaText = "Complete 3 practice sessions across any IELTS skill lab.",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.EMERALD,
                icon = Icons.Rounded.Bolt,
                currentValue = sessions.size,
                targetValue = 3
            ),
            RewardBadge(
                id = "dedicated_scholar",
                title = "Dedicated Scholar",
                subtitle = "10 Study Sessions",
                criteriaText = "Log 10 completed practice sessions across FluentPath AI.",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.GOLD,
                icon = Icons.Rounded.School,
                currentValue = sessions.size,
                targetValue = 10
            ),
            RewardBadge(
                id = "four_skill_master",
                title = "4-Skill Quartet",
                subtitle = "All IELTS Modules",
                criteriaText = "Complete sessions across Speaking, Writing, Reading, and Listening.",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.SILVER,
                icon = Icons.Rounded.Explore,
                currentValue = distinctCoreModules,
                targetValue = 4
            ),
            RewardBadge(
                id = "real_life_pro",
                title = "Real-Life Explorer",
                subtitle = "2 Live Environments",
                criteriaText = "Practice spoken conversations in at least 2 Real-Life Roleplay environments.",
                category = BadgeCategory.MOCK_TESTS,
                tier = BadgeTier.EMERALD,
                icon = Icons.Rounded.Forum,
                currentValue = roleplayCount,
                targetValue = 2
            ),
            RewardBadge(
                id = "grammar_architect",
                title = "Grammar Architect",
                subtitle = "Mastery Drills",
                criteriaText = "Complete grammar drills or raise tracked weaknesses above 70% mastery.",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.SILVER,
                icon = Icons.Rounded.Psychology,
                currentValue = grammarDrillsCount,
                targetValue = 2
            ),
            RewardBadge(
                id = "streak_flame",
                title = "Streak Keeper",
                subtitle = "3-Day Momentum",
                criteriaText = "Maintain a 3-day active IELTS study streak.",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.BRONZE,
                icon = Icons.Rounded.LocalFireDepartment,
                currentValue = profile.currentStreakDays,
                targetValue = 3
            ),
            RewardBadge(
                id = "daily_champion",
                title = "Goal Champion",
                subtitle = "100% Daily Target",
                criteriaText = "Hit 100% of your daily study minute goal (${profile.dailyStudyMinutes}m).",
                category = BadgeCategory.PRACTICE,
                tier = BadgeTier.PLATINUM,
                icon = Icons.Rounded.EmojiEvents,
                currentValue = goal.dailyTimePercent,
                targetValue = 100
            )
        )

        val totalSessions = sessions.size
        val totalMins = profile.totalMinutesStudied

        val milestones = listOf(
            RewardMilestone(
                level = 1,
                title = "Foundation Explorer",
                description = "Establish your baseline and complete your first practice session.",
                requirementLabel = "${totalSessions.coerceAtMost(1)}/1 session · ${totalMins.coerceAtMost(30)}/30m",
                icon = Icons.Rounded.AutoAwesome,
                accentColor = Color(0xFF2EC4B6),
                progressFraction = ((totalSessions.coerceAtMost(1) / 1f) * 0.5f + (totalMins.coerceAtMost(30) / 30f) * 0.5f).coerceIn(0f, 1f),
                isCompleted = totalSessions >= 1 && totalMins >= 30
            ),
            RewardMilestone(
                level = 2,
                title = "Rising Communicator",
                description = "Build consistent daily habits across core IELTS modules.",
                requirementLabel = "${totalSessions.coerceAtMost(3)}/3 sessions · ${totalMins.coerceAtMost(90)}/90m",
                icon = Icons.Rounded.Verified,
                accentColor = Color(0xFF38BDF8),
                progressFraction = ((totalSessions.coerceAtMost(3) / 3f) * 0.5f + (totalMins.coerceAtMost(90) / 90f) * 0.5f).coerceIn(0f, 1f),
                isCompleted = totalSessions >= 3 && totalMins >= 90
            ),
            RewardMilestone(
                level = 3,
                title = "Mock Exam Challenger",
                description = "Complete your first timed IELTS Speaking Mock Test & 5 sessions.",
                requirementLabel = "${mockCount.coerceAtMost(1)}/1 mock · ${totalSessions.coerceAtMost(5)}/5 sessions",
                icon = Icons.Rounded.Gavel,
                accentColor = Color(0xFFD97745),
                progressFraction = ((mockCount.coerceAtMost(1) / 1f) * 0.6f + (totalSessions.coerceAtMost(5) / 5f) * 0.4f).coerceIn(0f, 1f),
                isCompleted = mockCount >= 1 && totalSessions >= 5
            ),
            RewardMilestone(
                level = 4,
                title = "Band 7.0 Contender",
                description = "Complete 2 Speaking Mocks and log 180+ total minutes of focused study.",
                requirementLabel = "${mockCount.coerceAtMost(2)}/2 mocks · ${totalMins.coerceAtMost(180)}/180m",
                icon = Icons.Rounded.MilitaryTech,
                accentColor = Color(0xFFFFC857),
                progressFraction = ((mockCount.coerceAtMost(2) / 2f) * 0.6f + (totalMins.coerceAtMost(180) / 180f) * 0.4f).coerceIn(0f, 1f),
                isCompleted = mockCount >= 2 && totalMins >= 180
            ),
            RewardMilestone(
                level = 5,
                title = "IELTS Mastery Laureate",
                description = "Complete 3 Speaking Mocks, 300+ study minutes, and reach Band 7.5+ readiness.",
                requirementLabel = "${mockCount.coerceAtMost(3)}/3 mocks · ${reviewedVocabCount.coerceAtMost(8)}/8 vocab · 300m",
                icon = Icons.Rounded.WorkspacePremium,
                accentColor = Color(0xFFA78BFA),
                progressFraction = (
                    (mockCount.coerceAtMost(3) / 3f) * 0.45f +
                        (totalMins.coerceAtMost(300) / 300f) * 0.35f +
                        ((profile.estimatedOverallBand / 7.5).toFloat().coerceIn(0f, 1f)) * 0.20f
                    ).coerceIn(0f, 1f),
                isCompleted = mockCount >= 3 && totalMins >= 300 && profile.estimatedOverallBand >= 7.5
            )
        )

        val earnedBadges = badges.filter { it.isUnlocked }
        val badgeXp = earnedBadges.sumOf { it.tier.xpReward }
        val sessionXp = totalSessions * 45 + mockCount * 120
        val currentRank = milestones.lastOrNull { it.isCompleted }?.title ?: "IELTS Initiate"
        val nextMilestone = milestones.firstOrNull { !it.isCompleted }?.title

        return ProfileRewardsSummary(
            goalSnapshot = goal,
            badges = badges,
            milestones = milestones,
            earnedBadgeCount = earnedBadges.size,
            totalXp = badgeXp + sessionXp,
            currentRankTitle = currentRank,
            nextMilestoneTitle = nextMilestone
        )
    }
}
