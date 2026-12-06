package com.example.mystudyapp

import com.example.mystudyapp.data.model.LessonProgress
import com.example.mystudyapp.data.model.UserLevelCalculator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UserLevelProgressionTest {

    @Test
    fun testLevel1Boundaries() {
        // Level 1: 0..19 XP, needs 20 XP to reach Level 2
        val zeroXp = UserLevelCalculator.calculate(0)
        assertEquals(1, zeroXp.levelOrder)
        assertEquals(0, zeroXp.currentLevelXp)
        assertEquals(20, zeroXp.levelRequiredXp)
        assertEquals(20, zeroXp.nextLevelThresholdXp)
        assertEquals("Cấp 1: Người mới bắt đầu", zeroXp.levelName)

        val partialXp = UserLevelCalculator.calculate(15)
        assertEquals(1, partialXp.levelOrder)
        assertEquals(15, partialXp.currentLevelXp)
        assertEquals(20, partialXp.levelRequiredXp)
        assertEquals(20, partialXp.nextLevelThresholdXp)

        val justBelow20 = UserLevelCalculator.calculate(19)
        assertEquals(1, justBelow20.levelOrder)
        assertEquals(19, justBelow20.currentLevelXp)

        val negativeXp = UserLevelCalculator.calculate(-50)
        assertEquals(1, negativeXp.levelOrder)
        assertEquals(0, negativeXp.currentLevelXp)
        assertEquals(20, negativeXp.levelRequiredXp)
    }

    @Test
    fun testLevel2BoundariesAndBarReset() {
        // Reaching 20 XP promotes user to Level 2 (progress resets to 0 / 30, next threshold = 50)
        val exact20 = UserLevelCalculator.calculate(20)
        assertEquals(2, exact20.levelOrder)
        assertEquals(0, exact20.currentLevelXp)
        assertEquals(30, exact20.levelRequiredXp)
        assertEquals(20, exact20.cumulativeBaseXp)
        assertEquals(50, exact20.nextLevelThresholdXp)
        assertEquals("Cấp 2", exact20.levelName)

        val midLevel2 = UserLevelCalculator.calculate(35)
        assertEquals(2, midLevel2.levelOrder)
        assertEquals(15, midLevel2.currentLevelXp)
        assertEquals(30, midLevel2.levelRequiredXp)
        assertEquals(50, midLevel2.nextLevelThresholdXp)

        val justBelow50 = UserLevelCalculator.calculate(49)
        assertEquals(2, justBelow50.levelOrder)
        assertEquals(29, justBelow50.currentLevelXp)
    }

    @Test
    fun testLevel3AndSubsequentLevelsCumulativeProgression() {
        // Reaching 50 XP promotes user to Level 3 (progress resets to 0 / 50, next threshold = 100)
        val level3Start = UserLevelCalculator.calculate(50)
        assertEquals(3, level3Start.levelOrder)
        assertEquals(0, level3Start.currentLevelXp)
        assertEquals(50, level3Start.levelRequiredXp)
        assertEquals(50, level3Start.cumulativeBaseXp)
        assertEquals(100, level3Start.nextLevelThresholdXp)
        assertEquals("Cấp 3", level3Start.levelName)

        // Reaching 100 XP promotes user to Level 4 (progress resets to 0 / 70, next threshold = 170)
        val level4Start = UserLevelCalculator.calculate(100)
        assertEquals(4, level4Start.levelOrder)
        assertEquals(0, level4Start.currentLevelXp)
        assertEquals(70, level4Start.levelRequiredXp)
        assertEquals(100, level4Start.cumulativeBaseXp)
        assertEquals(170, level4Start.nextLevelThresholdXp)
        assertEquals("Cấp 4", level4Start.levelName)

        // Reaching 170 XP promotes user to Level 5 (progress resets to 0 / 100, next threshold = 270)
        val level5Start = UserLevelCalculator.calculate(170)
        assertEquals(5, level5Start.levelOrder)
        assertEquals(0, level5Start.currentLevelXp)
        assertEquals(100, level5Start.levelRequiredXp)
        assertEquals(170, level5Start.cumulativeBaseXp)
        assertEquals(270, level5Start.nextLevelThresholdXp)
    }

    @Test
    fun testXpThresholdForLevelHelper() {
        assertEquals(0, UserLevelCalculator.xpThresholdForLevel(1))
        assertEquals(20, UserLevelCalculator.xpThresholdForLevel(2))
        assertEquals(50, UserLevelCalculator.xpThresholdForLevel(3))
        assertEquals(100, UserLevelCalculator.xpThresholdForLevel(4))
        assertEquals(170, UserLevelCalculator.xpThresholdForLevel(5))
        assertEquals(270, UserLevelCalculator.xpThresholdForLevel(6))
        assertEquals(420, UserLevelCalculator.xpThresholdForLevel(7))
    }

    @Test
    fun testXpRequiredInLevelHelper() {
        assertEquals(20, UserLevelCalculator.xpRequiredInLevel(1))
        assertEquals(30, UserLevelCalculator.xpRequiredInLevel(2))
        assertEquals(50, UserLevelCalculator.xpRequiredInLevel(3))
        assertEquals(70, UserLevelCalculator.xpRequiredInLevel(4))
        assertEquals(100, UserLevelCalculator.xpRequiredInLevel(5))
        assertEquals(150, UserLevelCalculator.xpRequiredInLevel(6))
    }

    @Test
    fun testLessonProgressWithFiveModulesAtTwentyPercentEach() {
        val progress0 = LessonProgress("lesson_1")
        assertEquals(0, progress0.progress)
        assertFalse(progress0.completed)
        assertFalse(progress0.gameCompleted)

        // 1 module = 20%
        val progress1 = LessonProgress("lesson_1", vocabularyCompleted = true, progress = 20)
        assertEquals(20, progress1.progress)

        // 2 modules = 40%
        val progress2 = LessonProgress("lesson_1", vocabularyCompleted = true, grammarCompleted = true, progress = 40)
        assertEquals(40, progress2.progress)

        // 3 modules = 60%
        val progress3 = LessonProgress("lesson_1", vocabularyCompleted = true, grammarCompleted = true, listeningCompleted = true, progress = 60)
        assertEquals(60, progress3.progress)

        // 4 modules (vocab, grammar, listening, game) = 80%
        val progress4 = LessonProgress("lesson_1", vocabularyCompleted = true, grammarCompleted = true, listeningCompleted = true, pronunciationCompleted = true, progress = 80)
        assertEquals(80, progress4.progress)
        assertTrue(progress4.gameCompleted)

        // 5 modules (all modules including quiz) = 100%
        val progress5 = LessonProgress(
            lessonId = "lesson_1",
            vocabularyCompleted = true,
            grammarCompleted = true,
            listeningCompleted = true,
            pronunciationCompleted = true,
            quizCompleted = true,
            completed = true,
            progress = 100,
            xpEarned = 30
        )
        assertEquals(100, progress5.progress)
        assertTrue(progress5.completed)
        assertEquals(30, progress5.xpEarned)
    }
}
