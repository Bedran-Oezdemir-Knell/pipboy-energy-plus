package com.example.pipboyenergy

import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestDateUtils
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestDateUtilsTest {
    @Test
    fun normalizesLegacyLocalDateWithoutUtcShift() {
        assertTrue(QuestDateUtils.isSameDay("01.01.2024", "2024-01-01"))
        assertFalse(QuestDateUtils.isSameDay("31.02.2024", "2024-03-02"))
    }

    @Test
    fun oneTimeQuestIsOnlyScheduledForItsTargetDate() {
        val quest = Quest(title = "Einmalig", targetDateString = "02.01.2024")
        assertFalse(QuestDateUtils.isScheduledOn(quest, "2024-01-01"))
        assertTrue(QuestDateUtils.isScheduledOn(quest, "2024-01-02"))
        assertFalse(QuestDateUtils.isScheduledOn(quest, "2024-01-03"))
    }

    @Test
    fun recurringQuestUsesTargetWeekdayAndInterval() {
        val quest = Quest(
            title = "Wöchentlich",
            targetDays = setOf(PlannerDay.MONTAG),
            weekInterval = 2
        )
        assertTrue(QuestDateUtils.isScheduledOn(quest, "2024-01-01"))
        assertFalse(QuestDateUtils.isScheduledOn(quest, "2024-01-08"))
        assertTrue(QuestDateUtils.isScheduledOn(quest, "2024-01-15"))
        assertFalse(QuestDateUtils.isScheduledOn(quest, "2024-01-02"))
    }
}
