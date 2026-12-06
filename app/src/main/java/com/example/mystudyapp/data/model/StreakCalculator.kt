package com.example.mystudyapp.data.model

data class StreakUpdateResult(
    val newStreak: Int,
    val newLongestStreak: Int,
    val didIncrementOrStartToday: Boolean,
    val wasResetAfterMiss: Boolean
)

object StreakCalculator {

    /**
     * Resolves the currently active streak for display.
     * If the user did not study today AND did not study yesterday (missed >= 1 day),
     * the streak is lost and returns 0.
     */
    fun resolveEffectiveStreak(
        storedStreak: Int,
        lastActiveDate: String?,
        todayStr: String,
        yesterdayStr: String
    ): Int {
        if (storedStreak <= 0 || lastActiveDate.isNullOrBlank()) return 0
        return if (lastActiveDate == todayStr || lastActiveDate == yesterdayStr) {
            storedStreak
        } else {
            0
        }
    }

    /**
     * Evaluates what the streak should become when the user opens the app / studies today.
     * - Same day (todayStr): keeps current streak (or sets to 1 if it was 0).
     * - Consecutive day (yesterdayStr): increments streak by 1.
     * - Missed 1+ days (older than yesterdayStr or null): resets streak to 1.
     */
    fun evaluateStreakForToday(
        currentStreak: Int,
        longestStreak: Int,
        lastActiveDate: String?,
        todayStr: String,
        yesterdayStr: String
    ): StreakUpdateResult {
        return when (lastActiveDate) {
            todayStr -> {
                if (currentStreak <= 0) {
                    val streak = 1
                    StreakUpdateResult(
                        newStreak = streak,
                        newLongestStreak = maxOf(longestStreak, streak),
                        didIncrementOrStartToday = true,
                        wasResetAfterMiss = false
                    )
                } else {
                    StreakUpdateResult(
                        newStreak = currentStreak,
                        newLongestStreak = maxOf(longestStreak, currentStreak),
                        didIncrementOrStartToday = false,
                        wasResetAfterMiss = false
                    )
                }
            }
            yesterdayStr -> {
                val newStreak = currentStreak.coerceAtLeast(0) + 1
                StreakUpdateResult(
                    newStreak = newStreak,
                    newLongestStreak = maxOf(longestStreak, newStreak),
                    didIncrementOrStartToday = true,
                    wasResetAfterMiss = false
                )
            }
            else -> {
                val newStreak = 1
                StreakUpdateResult(
                    newStreak = newStreak,
                    newLongestStreak = maxOf(longestStreak, newStreak),
                    didIncrementOrStartToday = true,
                    wasResetAfterMiss = currentStreak > 0 && !lastActiveDate.isNullOrBlank()
                )
            }
        }
    }
}
