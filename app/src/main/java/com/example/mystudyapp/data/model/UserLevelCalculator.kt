package com.example.mystudyapp.data.model

data class UserLevelInfo(
    val levelOrder: Int,
    val levelName: String,
    val currentLevelXp: Int,       // XP progress within this level (resets to 0 upon reaching new level)
    val levelRequiredXp: Int,      // Additional XP required within this level
    val cumulativeBaseXp: Int,     // Cumulative XP at the start of this level
    val nextLevelThresholdXp: Int  // Cumulative XP needed to reach next level
) {
    val requiredXp: Int
        get() = levelRequiredXp
}

object UserLevelCalculator {
    private val LEVEL_THRESHOLDS = intArrayOf(
        0,    // Level 1: 0 .. 19 XP (needs 20 XP)
        20,   // Level 2: 20 .. 49 XP (needs +30 XP)
        50,   // Level 3: 50 .. 99 XP (needs +50 XP)
        100,  // Level 4: 100 .. 169 XP (needs +70 XP)
        170,  // Level 5: 170 .. 269 XP (needs +100 XP)
        270   // Level 6: 270 .. 419 XP (needs +150 XP)
    )

    /**
     * Determines the user's level, level progress, and cumulative thresholds:
     * - Level 1: 0..19 XP. Needs 20 XP to reach Level 2.
     * - Level 2: 20..49 XP. Needs +30 XP (total 50 XP) to reach Level 3.
     * - Level 3: 50..99 XP. Needs +50 XP (total 100 XP) to reach Level 4.
     * - Level 4: 100..169 XP. Needs +70 XP (total 170 XP) to reach Level 5.
     * - Level 5: 170..269 XP. Needs +100 XP (total 270 XP) to reach Level 6.
     * - Level k >= 6: increments by 150 + (k - 6) * 50 per level.
     */
    fun calculate(userXp: Int, customLevelName: String? = null): UserLevelInfo {
        val safeXp = userXp.coerceAtLeast(0)

        var currentLevel = 1
        while (true) {
            val base = xpThresholdForLevel(currentLevel)
            val nextThreshold = xpThresholdForLevel(currentLevel + 1)
            if (safeXp < nextThreshold) {
                val neededInLevel = nextThreshold - base
                val currentLevelXp = safeXp - base
                val resolvedName = if (customLevelName.isNullOrBlank()) {
                    if (currentLevel == 1) "Cấp 1: Người mới bắt đầu" else "Cấp $currentLevel"
                } else if (currentLevel == 1 || customLevelName.contains("$currentLevel")) {
                    customLevelName
                } else {
                    "Cấp $currentLevel"
                }

                return UserLevelInfo(
                    levelOrder = currentLevel,
                    levelName = resolvedName,
                    currentLevelXp = currentLevelXp,
                    levelRequiredXp = neededInLevel,
                    cumulativeBaseXp = base,
                    nextLevelThresholdXp = nextThreshold
                )
            }
            currentLevel++
        }
    }

    /**
     * Returns the cumulative XP threshold required to reach a specific level order.
     */
    fun xpThresholdForLevel(levelOrder: Int): Int {
        if (levelOrder <= 1) return 0
        val idx = levelOrder - 1
        if (idx < LEVEL_THRESHOLDS.size) {
            return LEVEL_THRESHOLDS[idx]
        }
        var threshold = LEVEL_THRESHOLDS.last()
        for (level in LEVEL_THRESHOLDS.size until levelOrder) {
            // Level 6 (index 5 -> 6): +150, Level 7: +200, ...
            val step = 150 + (level - LEVEL_THRESHOLDS.size) * 50
            threshold += step
        }
        return threshold
    }

    /**
     * Returns the additional XP required in a specific level to reach the next level.
     */
    fun xpRequiredInLevel(levelOrder: Int): Int {
        val safeOrder = levelOrder.coerceAtLeast(1)
        return xpThresholdForLevel(safeOrder + 1) - xpThresholdForLevel(safeOrder)
    }
}
