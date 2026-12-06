package com.example.mystudyapp

import com.example.mystudyapp.data.model.StreakCalculator
import com.example.mystudyapp.ui.component.shared.getStreakTierStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StreakCalculatorTest {

    private val today = "2026-12-06"
    private val yesterday = "2026-12-05"
    private val twoDaysAgo = "2026-12-04"

    @Test
    fun resolveEffectiveStreakResetsToZeroWhenMissedOneOrMoreDays() {
        assertEquals(10, StreakCalculator.resolveEffectiveStreak(10, today, today, yesterday))
        assertEquals(10, StreakCalculator.resolveEffectiveStreak(10, yesterday, today, yesterday))

        // Missed yesterday (last active 2 days ago) -> streak is lost (0)
        assertEquals(0, StreakCalculator.resolveEffectiveStreak(10, twoDaysAgo, today, yesterday))
        assertEquals(0, StreakCalculator.resolveEffectiveStreak(10, null, today, yesterday))
    }

    @Test
    fun evaluateStreakIncrementsOnConsecutiveDayAndResetsOnMiss() {
        // Consecutive day: 29 -> 30
        val consecutive = StreakCalculator.evaluateStreakForToday(
            currentStreak = 29,
            longestStreak = 29,
            lastActiveDate = yesterday,
            todayStr = today,
            yesterdayStr = yesterday
        )
        assertEquals(30, consecutive.newStreak)
        assertEquals(30, consecutive.newLongestStreak)
        assertTrue(consecutive.didIncrementOrStartToday)
        assertFalse(consecutive.wasResetAfterMiss)

        // Same day: stays 30, does not increment again
        val sameDay = StreakCalculator.evaluateStreakForToday(
            currentStreak = 30,
            longestStreak = 30,
            lastActiveDate = today,
            todayStr = today,
            yesterdayStr = yesterday
        )
        assertEquals(30, sameDay.newStreak)
        assertFalse(sameDay.didIncrementOrStartToday)

        // Missed a day (last active 2 days ago): resets to 1, keeps longestStreak = 30
        val missed = StreakCalculator.evaluateStreakForToday(
            currentStreak = 30,
            longestStreak = 30,
            lastActiveDate = twoDaysAgo,
            todayStr = today,
            yesterdayStr = yesterday
        )
        assertEquals(1, missed.newStreak)
        assertEquals(30, missed.newLongestStreak)
        assertTrue(missed.didIncrementOrStartToday)
        assertTrue(missed.wasResetAfterMiss)
    }

    @Test
    fun streakFlameColorsProgressAcrossTiers() {
        val tier0 = getStreakTierStyle(0)
        val tier1 = getStreakTierStyle(15)
        val tier30 = getStreakTierStyle(30)
        val tier100 = getStreakTierStyle(100)
        val tier200 = getStreakTierStyle(200)

        assertNotEquals(tier0.flameTopColor, tier1.flameTopColor)
        assertNotEquals(tier1.flameTopColor, tier30.flameTopColor)
        assertNotEquals(tier30.flameTopColor, tier100.flameTopColor)
        assertNotEquals(tier100.flameTopColor, tier200.flameTopColor)
    }
}
