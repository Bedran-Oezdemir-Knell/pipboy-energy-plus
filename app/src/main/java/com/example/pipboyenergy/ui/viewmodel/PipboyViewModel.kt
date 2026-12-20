package com.example.pipboyenergy.ui.viewmodel

import android.app.Application
import android.util.Log
import com.example.pipboyenergy.BuildConfig
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.AttributeXp
import com.example.pipboyenergy.data.model.MicroStep
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.Perk
import com.example.pipboyenergy.data.model.PerkCondition
import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.StaticNoiseLevel
import com.example.pipboyenergy.data.model.SpecialAttribute
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SurvivalHabit
import com.example.pipboyenergy.data.model.buildPerkList
import com.example.pipboyenergy.data.model.createPaidRandomQuestRoll
import com.example.pipboyenergy.data.model.endRegenerationBonus
import com.example.pipboyenergy.data.model.questAttributeXpAward
import com.example.pipboyenergy.data.model.reactorXpBonus
import com.example.pipboyenergy.data.model.refundQuestAttributeXp
import com.example.pipboyenergy.data.model.specialAttribute
import com.example.pipboyenergy.data.model.tutorialTabForStep
import com.example.pipboyenergy.data.repository.PipboyRepository
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

data class PipboyUiState(
    val selectedTab: PipboyTab = PipboyTab.STAT,
    val themeStyle: PipboyThemeStyle = PipboyThemeStyle.GREEN,
    val isEnglish: Boolean = false,
    val selectedCountry: String = "DE",
    val isAlarmActive: Boolean = false,
    val isDailyCheckinNeeded: Boolean = false,
    val showWhatsNew: Boolean = false,
    val showTutorial: Boolean = false,
    val tutorialStep: Int = 0,
    val hasCompletedTutorial: Boolean = false,
    val logLockEnabled: Boolean = false,
    val staticNoiseLevel: StaticNoiseLevel = StaticNoiseLevel.OFF,
    val arschtrittEnabled: Boolean = false,
    val overseerSlot10: Boolean = true,
    val overseerSlot15: Boolean = true,
    val overseerSlot18: Boolean = true,
    val customR: Int = 0,
    val customG: Int = 255,
    val customB: Int = 102,
    val userName: String = "Vault-Bewohner",
    val vaultNumber: String = "Vault 101",
    val isLoggedIn: Boolean = false,
    val lowEnergyMode: Boolean = false,
    val currentHp: Int = 80,
    val maxHp: Int = 100,
    val currentAp: Int = 5,
    val maxAp: Int = 10,
    val xp: Int = 0,
    val attributeXp: AttributeXp = AttributeXp(),
    val perks: List<Perk> = buildPerkList(emptySet()),
    val level: Int = 1,
    val caps: Int = 50,
    val quests: List<Quest> = emptyList(),
    val survivalHabits: List<SurvivalHabit> = emptyList(),
    val moodLogs: List<MoodLog> = emptyList(),
    val journalEntries: List<JournalEntry> = emptyList(),
    val rewards: List<SelfCareReward> = emptyList()
)

internal fun PipboyUiState.startTutorial(): PipboyUiState =
    copy(
        showTutorial = true,
        tutorialStep = 0,
        selectedTab = tutorialTabForStep(0)
    )

class PipboyViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PipboyRepository(application)

    private val _uiState = MutableStateFlow(PipboyUiState())
    val uiState: StateFlow<PipboyUiState> = _uiState.asStateFlow()

    private var backgroundTimerJob: Job? = null

    init {
        loadDataFromRepository()
    }

    private fun startBackgroundTickerIfNeeded() {
        if (backgroundTimerJob?.isActive == true) return
        backgroundTimerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val hasRunningQuests = _uiState.value.quests.any { it.isRunning }
                val hasRunningRewards = _uiState.value.rewards.any { it.isTimerRunning }

                checkArschtrittReminder()

                if (hasRunningQuests || hasRunningRewards) {
                    var alarmTriggered = false

                    val updatedQuests = _uiState.value.quests.map { q ->
                        if (q.isRunning) {
                            val curElapsed = q.elapsedSeconds
                            q.copy(
                                baseElapsedSeconds = curElapsed,
                                startTimeMillis = System.currentTimeMillis()
                            )
                        } else q
                    }

                    val updatedRewards = _uiState.value.rewards.map { r ->
                        if (r.isTimerRunning && r.remainingSeconds > 0L) {
                            val nextSec = r.remainingSeconds - 1L
                            if (nextSec <= 0L) {
                                alarmTriggered = true
                                r.copy(remainingSeconds = 0L, isTimerRunning = false)
                            } else {
                                r.copy(remainingSeconds = nextSec)
                            }
                        } else r
                    }

                    if (updatedQuests != _uiState.value.quests) {
                        repository.saveQuests(updatedQuests)
                    }
                    if (updatedRewards != _uiState.value.rewards || alarmTriggered) {
                        repository.saveRewards(updatedRewards)
                    }

                    _uiState.update {
                        it.copy(
                            quests = updatedQuests,
                            rewards = updatedRewards,
                            isAlarmActive = if (alarmTriggered) true else it.isAlarmActive
                        )
                    }
                } else {
                    // Even if no timers are running, check arschtritt periodically
                    if (!_uiState.value.arschtrittEnabled) {
                        break
                    }
                }
            }
            backgroundTimerJob = null
        }
    }

    private fun unlockAttributePerks(attributeXp: AttributeXp) {
        if (attributeXp.levelFor(SpecialAttribute.STR) >= 3) unlockPerksFor(PerkCondition.STR_LEVEL_THREE)
        if (attributeXp.levelFor(SpecialAttribute.INT) >= 3) unlockPerksFor(PerkCondition.INT_LEVEL_THREE)
        if (attributeXp.levelFor(SpecialAttribute.CHA) >= 3) unlockPerksFor(PerkCondition.CHA_LEVEL_THREE)
        if (attributeXp.levelFor(SpecialAttribute.END) >= 3) unlockPerksFor(PerkCondition.END_LEVEL_THREE)
    }

    private fun checkArschtrittReminder() {
        if (!_uiState.value.arschtrittEnabled) return

        val calendar = java.util.Calendar.getInstance()
        val hour = calendar.get(java.util.Calendar.HOUR_OF_DAY)
        val minute = calendar.get(java.util.Calendar.MINUTE)

        val targetHour = when (hour) {
            10, 15, 18 -> hour
            else -> return
        }

        if (minute > 15) return

        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val slotKey = "${todayStr}_$targetHour"

        if (repository.lastArschtrittSlot == slotKey) return

        val hasPendingQuests = _uiState.value.quests.any { !it.isCompleted }
        if (hasPendingQuests) {
            repository.lastArschtrittSlot = slotKey
            _uiState.update { it.copy(isAlarmActive = true) }
        }
    }

    private fun loadDataFromRepository() {
        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val checkinNeeded = (repository.lastLoginDate != todayStr && repository.isLoggedIn)

        val rawQuests = repository.loadQuests()
        val loadedQuests = if (checkinNeeded) {
            rawQuests.map { it.copy(isPausedToday = false) }
        } else {
            rawQuests
        }
        if (checkinNeeded) {
            repository.saveQuests(loadedQuests)
        }

        val loadedRewards = repository.loadRewards()
        val showWhatsNew = repository.shouldShowWhatsNew(BuildConfig.VERSION_CODE)

        _uiState.update {
            it.copy(
                themeStyle = repository.themeStyle,
                isEnglish = repository.isEnglish,
                selectedCountry = repository.selectedCountry,
                isDailyCheckinNeeded = checkinNeeded,
                arschtrittEnabled = repository.arschtrittEnabled,
                overseerSlot10 = repository.overseerSlot10,
                overseerSlot15 = repository.overseerSlot15,
                overseerSlot18 = repository.overseerSlot18,
                customR = repository.customR,
                customG = repository.customG,
                customB = repository.customB,
                userName = repository.userName,
                vaultNumber = repository.vaultNumber,
                isLoggedIn = repository.isLoggedIn,
                lowEnergyMode = repository.lowEnergyMode,
                currentHp = repository.currentHp,
                maxHp = repository.maxHp,
                currentAp = repository.currentAp,
                maxAp = repository.maxAp,
                xp = repository.xp,
                attributeXp = repository.attributeXp,
                perks = buildPerkList(repository.unlockedPerkIds),
                staticNoiseLevel = repository.staticNoiseLevel,
                logLockEnabled = repository.logLockEnabled,
                showWhatsNew = showWhatsNew,
                showTutorial = !repository.hasCompletedTutorial,
                tutorialStep = 0,
                hasCompletedTutorial = repository.hasCompletedTutorial,
                level = repository.level,
                caps = repository.caps,
                quests = loadedQuests,
                survivalHabits = repository.loadSurvivalHabits(),
                moodLogs = repository.loadMoodLogs(),
                journalEntries = repository.loadJournalEntries(),
                rewards = loadedRewards
            )
        }
        unlockAttributePerks(repository.attributeXp)

        com.example.pipboyenergy.worker.OverseerScheduler.updateSchedules(
            getApplication(),
            repository.arschtrittEnabled,
            repository.overseerSlot10,
            repository.overseerSlot15,
            repository.overseerSlot18
        )

        checkArschtrittReminder()
        startBackgroundTickerIfNeeded()
    }

    fun toggleArschtritt() {
        val newState = !_uiState.value.arschtrittEnabled
        repository.arschtrittEnabled = newState
        _uiState.update { it.copy(arschtrittEnabled = newState) }
        com.example.pipboyenergy.worker.OverseerScheduler.updateSchedules(
            getApplication(),
            newState,
            _uiState.value.overseerSlot10,
            _uiState.value.overseerSlot15,
            _uiState.value.overseerSlot18
        )
        if (newState) {
            startBackgroundTickerIfNeeded()
        }
    }

    fun updateOverseerSlots(slot10: Boolean, slot15: Boolean, slot18: Boolean) {
        repository.overseerSlot10 = slot10
        repository.overseerSlot15 = slot15
        repository.overseerSlot18 = slot18
        _uiState.update {
            it.copy(
                overseerSlot10 = slot10,
                overseerSlot15 = slot15,
                overseerSlot18 = slot18
            )
        }
        com.example.pipboyenergy.worker.OverseerScheduler.updateSchedules(
            getApplication(),
            _uiState.value.arschtrittEnabled,
            slot10,
            slot15,
            slot18
        )
    }

    fun pauseQuestForToday(questId: String) {
        val updated = _uiState.value.quests.map { q ->
            if (q.id == questId) q.copy(isPausedToday = true, isRunning = false) else q
        }
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
    }

    fun pauseAllRemainingQuestsForToday() {
        val updated = _uiState.value.quests.map { q ->
            if (!q.isCompleted && !q.isEssentialForLowEnergy && !q.isPausedToday) {
                q.copy(isPausedToday = true, isRunning = false)
            } else q
        }
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
    }

    fun addXpAndCaps(earnedXp: Int, earnedCaps: Int) {
        val reactorBonus = if (earnedXp > 0) _uiState.value.attributeXp.reactorXpBonus() else 0
        val newXp = _uiState.value.xp + earnedXp + reactorBonus
        val newCaps = _uiState.value.caps + earnedCaps
        val newLevel = (newXp / 100) + 1
        repository.xp = newXp
        repository.caps = newCaps
        repository.level = newLevel
        _uiState.update { it.copy(xp = newXp, caps = newCaps, level = newLevel) }
        if (newLevel >= 5) unlockPerksFor(PerkCondition.LEVEL_FIVE_REACHED)
    }

    fun updateStaticNoiseLevel(level: StaticNoiseLevel) {
        repository.staticNoiseLevel = level
        _uiState.update { it.copy(staticNoiseLevel = level) }
    }

    fun toggleLogLock() {
        val enabled = !_uiState.value.logLockEnabled
        repository.logLockEnabled = enabled
        _uiState.update { it.copy(logLockEnabled = enabled) }
    }

    fun dismissWhatsNew() {
        repository.lastSeenVersionCode = BuildConfig.VERSION_CODE
        _uiState.update { it.copy(showWhatsNew = false) }
    }

    private fun unlockPerksFor(condition: PerkCondition) {
        val newlyUnlockedIds = com.example.pipboyenergy.data.model.PIPBOY_PERK_CATALOG
            .filter { it.condition == condition }
            .map { it.id }
        val unlockedIds = repository.unlockedPerkIds + newlyUnlockedIds
        if (unlockedIds != repository.unlockedPerkIds) {
            repository.unlockedPerkIds = unlockedIds
            _uiState.update { it.copy(perks = buildPerkList(unlockedIds)) }
        }
    }

    fun importBackupJson(jsonStr: String): Boolean {
        val success = repository.importFromJson(jsonStr)
        if (success) {
            loadDataFromRepository()
        }
        return success
    }

    fun login(name: String, vault: String, country: String) {
        val autoEnglish = country == "UK" || country == "US"
        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())

        repository.userName = name
        repository.vaultNumber = vault
        repository.selectedCountry = country
        repository.isEnglish = autoEnglish
        repository.isLoggedIn = true
        repository.lastLoginDate = todayStr

        _uiState.update {
            it.copy(
                userName = name,
                vaultNumber = vault,
                selectedCountry = country,
                isEnglish = autoEnglish,
                isLoggedIn = true,
                isDailyCheckinNeeded = false
            )
        }
    }

    fun confirmDailyLpCheckin(startingHp: Int) {
        if (!_uiState.value.isDailyCheckinNeeded) return

        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val autoLowEnergy = startingHp <= 30
        val newAttributeXp = _uiState.value.attributeXp.add(SpecialAttribute.END, 15)

        repository.currentHp = startingHp
        repository.lastLoginDate = todayStr
        repository.attributeXp = newAttributeXp
        if (autoLowEnergy) repository.lowEnergyMode = true

        _uiState.update {
            it.copy(
                currentHp = startingHp,
                attributeXp = newAttributeXp,
                lowEnergyMode = if (autoLowEnergy) true else it.lowEnergyMode,
                isDailyCheckinNeeded = false
            )
        }
        unlockAttributePerks(newAttributeXp)
        unlockPerksFor(PerkCondition.DAILY_CHECKIN_COMPLETED)
    }

    fun logout() {
        repository.isLoggedIn = false
        _uiState.update { it.copy(isLoggedIn = false) }
    }

    fun toggleLanguage() {
        val newLang = !_uiState.value.isEnglish
        repository.isEnglish = newLang
        _uiState.update { it.copy(isEnglish = newLang) }
    }

    fun updateCountry(country: String) {
        val autoEnglish = country == "UK" || country == "US"
        repository.selectedCountry = country
        repository.isEnglish = autoEnglish
        _uiState.update { it.copy(selectedCountry = country, isEnglish = autoEnglish) }
    }

    fun triggerAlarm() {
        _uiState.update { it.copy(isAlarmActive = true) }
    }

    /**
     * Stops the siren alarm and automatically deletes expired/consumed rewards from the list!
     */
    fun stopAlarm() {
        val updatedRewards = _uiState.value.rewards.filterNot { r ->
            r.isClaimed && r.remainingSeconds <= 0L
        }
        repository.saveRewards(updatedRewards)

        _uiState.update {
            it.copy(
                isAlarmActive = false,
                rewards = updatedRewards
            )
        }
    }

    fun exportBackupJson(): String = repository.exportToJson()

    fun saveRgbThemeOnly(r: Int, g: Int, b: Int) {
        val isStandardGreen = r == 0 && g == 255 && b == 102
        val style = if (isStandardGreen) PipboyThemeStyle.GREEN else PipboyThemeStyle.CUSTOM
        repository.themeStyle = style
        repository.customR = r
        repository.customG = g
        repository.customB = b
        _uiState.update { it.copy(themeStyle = style, customR = r, customG = g, customB = b) }
    }

    fun updateProfile(name: String, vault: String) {
        repository.userName = name
        repository.vaultNumber = vault
        _uiState.update { it.copy(userName = name, vaultNumber = vault) }
    }

    fun clearAllData() {
        repository.clearAll()
        loadDataFromRepository()
    }

    fun startTutorial() {
        _uiState.update { it.startTutorial() }
        Log.d("PipboyTutorial", "startTutorial clicked -> show=${uiState.value.showTutorial}")
    }

    fun nextTutorialStep() {
        val nextStep = _uiState.value.tutorialStep + 1
        if (nextStep >= 8) {
            completeOrSkipTutorial()
            return
        }
        _uiState.update {
            it.copy(
                tutorialStep = nextStep,
                selectedTab = tutorialTabForStep(nextStep)
            )
        }
    }

    fun previousTutorialStep() {
        val previousStep = (_uiState.value.tutorialStep - 1).coerceAtLeast(0)
        _uiState.update {
            it.copy(
                tutorialStep = previousStep,
                selectedTab = tutorialTabForStep(previousStep)
            )
        }
    }

    fun completeOrSkipTutorial() {
        repository.hasCompletedTutorial = true
        _uiState.update { it.copy(showTutorial = false, hasCompletedTutorial = true) }
    }

    fun selectTab(tab: PipboyTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun toggleLowEnergyMode() {
        val newMode = !_uiState.value.lowEnergyMode
        repository.lowEnergyMode = newMode
        _uiState.update { it.copy(lowEnergyMode = newMode) }
    }

    fun updateAp(newAp: Int) {
        val clampedAp = newAp.coerceIn(0, _uiState.value.maxAp)
        repository.currentAp = clampedAp
        _uiState.update { it.copy(currentAp = clampedAp) }
    }

    fun resetAp() {
        val max = _uiState.value.maxAp
        repository.currentAp = max
        _uiState.update { it.copy(currentAp = max) }
    }

    fun healHp(amount: Int) {
        val state = _uiState.value
        val endBonus = if (amount > 0) state.attributeXp.endRegenerationBonus() else 0
        val newHp = (state.currentHp + amount + endBonus).coerceIn(0, state.maxHp)
        repository.currentHp = newHp
        _uiState.update { it.copy(currentHp = newHp) }
    }

    // --- Quest Live Timer (Wall-Clock Time Aware & Fully Persisted) ---
    fun startQuestTimer(questId: String) {
        val updated = _uiState.value.quests.map { q ->
            if (q.id == questId) {
                q.copy(
                    isRunning = true,
                    startTimeMillis = System.currentTimeMillis()
                )
            } else q
        }
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
        startBackgroundTickerIfNeeded()
    }

    fun stopQuestTimer(questId: String) {
        val updated = _uiState.value.quests.map { q ->
            if (q.id == questId && q.isRunning) {
                val currentElapsed = q.elapsedSeconds
                q.copy(
                    isRunning = false,
                    startTimeMillis = 0L,
                    baseElapsedSeconds = currentElapsed
                )
            } else q
        }
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
    }

    fun pauseQuestTimer(questId: String) {
        val updated = _uiState.value.quests.map { q ->
            if (q.id == questId && q.isRunning) {
                val currentElapsed = q.elapsedSeconds
                q.copy(
                    isRunning = false,
                    startTimeMillis = 0L,
                    baseElapsedSeconds = currentElapsed
                )
            } else q
        }
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
    }

    fun tickQuestTimers() {
        if (_uiState.value.quests.any { it.isRunning }) {
            // Force state update with new list reference so Compose recomposes every second!
            _uiState.update { it.copy(quests = it.quests.toList()) }
            startBackgroundTickerIfNeeded()
        }
    }

    /**
     * Complete a quest with post-task effort rating (0 to 5) and balanced realistic LP damage calculation.
     * Speed Bonus: Completing faster than planned grants dynamic bonus XP and Caps!
     */
    fun completeQuestWithEffort(quest: Quest, effortRating: Int) {
        if (_uiState.value.quests.any { it.id == quest.id && it.isCompleted }) return

        val durationMins = if (quest.elapsedSeconds > 0) {
            (quest.elapsedSeconds.toFloat() / 60f).coerceAtLeast(1.0f)
        } else {
            quest.durationMinutes.toFloat()
        }

        val plannedMins = quest.durationMinutes.toFloat()
        val speedMultiplier = if (durationMins < plannedMins) {
            (plannedMins / durationMins.coerceAtLeast(1f)).coerceIn(1.0f, 2.0f)
        } else 1.0f

        val earnedXp = (quest.xpReward * speedMultiplier).toInt()
        val earnedCaps = (quest.capsReward * speedMultiplier).toInt()
        val attributeXpAward = questAttributeXpAward(earnedXp)
        val newAttributeXp = _uiState.value.attributeXp.add(quest.category.specialAttribute(), attributeXpAward)

        val categoryMultiplier = when (quest.category) {
            QuestCategory.HOUSEHOLD -> 0.4f
            QuestCategory.WORK -> 0.5f
            QuestCategory.SOCIAL -> quest.socialMultiplier.coerceIn(0.2f, 0.8f)
        }

        val effortScale = 1.0f + (effortRating * 0.20f)
        val baseActivationCost = 5.0f

        val lpDamage = (baseActivationCost + (durationMins * categoryMultiplier * effortScale)).toInt().coerceIn(5, 60)
        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())

        val updatedQuests = _uiState.value.quests.map { q ->
            if (q.id == quest.id) {
                val updatedSteps = q.microSteps.map { step -> step.copy(isCompleted = true) }
                q.copy(
                    isCompleted = true,
                    isRunning = false,
                    startTimeMillis = 0L,
                    baseElapsedSeconds = q.elapsedSeconds,
                    lastEffortRating = effortRating,
                    lastLpDamage = lpDamage,
                    lastAttributeXp = attributeXpAward,
                    lastCompletedDate = todayStr,
                    microSteps = updatedSteps
                )
            } else q
        }

        val newHp = (_uiState.value.currentHp - lpDamage).coerceAtLeast(0)
        val newXp = _uiState.value.xp + earnedXp
        val newCaps = _uiState.value.caps + earnedCaps
        val newLevel = (newXp / 100) + 1

        repository.saveQuests(updatedQuests)
        repository.currentHp = newHp
        repository.xp = newXp
        repository.caps = newCaps
        repository.level = newLevel
        repository.attributeXp = newAttributeXp

        _uiState.update {
            it.copy(
                quests = updatedQuests,
                currentHp = newHp,
                xp = newXp,
                attributeXp = newAttributeXp,
                caps = newCaps,
                level = newLevel
            )
        }
        unlockPerksFor(PerkCondition.QUEST_COMPLETED)
        unlockAttributePerks(newAttributeXp)
        if (newLevel >= 5) unlockPerksFor(PerkCondition.LEVEL_FIVE_REACHED)
    }

    fun uncompleteQuest(quest: Quest) {
        val currentQuest = _uiState.value.quests.firstOrNull { it.id == quest.id } ?: return
        if (!currentQuest.isCompleted) return

        val updatedQuests = _uiState.value.quests.map { q ->
            if (q.id == currentQuest.id) {
                q.copy(
                    isCompleted = false,
                    baseElapsedSeconds = 0L,
                    startTimeMillis = 0L,
                    isRunning = false,
                    lastLpDamage = 0,
                    lastAttributeXp = 0
                )
            } else q
        }

        val restoredHp = (_uiState.value.currentHp + currentQuest.lastLpDamage).coerceAtMost(_uiState.value.maxHp)
        val newAttributeXp = refundQuestAttributeXp(_uiState.value.attributeXp, currentQuest)

        repository.saveQuests(updatedQuests)
        repository.currentHp = restoredHp
        repository.attributeXp = newAttributeXp

        _uiState.update {
            it.copy(
                quests = updatedQuests,
                currentHp = restoredHp,
                attributeXp = newAttributeXp
            )
        }
        unlockAttributePerks(newAttributeXp)
    }

    fun deleteQuest(questId: String) {
        val updatedQuests = _uiState.value.quests.filterNot { it.id == questId }
        repository.saveQuests(updatedQuests)
        _uiState.update { it.copy(quests = updatedQuests) }
    }

    fun toggleQuestEssential(quest: Quest) {
        val updatedQuests = _uiState.value.quests.map { q ->
            if (q.id == quest.id) q.copy(isEssentialForLowEnergy = !q.isEssentialForLowEnergy) else q
        }
        repository.saveQuests(updatedQuests)
        _uiState.update { it.copy(quests = updatedQuests) }
    }

    fun toggleMicroStepCompleted(quest: Quest, microStep: MicroStep) {
        val updatedQuests = _uiState.value.quests.map { q ->
            if (q.id == quest.id) {
                val updatedSteps = q.microSteps.map { step ->
                    if (step.id == microStep.id) step.copy(isCompleted = !step.isCompleted)
                    else step
                }
                q.copy(microSteps = updatedSteps)
            } else q
        }

        repository.saveQuests(updatedQuests)
        _uiState.update { it.copy(quests = updatedQuests) }
    }

    fun addQuest(newQuest: Quest) {
        val updated = _uiState.value.quests + newQuest
        repository.saveQuests(updated)
        _uiState.update { it.copy(quests = updated) }
    }

    fun rollRandomQuest(category: QuestCategory? = null): Quest? {
        val cost = 5
        val currentState = _uiState.value
        val today = PlannerDay.fromDayOfWeek(Calendar.getInstance().get(Calendar.DAY_OF_WEEK))
        val roll = createPaidRandomQuestRoll(
            caps = currentState.caps,
            cost = cost,
            category = category,
            isEnglish = currentState.isEnglish,
            today = today
        ) ?: return null

        repository.caps = roll.remainingCaps
        _uiState.update { it.copy(caps = roll.remainingCaps) }
        return roll.quest
    }

    // --- Survival Habits in ITEMS Tab (LP Regeneration) ---
    fun toggleSurvivalHabitCompleted(habit: SurvivalHabit) {
        val currentHabit = _uiState.value.survivalHabits.firstOrNull { it.id == habit.id } ?: return
        val isNowDone = !currentHabit.isCompleted
        val currentState = _uiState.value
        val attributeXpAward = if (isNowDone) 15 else currentHabit.lastEndXpAward.takeIf { it > 0 } ?: 5
        val newAttributeXp = if (isNowDone) {
            currentState.attributeXp.add(SpecialAttribute.END, attributeXpAward)
        } else {
            currentState.attributeXp.subtract(SpecialAttribute.END, attributeXpAward)
        }

        val newHp: Int
        val grantedHp: Int
        if (isNowDone) {
            newHp = (currentState.currentHp + currentHabit.lpRestoration + currentState.attributeXp.endRegenerationBonus())
                .coerceIn(0, currentState.maxHp)
            grantedHp = newHp - currentState.currentHp
        } else {
            grantedHp = if (currentHabit.lastEndXpAward > 0) {
                currentHabit.lastGrantedHp
            } else {
                currentHabit.lpRestoration
            }
            newHp = (currentState.currentHp - grantedHp).coerceAtLeast(0)
        }

        val updatedHabits = _uiState.value.survivalHabits.map { h ->
            if (h.id == currentHabit.id) {
                h.copy(
                    isCompleted = isNowDone,
                    lastEndXpAward = if (isNowDone) attributeXpAward else 0,
                    lastGrantedHp = if (isNowDone) grantedHp else 0
                )
            } else h
        }

        repository.saveSurvivalHabits(updatedHabits)
        repository.currentHp = newHp
        repository.attributeXp = newAttributeXp

        _uiState.update {
            it.copy(
                survivalHabits = updatedHabits,
                currentHp = newHp,
                attributeXp = newAttributeXp
            )
        }
        unlockAttributePerks(newAttributeXp)
    }

    fun addSurvivalHabit(habit: SurvivalHabit) {
        val updated = _uiState.value.survivalHabits + habit
        repository.saveSurvivalHabits(updated)
        _uiState.update { it.copy(survivalHabits = updated) }
    }

    fun deleteSurvivalHabit(habitId: String) {
        val updated = _uiState.value.survivalHabits.filterNot { it.id == habitId }
        repository.saveSurvivalHabits(updated)
        _uiState.update { it.copy(survivalHabits = updated) }
    }

    fun addMoodLog(log: MoodLog) {
        val updated = _uiState.value.moodLogs + log
        repository.saveMoodLogs(updated)
        _uiState.update { it.copy(moodLogs = updated) }
    }

    fun addJournalEntry(entry: JournalEntry) {
        val updated = _uiState.value.journalEntries + entry
        repository.saveJournalEntries(updated)
        _uiState.update { it.copy(journalEntries = updated) }
    }

    // --- Reward claiming & live countdown timers ---
    fun claimReward(reward: SelfCareReward) {
        if (_uiState.value.caps >= reward.costCaps && !reward.isClaimed) {
            val newCaps = _uiState.value.caps - reward.costCaps
            val newHp = (_uiState.value.currentHp + 15).coerceAtMost(_uiState.value.maxHp)
            val initialSeconds = (reward.durationMinutes * 60L).coerceAtLeast(10L)

            val updatedRewards = _uiState.value.rewards.map { r ->
                if (r.id == reward.id) {
                    r.copy(
                        isClaimed = true,
                        isTimerRunning = true,
                        remainingSeconds = initialSeconds
                    )
                } else r
            }

            repository.caps = newCaps
            repository.currentHp = newHp
            repository.saveRewards(updatedRewards)

            _uiState.update {
                it.copy(
                    caps = newCaps,
                    currentHp = newHp,
                    rewards = updatedRewards
                )
            }
            unlockPerksFor(PerkCondition.REWARD_CLAIMED)
            startBackgroundTickerIfNeeded()
        }
    }

    fun tickRewardTimers() {
        var alarmTriggered = false
        val updatedRewards = _uiState.value.rewards.map { r ->
            if (r.isTimerRunning && r.remainingSeconds > 0L) {
                val nextSec = r.remainingSeconds - 1L
                if (nextSec <= 0L) {
                    alarmTriggered = true
                    r.copy(remainingSeconds = 0L, isTimerRunning = false)
                } else {
                    r.copy(remainingSeconds = nextSec)
                }
            } else r
        }

        if (updatedRewards != _uiState.value.rewards || alarmTriggered) {
            repository.saveRewards(updatedRewards)
            _uiState.update {
                it.copy(
                    rewards = updatedRewards,
                    isAlarmActive = if (alarmTriggered) true else it.isAlarmActive
                )
            }
        }
    }

    fun addReward(newReward: SelfCareReward) {
        val updated = _uiState.value.rewards + newReward
        repository.saveRewards(updated)
        _uiState.update { it.copy(rewards = updated) }
    }

    fun deleteReward(rewardId: String) {
        val updatedRewards = _uiState.value.rewards.filterNot { it.id == rewardId }
        repository.saveRewards(updatedRewards)
        _uiState.update { it.copy(rewards = updatedRewards) }
    }
}
