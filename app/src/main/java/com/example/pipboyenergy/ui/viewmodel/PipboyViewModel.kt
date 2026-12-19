package com.example.pipboyenergy.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.MicroStep
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SurvivalHabit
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
import java.util.Date
import java.util.Locale

data class PipboyUiState(
    val selectedTab: PipboyTab = PipboyTab.STAT,
    val themeStyle: PipboyThemeStyle = PipboyThemeStyle.GREEN,
    val isEnglish: Boolean = false,
    val selectedCountry: String = "DE",
    val isAlarmActive: Boolean = false,
    val isDailyCheckinNeeded: Boolean = false,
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
    val level: Int = 1,
    val caps: Int = 50,
    val quests: List<Quest> = emptyList(),
    val survivalHabits: List<SurvivalHabit> = emptyList(),
    val moodLogs: List<MoodLog> = emptyList(),
    val journalEntries: List<JournalEntry> = emptyList(),
    val rewards: List<SelfCareReward> = emptyList()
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
                    break
                }
            }
            backgroundTimerJob = null
        }
    }

    private fun loadDataFromRepository() {
        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val checkinNeeded = (repository.lastLoginDate != todayStr && repository.isLoggedIn)

        val loadedQuests = repository.loadQuests()
        val loadedRewards = repository.loadRewards()

        _uiState.update {
            it.copy(
                themeStyle = repository.themeStyle,
                isEnglish = repository.isEnglish,
                selectedCountry = repository.selectedCountry,
                isDailyCheckinNeeded = checkinNeeded,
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
                level = repository.level,
                caps = repository.caps,
                quests = loadedQuests,
                survivalHabits = repository.loadSurvivalHabits(),
                moodLogs = repository.loadMoodLogs(),
                journalEntries = repository.loadJournalEntries(),
                rewards = loadedRewards
            )
        }

        if (loadedQuests.any { it.isRunning } || loadedRewards.any { it.isTimerRunning }) {
            startBackgroundTickerIfNeeded()
        }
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
        val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
        val autoLowEnergy = startingHp <= 30

        repository.currentHp = startingHp
        repository.lastLoginDate = todayStr
        if (autoLowEnergy) repository.lowEnergyMode = true

        _uiState.update {
            it.copy(
                currentHp = startingHp,
                lowEnergyMode = if (autoLowEnergy) true else it.lowEnergyMode,
                isDailyCheckinNeeded = false
            )
        }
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
        val newHp = (_uiState.value.currentHp + amount).coerceAtMost(_uiState.value.maxHp)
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

        _uiState.update {
            it.copy(
                quests = updatedQuests,
                currentHp = newHp,
                xp = newXp,
                caps = newCaps,
                level = newLevel
            )
        }
    }

    fun uncompleteQuest(quest: Quest) {
        val updatedQuests = _uiState.value.quests.map { q ->
            if (q.id == quest.id) {
                q.copy(isCompleted = false, baseElapsedSeconds = 0L, startTimeMillis = 0L, isRunning = false)
            } else q
        }

        val restoredHp = (_uiState.value.currentHp + quest.lastLpDamage).coerceAtMost(_uiState.value.maxHp)

        repository.saveQuests(updatedQuests)
        repository.currentHp = restoredHp

        _uiState.update {
            it.copy(
                quests = updatedQuests,
                currentHp = restoredHp
            )
        }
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

    // --- Survival Habits in ITEMS Tab (LP Regeneration) ---
    fun toggleSurvivalHabitCompleted(habit: SurvivalHabit) {
        val isNowDone = !habit.isCompleted
        val updatedHabits = _uiState.value.survivalHabits.map { h ->
            if (h.id == habit.id) h.copy(isCompleted = isNowDone) else h
        }

        val newHp = if (isNowDone) {
            (_uiState.value.currentHp + habit.lpRestoration).coerceAtMost(_uiState.value.maxHp)
        } else {
            (_uiState.value.currentHp - habit.lpRestoration).coerceAtLeast(0)
        }

        repository.saveSurvivalHabits(updatedHabits)
        repository.currentHp = newHp

        _uiState.update {
            it.copy(
                survivalHabits = updatedHabits,
                currentHp = newHp
            )
        }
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
