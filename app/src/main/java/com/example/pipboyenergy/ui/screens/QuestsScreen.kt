package com.example.pipboyenergy.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.MicroStep
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.QuestTimeSlot
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.PipboyProgressBar
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import java.util.Locale

@Composable
fun QuestsScreen(
    quests: List<Quest>,
    moodLogs: List<MoodLog> = emptyList(),
    journalEntries: List<JournalEntry> = emptyList(),
    currentAp: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    onStartTimer: (String) -> Unit,
    onStopTimer: (String) -> Unit,
    onPauseTimer: (String) -> Unit,
    onPauseQuestForToday: (String) -> Unit,
    onPauseAllRemainingQuestsForToday: () -> Unit,
    onTickTimers: () -> Unit,
    onCompleteQuestWithEffort: (Quest, Int) -> Unit,
    onUncompleteQuest: (Quest) -> Unit,
    onDeleteQuest: (String) -> Unit,
    onToggleEssential: (Quest) -> Unit,
    onToggleMicroStepCompleted: (Quest, MicroStep) -> Unit,
    onAddQuest: (Quest) -> Unit,
    onRollRandomQuest: (QuestCategory?) -> Quest?,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedDayFilter by remember { mutableStateOf<PlannerDay?>(null) }
    var selectedCategoryFilter by remember { mutableStateOf<QuestCategory?>(null) }
    var showCompleted by remember { mutableStateOf(false) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showRandomQuestDialog by remember { mutableStateOf(false) }
    var randomQuest by remember { mutableStateOf<Quest?>(null) }
    var randomQuestCategory by remember { mutableStateOf<QuestCategory?>(null) }
    var notEnoughCapsForRandomQuest by remember { mutableStateOf(false) }
    var questToRate by remember { mutableStateOf<Quest?>(null) }
    var activeRoutineQuest by remember { mutableStateOf<Quest?>(null) }
    val questListState = rememberLazyListState()

    LaunchedEffect(tutorialStep) {
        if (tutorialStep == 4) questListState.animateScrollToItem(0)
    }

    // Live Stopwatch Ticker Loop
    val hasRunningTimer = quests.any { it.isRunning }
    LaunchedEffect(hasRunningTimer) {
        while (hasRunningTimer) {
            delay(1000)
            onTickTimers()
        }
    }

    // Filter quests by Day, Category, Low Energy Mode, Completion, and Paused Today
    val visibleQuests = quests.filter { quest ->
        val passesLowEnergy = !lowEnergyMode || quest.isEssentialForLowEnergy
        val passesDay = selectedDayFilter == null || quest.targetDays.contains(selectedDayFilter)
        val passesCategory = selectedCategoryFilter == null || quest.category == selectedCategoryFilter
        val passesCompletion = showCompleted || !quest.isCompleted
        val passesPaused = showCompleted || !quest.isPausedToday
        passesLowEnergy && passesDay && passesCategory && passesCompletion && passesPaused
    }

    val completedCount = quests.count { it.isCompleted }

    fun rollRandomQuest(category: QuestCategory? = randomQuestCategory) {
        val rolledQuest = onRollRandomQuest(category)
        if (rolledQuest == null) {
            notEnoughCapsForRandomQuest = true
        } else {
            randomQuest = rolledQuest
            notEnoughCapsForRandomQuest = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Low Energy Notice
        if (lowEnergyMode) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.surface)
                    .border(1.dp, pipboyColors.primary)
                    .padding(10.dp)
            ) {
                Text(
                    text = strings.lowEnergyNotice,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.primary
                )
            }
        }

        PipboyButton(
            text = strings.randomQuest,
            onClick = {
                randomQuestCategory = null
                randomQuest = null
                notEnoughCapsForRandomQuest = false
                showRandomQuestDialog = true
            },
            isSecondary = true,
            modifier = Modifier
                .fillMaxWidth()
                .tutorialTarget(
                    step = 4,
                    isActive = tutorialStep == 4,
                    accentColor = pipboyColors.primary,
                    targetId = "quests-random-button"
                )
        )

        // Collapsible Monthly Heatmap Window
        var showHeatmapWindow by remember { mutableStateOf(false) }

        PipboyButton(
            text = if (showHeatmapWindow) "${strings.toggleHeatmapWindow} ▲" else "${strings.toggleHeatmapWindow} ▼",
            onClick = { showHeatmapWindow = !showHeatmapWindow },
            isSecondary = true,
            modifier = Modifier.fillMaxWidth()
        )

        AnimatedVisibility(visible = showHeatmapWindow) {
            Column {
                Spacer(modifier = Modifier.height(4.dp))
                EnergyCalendarGrid(
                    moodLogs = moodLogs,
                    journalEntries = journalEntries,
                    quests = quests,
                    isEnglish = isEnglish,
                    onAddQuest = onAddQuest
                )
                Spacer(modifier = Modifier.height(6.dp))
            }
        }

        // Top Header: Planner title & "Rest auf morgen" Button with generous vertical spacing
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.weeklyPlanner,
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                PipboyButton(
                    text = strings.addTask,
                    onClick = { showAddDialog = true }
                )
            }

            PipboyButton(
                text = strings.rescheduleAllRemaining,
                onClick = onPauseAllRemainingQuestsForToday,
                isSecondary = true,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Day Filter Selector (Mon - Sun / All) with generous spacing
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    text = strings.allDays,
                    isSelected = selectedDayFilter == null,
                    onClick = { selectedDayFilter = null }
                )
            }
            items(PlannerDay.entries) { day ->
                FilterChip(
                    text = if (strings.isEnglish) day.shortNameEn else day.shortName,
                    isSelected = selectedDayFilter == day,
                    onClick = { selectedDayFilter = day }
                )
            }
        }

        // Category Filter Tabs & Show Completed Toggle with generous spacing
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    text = strings.allCategories,
                    isSelected = selectedCategoryFilter == null,
                    onClick = { selectedCategoryFilter = null }
                )
            }
            item {
                FilterChip(
                    text = strings.household,
                    isSelected = selectedCategoryFilter == QuestCategory.HOUSEHOLD,
                    onClick = { selectedCategoryFilter = QuestCategory.HOUSEHOLD }
                )
            }
            item {
                FilterChip(
                    text = strings.work,
                    isSelected = selectedCategoryFilter == QuestCategory.WORK,
                    onClick = { selectedCategoryFilter = QuestCategory.WORK }
                )
            }
            item {
                FilterChip(
                    text = strings.social,
                    isSelected = selectedCategoryFilter == QuestCategory.SOCIAL,
                    onClick = { selectedCategoryFilter = QuestCategory.SOCIAL }
                )
            }
            item {
                FilterChip(
                    text = if (showCompleted) "${strings.showCompleted} ($completedCount)" else "${strings.hideCompleted} ($completedCount)",
                    isSelected = showCompleted,
                    onClick = { showCompleted = !showCompleted }
                )
            }
        }

        // Quest List grouped into Tages-Timeline Slots (MORGEN, NACHMITTAG, ABEND, FLEXIBEL)
        if (visibleQuests.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (completedCount > 0 && !showCompleted) strings.allQuestsDone else strings.noQuestsFilter,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.textDim,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            val morningQuests = visibleQuests.filter { it.timeSlot == QuestTimeSlot.MORNING }
            val afternoonQuests = visibleQuests.filter { it.timeSlot == QuestTimeSlot.AFTERNOON }
            val eveningQuests = visibleQuests.filter { it.timeSlot == QuestTimeSlot.EVENING }
            val anytimeQuests = visibleQuests.filter { it.timeSlot == QuestTimeSlot.ANYTIME }

            val slots = listOf(
                Triple(QuestTimeSlot.MORNING, strings.morningSlot, morningQuests),
                Triple(QuestTimeSlot.AFTERNOON, strings.afternoonSlot, afternoonQuests),
                Triple(QuestTimeSlot.EVENING, strings.eveningSlot, eveningQuests),
                Triple(QuestTimeSlot.ANYTIME, strings.anytimeSlot, anytimeQuests)
            )

            LazyColumn(
                state = questListState,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                slots.forEach { (slot, slotTitle, slotQuests) ->
                    if (slotQuests.isNotEmpty()) {
                        item(key = "header_${slot.name}") {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(pipboyColors.dark)
                                    .border(1.dp, pipboyColors.primary)
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = "> $slotTitle (${slotQuests.size})",
                                    style = PipboyTypography.labelMedium,
                                    color = pipboyColors.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        items(slotQuests, key = { it.id }) { quest ->
                            QuestCardItem(
                                quest = quest,
                                strings = strings,
                                onStartTimer = { onStartTimer(quest.id) },
                                onStopTimer = {
                                    onStopTimer(quest.id)
                                    questToRate = quests.find { it.id == quest.id } ?: quest.copy(
                                        isRunning = false,
                                        startTimeMillis = 0L,
                                        baseElapsedSeconds = quest.elapsedSeconds
                                    )
                                },
                                onPauseTimer = { onPauseTimer(quest.id) },
                                onRescheduleGently = { onPauseQuestForToday(quest.id) },
                                onStartRoutine = { activeRoutineQuest = quest },
                                onUncompleteClick = { onUncompleteQuest(quest) },
                                onDeleteQuest = { onDeleteQuest(quest.id) },
                                onToggleEssential = { onToggleEssential(quest) },
                                onToggleMicroStepCompleted = { step -> onToggleMicroStepCompleted(quest, step) }
                            )
                        }
                    }
                }
            }
        }
    }

    // Routine Focus Mode Modal / Overlay
    activeRoutineQuest?.let { quest ->
        RoutineFocusModal(
            quest = quest,
            strings = strings,
            onDismiss = { activeRoutineQuest = null },
            onStepCompleted = { step ->
                onToggleMicroStepCompleted(quest, step.copy(isCompleted = true))
            },
            onCompleteRoutine = {
                val targetQuest = activeRoutineQuest
                activeRoutineQuest = null
                if (targetQuest != null) {
                    questToRate = targetQuest
                }
            }
        )
    }

    // Effort Rating Dialog when stopping timer and finishing a task
    questToRate?.let { quest ->
        EffortRatingDialog(
            quest = quest,
            strings = strings,
            onDismiss = { questToRate = null },
            onConfirmEffort = { rating ->
                onCompleteQuestWithEffort(quest, rating)
                questToRate = null
            }
        )
    }

    // Dialog for adding a new quest
    if (showAddDialog) {
        AddQuestDialog(
            strings = strings,
            onDismiss = { showAddDialog = false },
            onSave = { newQuest ->
                onAddQuest(newQuest)
                showAddDialog = false
            }
        )
    }

    if (showRandomQuestDialog) {
        RandomQuestDialog(
            quest = randomQuest,
            selectedCategory = randomQuestCategory,
            notEnoughCaps = notEnoughCapsForRandomQuest,
            strings = strings,
            onDismiss = {
                showRandomQuestDialog = false
                randomQuest = null
                notEnoughCapsForRandomQuest = false
            },
            onCategorySelected = { category ->
                if (randomQuestCategory != category) {
                    randomQuestCategory = category
                    randomQuest = null
                    notEnoughCapsForRandomQuest = false
                }
            },
            onReroll = { rollRandomQuest() },
            onAccept = {
                randomQuest?.let { quest ->
                    onAddQuest(quest)
                    showRandomQuestDialog = false
                    randomQuest = null
                }
            }
        )
    }
}

