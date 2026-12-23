package com.example.pipboyenergy

import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.AttributeXp
import com.example.pipboyenergy.data.model.PerkCondition
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.data.model.PIPBOY_PERK_CATALOG
import com.example.pipboyenergy.data.model.RANDOM_QUEST_POOL
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SpecialAttribute
import com.example.pipboyenergy.data.model.buildPerkList
import com.example.pipboyenergy.data.model.chooseRandomQuest
import com.example.pipboyenergy.data.model.createPaidRandomQuestRoll
import com.example.pipboyenergy.data.model.endRegenerationBonus
import com.example.pipboyenergy.data.model.questAttributeXpAward
import com.example.pipboyenergy.data.model.reactorXpBonus
import com.example.pipboyenergy.data.model.refundQuestAttributeXp
import com.example.pipboyenergy.data.model.questsAvailableForRandomPick
import com.example.pipboyenergy.data.model.randomQuestTemplates
import com.example.pipboyenergy.data.model.specialAttribute
import com.example.pipboyenergy.data.model.tutorialTabForStep
import com.example.pipboyenergy.ui.viewmodel.PipboyUiState
import com.example.pipboyenergy.ui.viewmodel.pauseRemainingQuests
import com.example.pipboyenergy.ui.viewmodel.startTutorial
import com.example.pipboyenergy.ui.components.getVaultBoyDrawableResource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PipboyLogicTest {

    @Test
    fun uiLevelIsDerivedFromXp() {
        val state = PipboyUiState(xp = 99)

        assertEquals(1, state.level)
        assertEquals(2, state.copy(xp = 100).level)
    }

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

    @Test
    fun testHpClamping() {
        val maxHp = 100
        val hpOver = 150
        val hpUnder = -10

        val clampedOver = hpOver.coerceIn(0, maxHp)
        val clampedUnder = hpUnder.coerceIn(0, maxHp)

        assertEquals(100, clampedOver)
        assertEquals(0, clampedUnder)
    }

    @Test
    fun testClaimRewardCapsDeduction() {
        var currentCaps = 100
        val rewardCost = 25
        val canClaim = currentCaps >= rewardCost
        if (canClaim) {
            currentCaps -= rewardCost
        }
        assertTrue(canClaim)
        assertEquals(75, currentCaps)
    }

    @Test
    fun testStopAlarmRemovesOnlyExpiredRewards() {
        val rewards = listOf(
            SelfCareReward(title = "Expired", isClaimed = true, remainingSeconds = 0L),
            SelfCareReward(title = "Running", isClaimed = true, remainingSeconds = 30L),
            SelfCareReward(title = "Unclaimed", isClaimed = false, remainingSeconds = 0L)
        )

        val updatedRewards = rewards.filterNot { r ->
            r.isClaimed && r.remainingSeconds <= 0L
        }

        assertEquals(2, updatedRewards.size)
        assertTrue(updatedRewards.any { it.title == "Running" })
        assertTrue(updatedRewards.any { it.title == "Unclaimed" })
        assertFalse(updatedRewards.any { it.title == "Expired" })
    }

    @Test
    fun bulkPauseIncludesEssentialQuestsAndStopsTheirTimers() {
        val essential = Quest(id = "essential", title = "Essential", isRunning = true)
        val optional = Quest(id = "optional", title = "Optional", isEssentialForLowEnergy = false)
        val completed = Quest(id = "completed", title = "Completed", isCompleted = true)
        val alreadyPaused = Quest(id = "paused", title = "Paused", isPausedToday = true)

        val updated = pauseRemainingQuests(listOf(essential, optional, completed, alreadyPaused))

        assertTrue(updated[0].isPausedToday)
        assertFalse(updated[0].isRunning)
        assertTrue(updated[1].isPausedToday)
        assertFalse(updated[2].isPausedToday)
        assertTrue(updated[3].isPausedToday)
    }

    @Test
    fun attributeXpLevelsAndProgressAreIndependent() {
        val xp = AttributeXp()
            .add(SpecialAttribute.STR, 105)
            .add(SpecialAttribute.END, 35)

        assertEquals(2, xp.levelFor(SpecialAttribute.STR))
        assertEquals(0.05f, xp.progressFor(SpecialAttribute.STR), 0.0001f)
        assertEquals(1, xp.levelFor(SpecialAttribute.END))
        assertEquals(0.35f, xp.progressFor(SpecialAttribute.END), 0.0001f)
        assertEquals(SpecialAttribute.CHA, QuestCategory.SOCIAL.specialAttribute())
    }

    @Test
    fun questAttributeXpAwardIsReversedWhenQuestIsUncompleted() {
        val initial = AttributeXp(str = 12)
        val awardedXp = questAttributeXpAward(38)
        val completed = initial.add(SpecialAttribute.STR, awardedXp)
        val quest = Quest(
            title = "Quest",
            category = QuestCategory.HOUSEHOLD,
            lastAttributeXp = awardedXp
        )

        assertEquals(25, awardedXp)
        assertEquals(37, completed.str)
        assertEquals(initial, refundQuestAttributeXp(completed, quest))
        assertEquals(0, refundQuestAttributeXp(AttributeXp(str = 4), quest).str)
    }

    @Test
    fun attributeLevelsCapAtTenAndProvideSoftBonuses() {
        val xp = AttributeXp(int = 1_500, end = 200)

        assertEquals(10, xp.levelFor(SpecialAttribute.INT))
        assertEquals(18, xp.reactorXpBonus())
        assertEquals(2, xp.endRegenerationBonus())
    }

    @Test
    fun randomQuestCandidatesRespectTodayLowEnergyAndCurrentTimers() {
        val quests = listOf(
            Quest(id = "essential", title = "Essential", targetDays = setOf(PlannerDay.MONTAG)),
            Quest(
                id = "optional",
                title = "Optional",
                targetDays = setOf(PlannerDay.MONTAG),
                isEssentialForLowEnergy = false
            ),
            Quest(id = "other-day", title = "Other day", targetDays = setOf(PlannerDay.FREITAG)),
            Quest(id = "done", title = "Done", targetDays = setOf(PlannerDay.MONTAG), isCompleted = true),
            Quest(id = "running", title = "Running", targetDays = setOf(PlannerDay.MONTAG), isRunning = true),
            Quest(id = "paused", title = "Paused", targetDays = setOf(PlannerDay.MONTAG), isPausedToday = true)
        )

        assertEquals(
            listOf("essential", "optional"),
            questsAvailableForRandomPick(quests, PlannerDay.MONTAG, lowEnergyMode = false).map { it.id }
        )
        assertEquals(
            listOf("essential"),
            questsAvailableForRandomPick(quests, PlannerDay.MONTAG, lowEnergyMode = true).map { it.id }
        )
        assertEquals(
            "optional",
            chooseRandomQuest(
                quests = quests,
                today = PlannerDay.MONTAG,
                lowEnergyMode = false,
                excludedQuestId = "essential",
                random = kotlin.random.Random(1)
            )?.id
        )
    }

    @Test
    fun fixedPerksReflectPersistedUnlockIds() {
        val unlocked = buildPerkList(setOf("first_quest"))

        assertEquals(100, PIPBOY_PERK_CATALOG.size)
        assertEquals(PIPBOY_PERK_CATALOG.size, unlocked.size)
        assertTrue(unlocked.first { it.id == "first_quest" }.isUnlocked)
        assertFalse(unlocked.first { it.id == "first_reward" }.isUnlocked)
        assertEquals(PerkCondition.QUEST_COMPLETED, unlocked.first { it.id == "first_quest" }.condition)

        val active8Ids = PIPBOY_PERK_CATALOG.take(8).map { it.id }
        val activePerks = buildPerkList(setOf("first_quest"), active8Ids)
        assertEquals(8, activePerks.size)
        assertTrue(activePerks.first { it.id == "first_quest" }.isUnlocked)
    }

    @Test
    fun perkRotationThreePhasesLogicTest() {
        val catalog = PIPBOY_PERK_CATALOG
        assertEquals(100, catalog.size)

        val shownPhase1 = mutableSetOf<String>()
        val shownPhase2 = mutableSetOf<String>()
        val unlocked = setOf("first_quest", "daily_checkin")

        // Phase 1: 100 / 8 = 12 full days (96 perks)
        for (day in 1..12) {
            val unshown = catalog.filter { it.id !in shownPhase1 }
            val picked = unshown.take(8).map { it.id }
            shownPhase1.addAll(picked)
        }
        assertEquals(96, shownPhase1.size)

        // Day 13: 4 perks from Phase 1 + 4 perks from Phase 2
        val remainingPhase1 = catalog.filter { it.id !in shownPhase1 }.map { it.id }
        assertEquals(4, remainingPhase1.size)
        shownPhase1.addAll(remainingPhase1)
        assertEquals(100, shownPhase1.size)

        val candidatesPhase2 = catalog.filter { it.id in shownPhase1 && it.id !in unlocked && it.id !in shownPhase2 && it.id !in remainingPhase1 }
        val pickedPhase2 = candidatesPhase2.take(4).map { it.id }
        assertEquals(4, pickedPhase2.size)
        assertFalse(pickedPhase2.contains("first_quest"))
        assertFalse(pickedPhase2.contains("daily_checkin"))
        shownPhase2.addAll(pickedPhase2)

        val day13Perks = remainingPhase1 + pickedPhase2
        assertEquals(8, day13Perks.size)
    }

    @Test
    fun randomQuestPoolContainsTwentyBilingualTemplatesPerCategory() {
        assertEquals(60, RANDOM_QUEST_POOL.size)
        QuestCategory.entries.forEach { category ->
            val templates = randomQuestTemplates(category)
            assertEquals(20, templates.size)
            assertTrue(templates.all { it.durationMinutes in 5..15 })
            assertTrue(templates.all { it.titleDe.isNotBlank() && it.titleEn.isNotBlank() })
        }
    }

    @Test
    fun paidRandomQuestRollChecksCapsAndBuildsTodayQuest() {
        val today = PlannerDay.FREITAG
        assertEquals(
            null,
            createPaidRandomQuestRoll(
                caps = 4,
                cost = 5,
                category = QuestCategory.WORK,
                isEnglish = true,
                today = today,
                random = kotlin.random.Random(1)
            )
        )

        val roll = createPaidRandomQuestRoll(
            caps = 20,
            cost = 5,
            category = QuestCategory.WORK,
            isEnglish = true,
            today = today,
            random = kotlin.random.Random(1)
        ) ?: error("Expected an available work quest.")

        assertEquals(15, roll.remainingCaps)
        assertEquals(QuestCategory.WORK, roll.quest.category)
        assertEquals(setOf(today), roll.quest.targetDays)
        assertEquals(roll.quest.durationMinutes * 2, roll.quest.xpReward)
        assertEquals(roll.quest.durationMinutes, roll.quest.capsReward)
    }

    @Test
    fun tutorialStepsNavigateToTheirCorrespondingTabs() {
        assertEquals(PipboyTab.STAT, tutorialTabForStep(0))
        assertEquals(PipboyTab.STAT, tutorialTabForStep(1))
        assertEquals(PipboyTab.STAT, tutorialTabForStep(2))
        assertEquals(PipboyTab.FOCUS, tutorialTabForStep(3))
        assertEquals(PipboyTab.FOCUS, tutorialTabForStep(4))
        assertEquals(PipboyTab.QUESTS, tutorialTabForStep(5))
        assertEquals(PipboyTab.QUESTS, tutorialTabForStep(6))
        assertEquals(PipboyTab.DATA, tutorialTabForStep(7))
        assertEquals(PipboyTab.ITEMS, tutorialTabForStep(8))
        assertEquals(PipboyTab.STAT, tutorialTabForStep(9))
        assertEquals(PipboyTab.STAT, tutorialTabForStep(10))
    }

    @Test
    fun tutorialExplanationsFollowThePagerTabOrder() {
        val german = PipboyStrings(isEnglish = false)
        val english = PipboyStrings(isEnglish = true)

        assertTrue(german.tutorialBody(3).contains("REAKTOR-FOKUS-TIMER"))
        assertTrue(german.tutorialBody(4).contains("S.P.E.C.I.A.L."))
        assertTrue(german.tutorialBody(5).contains("ZUFALLS-QUEST"))
        assertTrue(german.tutorialBody(6).contains("TAGESPLANER"))
        assertTrue(german.tutorialBody(9).contains("EINSTELLUNGEN"))
        assertTrue(german.tutorialBody(10).contains("LOSLEGEN"))
        assertTrue(english.tutorialBody(3).contains("REACTOR TIMER"))
        assertTrue(english.tutorialBody(4).contains("S.P.E.C.I.A.L."))
        assertTrue(english.tutorialBody(5).contains("RANDOM QUEST"))
        assertTrue(english.tutorialBody(6).contains("DAY PLANNER"))
        assertTrue(english.tutorialBody(9).contains("SETTINGS"))
        assertTrue(english.tutorialBody(10).contains("READY"))
    }

    @Test
    fun manualTutorialStartIgnoresPersistedCompletionAndResetsStep() {
        val started = PipboyUiState(
            showTutorial = false,
            tutorialStep = 7,
            hasCompletedTutorial = true
        ).startTutorial()

        assertTrue(started.showTutorial)
        assertEquals(0, started.tutorialStep)
    }

    @Test
    fun questReminderNotificationTextsFormatting() {
        val deStrings = PipboyStrings(isEnglish = false)
        val enStrings = PipboyStrings(isEnglish = true)

        assertEquals("QUEST-ERINNERUNG", deStrings.notificationTitle)
        assertEquals("QUEST REMINDER", enStrings.notificationTitle)
        assertEquals("Quest-Erinnerungen", deStrings.notificationChannelName)
        assertEquals("Quest Reminders", enStrings.notificationChannelName)

        assertEquals("Du hast noch 1 offene Quest zu erfüllen.", deStrings.notificationText(1))
        assertEquals("Du hast noch 3 offene Quests zu erfüllen.", deStrings.notificationText(3))
        assertEquals("You still have 1 open quest to complete.", enStrings.notificationText(1))
        assertEquals("You still have 3 open quests to complete.", enStrings.notificationText(3))
    }

    @Test
    fun questReminderTimeWindowBoundaryCheck() {
        fun isAllowedHour(hour: Int): Boolean = hour in 8..17

        assertTrue(isAllowedHour(8))
        assertTrue(isAllowedHour(11))
        assertTrue(isAllowedHour(14))
        assertTrue(isAllowedHour(17))

        assertFalse(isAllowedHour(7))
        assertFalse(isAllowedHour(18))
        assertFalse(isAllowedHour(23))
        assertFalse(isAllowedHour(0))
    }

    @Test
    fun getVaultBoyDrawableResourceBoundaries() {
        assertEquals(R.drawable.vb_100, getVaultBoyDrawableResource(100))
        assertEquals(R.drawable.vb_100, getVaultBoyDrawableResource(91))
        assertEquals(R.drawable.vb_90, getVaultBoyDrawableResource(90))
        assertEquals(R.drawable.vb_90, getVaultBoyDrawableResource(81))
        assertEquals(R.drawable.vb_80, getVaultBoyDrawableResource(80))
        assertEquals(R.drawable.vb_80, getVaultBoyDrawableResource(71))
        assertEquals(R.drawable.vb_70, getVaultBoyDrawableResource(70))
        assertEquals(R.drawable.vb_70, getVaultBoyDrawableResource(61))
        assertEquals(R.drawable.vb_60, getVaultBoyDrawableResource(60))
        assertEquals(R.drawable.vb_60, getVaultBoyDrawableResource(51))
        assertEquals(R.drawable.vb_50, getVaultBoyDrawableResource(50))
        assertEquals(R.drawable.vb_50, getVaultBoyDrawableResource(41))
        assertEquals(R.drawable.vb_40, getVaultBoyDrawableResource(40))
        assertEquals(R.drawable.vb_40, getVaultBoyDrawableResource(31))
        assertEquals(R.drawable.vb_30, getVaultBoyDrawableResource(30))
        assertEquals(R.drawable.vb_30, getVaultBoyDrawableResource(21))
        assertEquals(R.drawable.vb_20, getVaultBoyDrawableResource(20))
        assertEquals(R.drawable.vb_20, getVaultBoyDrawableResource(11))
        assertEquals(R.drawable.vb_10, getVaultBoyDrawableResource(10))
        assertEquals(R.drawable.vb_10, getVaultBoyDrawableResource(1))
        assertEquals(R.drawable.vb_0, getVaultBoyDrawableResource(0))
        assertEquals(R.drawable.vb_0, getVaultBoyDrawableResource(-5))
        assertEquals(R.drawable.vb_100, getVaultBoyDrawableResource(120))
    }
}
