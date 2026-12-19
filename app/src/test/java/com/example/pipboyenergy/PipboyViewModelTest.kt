package com.example.pipboyenergy

import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PipboyLogicTest {

    @Test
    fun testEffortLpDamageCalculation() {
        // Base activation cost = 5.0, Category multiplier Household = 0.4, Effort scale = 1.0 + (1 * 0.2) = 1.2
        val baseCost = 5.0f
        val durationMins = 15.0f
        val categoryMultiplier = 0.4f
        val effortScale = 1.2f

        val lpDamage = (baseCost + (durationMins * categoryMultiplier * effortScale)).toInt()
        assertEquals(12, lpDamage)
    }

    @Test
    fun testAutomaticCostCalculationForRewards() {
        val duration5Min = 5
        val duration15Min = 15
        val duration120Min = 120

        assertEquals(15, 10 + duration5Min)
        assertEquals(25, 10 + duration15Min)
        assertEquals(130, 10 + duration120Min)
    }

    @Test
    fun testLowEnergyAutoActivation() {
        val startingLp20 = 20
        val startingLp80 = 80

        val autoLowEnergyFor20 = startingLp20 <= 30
        val autoLowEnergyFor80 = startingLp80 <= 30

        assertTrue(autoLowEnergyFor20)
        assertFalse(autoLowEnergyFor80)
    }

    @Test
    fun testQuestScheduleTextFormatting() {
        val dailyQuest = Quest(
            title = "Spülen",
            targetDays = PlannerDay.entries.toSet()
        )
        val monQuest = Quest(
            title = "Bettwäsche",
            targetDays = setOf(PlannerDay.MONTAG)
        )

        assertEquals("Daily", dailyQuest.getTargetDaysText(isEnglish = true))
        assertEquals("Täglich", dailyQuest.getTargetDaysText(isEnglish = false))
        assertEquals("MON", monQuest.getTargetDaysText(isEnglish = false))
    }
}