@Composable
private fun RandomQuestDialog(
    quest: Quest?,
    selectedCategory: QuestCategory?,
    notEnoughCaps: Boolean,
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onCategorySelected: (QuestCategory?) -> Unit,
    onReroll: () -> Unit,
    onAccept: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = strings.randomQuestTitle,
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    item {
                        FilterChip(
                            text = strings.randomQuestAllCategories,
                            isSelected = selectedCategory == null,
                            onClick = { onCategorySelected(null) }
                        )
                    }
                    items(QuestCategory.entries) { category ->
                        FilterChip(
                            text = when (category) {
                                QuestCategory.HOUSEHOLD -> strings.household
                                QuestCategory.WORK -> strings.work
                                QuestCategory.SOCIAL -> strings.social
                            },
                            isSelected = selectedCategory == category,
                            onClick = { onCategorySelected(category) }
                        )
                    }
                }
                if (notEnoughCaps) {
                    Text(
                        text = strings.notEnoughCaps,
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.warning,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (quest != null) {
                    Text(
                        text = quest.title,
                        style = PipboyTypography.titleMedium,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                    if (quest.description.isNotBlank()) {
                        Text(
                            text = quest.description,
                            style = PipboyTypography.bodyMedium,
                            color = pipboyColors.secondary
                        )
                    }
                    Text(
                        text = "${quest.category.getDisplayName(strings.isEnglish)} | ${quest.durationMinutes} MIN",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary
                    )
                } else if (!notEnoughCaps) {
                    Text(
                        text = strings.randomQuestEmpty,
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.secondary
                    )
                }
                if (quest != null) {
                    PipboyButton(
                        text = strings.randomQuestAccept,
                        onClick = onAccept,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                PipboyButton(
                    text = if (quest == null) strings.randomQuestRoll else strings.randomQuestReroll,
                    onClick = onReroll,
                    modifier = Modifier.fillMaxWidth(),
                    isSecondary = true
                )
                PipboyButton(
                    text = strings.randomQuestClose,
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    isSecondary = true
                )
            }
        }
    }
}

@Composable
fun FilterChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
            .border(1.dp, pipboyColors.primary)
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            style = PipboyTypography.labelSmall,
            color = if (isSelected) pipboyColors.background else pipboyColors.primary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun QuestCardItem(
    quest: Quest,
    strings: PipboyStrings,
    onStartTimer: () -> Unit,
    onStopTimer: () -> Unit,
    onPauseTimer: () -> Unit,
    onRescheduleGently: () -> Unit,
    onStartRoutine: () -> Unit,
    onUncompleteClick: () -> Unit,
    onDeleteQuest: () -> Unit,
    onToggleEssential: () -> Unit,
    onToggleMicroStepCompleted: (MicroStep) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    val borderColor = if (quest.isCompleted) pipboyColors.textDim else pipboyColors.primary

    val categoryBadgeText = when (quest.category) {
        QuestCategory.HOUSEHOLD -> "[${strings.household} x0.4]"
        QuestCategory.WORK -> "[${strings.work} x0.5]"
        QuestCategory.SOCIAL -> "[${strings.social} x${String.format(Locale.getDefault(), "%.1f", quest.socialMultiplier)}]"
    }

    val minutes = quest.elapsedSeconds / 60
    val seconds = quest.elapsedSeconds % 60
    val formattedTime = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

    PipboyCard(
        borderColor = borderColor
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top Meta Row: Category Badge (Left) & Essential Box (Right)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(pipboyColors.dark)
                        .border(1.dp, borderColor)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = categoryBadgeText,
                        style = PipboyTypography.labelSmall,
                        color = borderColor,
                        fontWeight = FontWeight.Bold
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(2.dp))
                        .background(if (quest.isEssentialForLowEnergy) pipboyColors.primary else pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .clickable { onToggleEssential() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (quest.isEssentialForLowEnergy) (if (strings.isEnglish) "⚡ ESSENTIAL" else "⚡ ESSENZIELL") else (if (strings.isEnglish) "⚪ OPTIONAL" else "⚪ OPTIONAL"),
                        style = PipboyTypography.labelSmall,
                        color = if (quest.isEssentialForLowEnergy) pipboyColors.background else pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Title & Description & Schedule
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = quest.title,
                    style = PipboyTypography.titleMedium,
                    color = if (quest.isCompleted) pipboyColors.textDim else pipboyColors.primary,
                    textDecoration = if (quest.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                    fontWeight = FontWeight.Bold
                )

                if (quest.description.isNotEmpty()) {
                    Text(
                        text = quest.description,
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.secondary
                    )
                }

                val isDaily = quest.targetDays.size == 7
                val scheduleText = if (isDaily) {
                    if (strings.isEnglish) "📅 DAILY" else "📅 TÄGLICH"
                } else {
                    "📅 ${quest.getTargetDaysText(strings.isEnglish)} | 🔄 ${quest.getIntervalText(strings.isEnglish)}"
                }

                val essentialBadge = if (quest.isEssentialForLowEnergy) " | ⚡" else ""
                val runningTimerText = if (strings.isEnglish) "⏱️ TIMER ACTIVE: $formattedTime$essentialBadge" else "⏱️ TIMER AKTIV: $formattedTime$essentialBadge"
                Text(
                    text = if (quest.isCompleted) {
                        "$scheduleText$essentialBadge | 💔 -${quest.lastLpDamage} LP"
                    } else if (quest.isRunning) {
                        runningTimerText
                    } else {
                        "$scheduleText$essentialBadge | ⏱️ ${quest.durationMinutes} MIN"
                    },
                    style = PipboyTypography.labelSmall,
                    color = if (quest.isCompleted) pipboyColors.textDim else pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )
            }

            // Prominent Micro-Steps / Teilschritte Section
            if (quest.microSteps.isNotEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.dark.copy(alpha = 0.7f))
                        .border(1.dp, pipboyColors.primary.copy(alpha = 0.6f))
                        .padding(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val doneCount = quest.microSteps.count { it.isCompleted }
                        Text(
                            text = if (strings.isEnglish) "> SUB-STEPS ($doneCount/${quest.microSteps.size}):" else "> TEILSCHRITTE ($doneCount/${quest.microSteps.size}):",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )

                        quest.microSteps.forEach { step ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(pipboyColors.surface.copy(alpha = 0.5f))
                                    .clickable { onToggleMicroStepCompleted(step) }
                                    .padding(vertical = 8.dp, horizontal = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .background(if (step.isCompleted) pipboyColors.primary else pipboyColors.dark)
                                        .border(1.dp, pipboyColors.primary),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (step.isCompleted) {
                                        Text(
                                            text = "✓",
                                            style = PipboyTypography.labelSmall,
                                            color = pipboyColors.background,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }

                                Text(
                                    text = step.text,
                                    style = PipboyTypography.bodyMedium,
                                    color = if (step.isCompleted) pipboyColors.textDim else pipboyColors.primary,
                                    textDecoration = if (step.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        if (!quest.isCompleted) {
                            PipboyButton(
                                text = strings.startRoutine,
                                onClick = onStartRoutine,
                                isSecondary = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }

            // Spacious, Un-cramped Action Area (Primary button full width, secondary buttons in clean row below)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (quest.isCompleted) {
                    PipboyButton(
                        text = strings.completed,
                        onClick = onUncompleteClick,
                        isSecondary = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                } else if (quest.isRunning) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PipboyButton(
                            text = "⏸️ ${strings.pause}",
                            onClick = onPauseTimer,
                            isSecondary = true,
                            modifier = Modifier.weight(1f)
                        )
                        PipboyButton(
                            text = "⏱️ $formattedTime | STOPP",
                            onClick = onStopTimer,
                            modifier = Modifier.weight(1.3f)
                        )
                    }
                } else {
                    val startText = if (quest.elapsedSeconds > 0) {
                        "▶️ ${strings.resume} (${quest.elapsedSeconds / 60}m)"
                    } else {
                        "▶️ ${strings.startTimer} (${quest.durationMinutes}m)"
                    }
                    PipboyButton(
                        text = startText,
                        onClick = onStartTimer,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Secondary management buttons (Delete & Sanft verschieben) side-by-side with generous padding
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(4.dp))
                            .background(pipboyColors.dark)
                            .border(1.dp, pipboyColors.textDim)
                            .clickable { onDeleteQuest() }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = strings.delete,
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.textDim,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    if (!quest.isCompleted && !quest.isRunning) {
                        Box(
                            modifier = Modifier
                                .weight(1.5f)
                                .clip(RoundedCornerShape(4.dp))
                                .background(pipboyColors.dark)
                                .border(1.dp, pipboyColors.secondary)
                                .clickable { onRescheduleGently() }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = strings.rescheduleGently,
                                style = PipboyTypography.labelSmall,
                                color = pipboyColors.secondary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Fullscreen / Modal Routine Focus Mode for Micro-Steps
 */
@Composable
fun RoutineFocusModal(
    quest: Quest,
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onStepCompleted: (MicroStep) -> Unit,
    onCompleteRoutine: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var currentStepIndex by remember { mutableIntStateOf(0) }

    val minutes = quest.elapsedSeconds / 60
    val seconds = quest.elapsedSeconds % 60
    val formattedTime = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds)

    val microSteps = quest.microSteps
    val currentStep = microSteps.getOrNull(currentStepIndex)

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(pipboyColors.background)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Header Bar
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.routineTitle,
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        PipboyButton(
                            text = "X",
                            onClick = onDismiss,
                            isSecondary = true
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = quest.title,
                        style = PipboyTypography.titleMedium,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Progress Bar & Timer
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${strings.stepProgress} ${currentStepIndex + 1} / ${microSteps.size.coerceAtLeast(1)}",
                            style = PipboyTypography.labelMedium,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "⏱️ $formattedTime",
                            style = PipboyTypography.labelMedium,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    PipboyProgressBar(
                        progress = (currentStepIndex + 1).toFloat() / microSteps.size.coerceAtLeast(1).toFloat(),
                        label = "ROUTINE PROGRESS"
                    )
                }

                // Center Large Current Micro-Step Display
                if (currentStep != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(vertical = 16.dp)
                            .background(pipboyColors.dark)
                            .border(2.dp, pipboyColors.primary)
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "> ${strings.stepProgress} ${currentStepIndex + 1}:",
                                style = PipboyTypography.labelSmall,
                                color = pipboyColors.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Text(
                                text = currentStep.text,
                                style = PipboyTypography.titleLarge,
                                color = pipboyColors.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = strings.routineFinished,
                            style = PipboyTypography.titleLarge,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                // Bottom Action Row (Accessible large touch targets)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    PipboyButton(
                        text = strings.stepSkip,
                        onClick = {
                            if (currentStepIndex < microSteps.size - 1) {
                                currentStepIndex++
                            } else {
                                onCompleteRoutine()
                            }
                        },
                        isSecondary = true,
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                    )

                    PipboyButton(
                        text = strings.stepDone,
                        onClick = {
                            if (currentStep != null) {
                                onStepCompleted(currentStep)
                            }
                            if (currentStepIndex < microSteps.size - 1) {
                                currentStepIndex++
                            } else {
                                onCompleteRoutine()
                            }
                        },
                        modifier = Modifier
                            .weight(1.2f)
                            .fillMaxSize()
                    )
                }
            }
        }
    }
}

/**
 * Dialog prompting user to rate effort (0 to 5) after finishing a task to calculate realistic LP damage.
 */
@Composable
fun EffortRatingDialog(
    quest: Quest,
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onConfirmEffort: (Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var effortRating by remember { mutableIntStateOf(1) }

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

    val calculatedLpDamage = (baseActivationCost + (durationMins * categoryMultiplier * effortScale)).toInt().coerceIn(5, 60)

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = strings.rateEffortTitle,
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "${strings.durationLabel.substringBefore(":")}: ${String.format(Locale.getDefault(), "%.1f", durationMins)} Min | ${strings.rateEffortPrompt}",
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.primary
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    (0..5).forEach { rating ->
                        val isSelected = effortRating == rating
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 2.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
                                .border(1.dp, pipboyColors.primary)
                                .clickable { effortRating = rating }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$rating",
                                style = PipboyTypography.labelLarge,
                                color = if (isSelected) pipboyColors.background else pipboyColors.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .padding(10.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "${strings.calculatedLpDamage}: -${calculatedLpDamage} LP",
                            style = PipboyTypography.labelMedium,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        val speedBonusText = if (speedMultiplier > 1.0f) (if (strings.isEnglish) "(SPEED BONUS! 🔥)" else "(TEMPO-BONUS! 🔥)") else ""
                        Text(
                            text = "${strings.rewardEarned}: +$earnedCaps ${strings.capsUnit} & +$earnedXp ${strings.lvlLabel} $speedBonusText",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    PipboyButton(
                        text = strings.cancel,
                        onClick = onDismiss,
                        isSecondary = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    PipboyButton(
                        text = "${strings.finishAndEarn} (+$earnedCaps ${strings.capsUnit})",
                        onClick = { onConfirmEffort(effortRating) }
                    )
                }
            }
        }
    }
}

/**
 * Dialog for adding a new quest with Pip-Boy styling
 */
@Composable
fun AddQuestDialog(
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onSave: (Quest) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var durationText by remember { mutableStateOf("15") }
    var category by remember { mutableStateOf(QuestCategory.HOUSEHOLD) }
    var timeSlot by remember { mutableStateOf(QuestTimeSlot.ANYTIME) }
    var socialMultiplierSlider by remember { mutableFloatStateOf(0.4f) }
    var selectedDays by remember { mutableStateOf(PlannerDay.entries.toSet()) }
    var weekInterval by remember { mutableIntStateOf(1) }
    var isEssential by remember { mutableStateOf(true) }
    var microStep1 by remember { mutableStateOf("") }
    var microStep2 by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = strings.addNewQuestTitle,
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(strings.titleLabel, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(strings.descLabel, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                OutlinedTextField(
                    value = durationText,
                    onValueChange = { input -> durationText = input.filter { it.isDigit() } },
                    label = { Text(strings.durationLabel, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                Text(
                    text = strings.categoryLabel,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        text = strings.household,
                        isSelected = category == QuestCategory.HOUSEHOLD,
                        onClick = { category = QuestCategory.HOUSEHOLD }
                    )
                    FilterChip(
                        text = strings.work,
                        isSelected = category == QuestCategory.WORK,
                        onClick = { category = QuestCategory.WORK }
                    )
                    FilterChip(
                        text = strings.social,
                        isSelected = category == QuestCategory.SOCIAL,
                        onClick = { category = QuestCategory.SOCIAL }
                    )
                }

                Text(
                    text = strings.timeSlotLabel,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        text = strings.morningSlot,
                        isSelected = timeSlot == QuestTimeSlot.MORNING,
                        onClick = { timeSlot = QuestTimeSlot.MORNING }
                    )
                    FilterChip(
                        text = strings.afternoonSlot,
                        isSelected = timeSlot == QuestTimeSlot.AFTERNOON,
                        onClick = { timeSlot = QuestTimeSlot.AFTERNOON }
                    )
                    FilterChip(
                        text = strings.eveningSlot,
                        isSelected = timeSlot == QuestTimeSlot.EVENING,
                        onClick = { timeSlot = QuestTimeSlot.EVENING }
                    )
                    FilterChip(
                        text = strings.anytimeSlot,
                        isSelected = timeSlot == QuestTimeSlot.ANYTIME,
                        onClick = { timeSlot = QuestTimeSlot.ANYTIME }
                    )
                }

                if (category == QuestCategory.SOCIAL) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(pipboyColors.dark)
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "${strings.socialFactor}: x${String.format(Locale.getDefault(), "%.2f", socialMultiplierSlider)}",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Slider(
                            value = socialMultiplierSlider,
                            onValueChange = { socialMultiplierSlider = it },
                            valueRange = 0.2f..0.8f,
                            colors = SliderDefaults.colors(
                                thumbColor = pipboyColors.primary,
                                activeTrackColor = pipboyColors.primary,
                                inactiveTrackColor = pipboyColors.surface
                            )
                        )
                    }
                }

                Text(
                    text = strings.daysLabel,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                // Quick frequency toggle: Daily vs Specific Days
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        text = strings.daily,
                        isSelected = selectedDays.size == 7,
                        onClick = {
                            selectedDays = PlannerDay.entries.toSet()
                        }
                    )
                    FilterChip(
                        text = if (strings.isEnglish) "Specific Days" else "Bestimmte Tage",
                        isSelected = selectedDays.size < 7,
                        onClick = {
                            if (selectedDays.size == 7) selectedDays = setOf(PlannerDay.MONTAG)
                        }
                    )
                }

                if (selectedDays.size < 7) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(PlannerDay.entries) { day ->
                            val isDaySelected = selectedDays.contains(day)
                            FilterChip(
                                text = day.shortName,
                                isSelected = isDaySelected,
                                onClick = {
                                    selectedDays = if (isDaySelected) {
                                        if (selectedDays.size > 1) selectedDays - day else selectedDays
                                    } else {
                                        selectedDays + day
                                    }
                                }
                            )
                        }
                    }
                }

                // Me+ Style: Wiederholungs-Intervall (Optional / Wöchentlich)
                Text(
                    text = strings.intervalLabel,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        text = strings.everyWeek,
                        isSelected = weekInterval == 1,
                        onClick = { weekInterval = 1 }
                    )
                    FilterChip(
                        text = strings.every2Weeks,
                        isSelected = weekInterval == 2,
                        onClick = { weekInterval = 2 }
                    )
                    FilterChip(
                        text = strings.every3Weeks,
                        isSelected = weekInterval == 3,
                        onClick = { weekInterval = 3 }
                    )
                    FilterChip(
                        text = strings.every4Weeks,
                        isSelected = weekInterval == 4,
                        onClick = { weekInterval = 4 }
                    )
                }

                Text(
                    text = strings.protectionModeStatus,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                FilterChip(
                    text = if (isEssential) strings.essentialBadge else strings.optionalBadge,
                    isSelected = isEssential,
                    onClick = { isEssential = !isEssential }
                )

                Text(
                    text = strings.microStepsLabel,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                OutlinedTextField(
                    value = microStep1,
                    onValueChange = { microStep1 = it },
                    label = { Text(strings.step1, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                OutlinedTextField(
                    value = microStep2,
                    onValueChange = { microStep2 = it },
                    label = { Text(strings.step2, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PipboyButton(
                        text = strings.cancel,
                        onClick = onDismiss,
                        isSecondary = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    PipboyButton(
                        text = strings.save,
                        onClick = {
                            if (title.isNotBlank()) {
                                val duration = durationText.toIntOrNull() ?: 15
                                val mSteps = mutableListOf<MicroStep>()
                                if (microStep1.isNotBlank()) mSteps.add(MicroStep(text = microStep1.trim()))
                                if (microStep2.isNotBlank()) mSteps.add(MicroStep(text = microStep2.trim()))

                                onSave(
                                    Quest(
                                        title = title.trim(),
                                        description = description.trim(),
                                        durationMinutes = duration,
                                        category = category,
                                        timeSlot = timeSlot,
                                        socialMultiplier = socialMultiplierSlider,
                                        targetDays = selectedDays,
                                        weekInterval = weekInterval,
                                        isEssentialForLowEnergy = isEssential,
                                        microSteps = mSteps
                                    )
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}
