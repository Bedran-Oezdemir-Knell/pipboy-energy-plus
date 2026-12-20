package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.components.SectionChip
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DataScreen(
    moodLogs: List<MoodLog>,
    journalEntries: List<JournalEntry>,
    quests: List<Quest> = emptyList(),
    isEnglish: Boolean,
    onAddMoodLog: (MoodLog) -> Unit,
    onAddJournalEntry: (JournalEntry) -> Unit,
    onAddQuest: ((Quest) -> Unit)? = null,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedSection by remember { mutableIntStateOf(0) } // 0 = Mood Logger, 1 = Journal, 2 = Calendar Heatmap
    val moodListState = rememberLazyListState()

    var newMoodLevel by remember { mutableIntStateOf(3) }
    var newMoodNote by remember { mutableStateOf("") }

    var newJournalText by remember { mutableStateOf("") }

    LaunchedEffect(tutorialStep) {
        if (tutorialStep == 5) selectedSection = 0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Section Selector Tabs: STIMMUNG vs LOGBUCH vs HEATMAP
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SectionChip(
                text = strings.moodProtocol,
                isSelected = selectedSection == 0,
                onClick = { selectedSection = 0 }
            )
            SectionChip(
                text = strings.terminalLog,
                isSelected = selectedSection == 1,
                onClick = { selectedSection = 1 }
            )
            SectionChip(
                text = strings.calendarHeatmap,
                isSelected = selectedSection == 2,
                onClick = { selectedSection = 2 }
            )
        }

        when (selectedSection) {
            0 -> {
                // Mood Tracker Section
                LazyColumn(
                    state = moodListState,
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        PipboyCard(
                            modifier = Modifier.tutorialTarget(
                                step = 5,
                                isActive = tutorialStep == 5,
                                accentColor = pipboyColors.primary,
                                targetId = "data-mood-card"
                            ),
                            title = strings.recordWellbeing
                        ) {
                            Text(
                                text = strings.selectStatePrompt,
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                (1..5).forEach { level ->
                                    val isSelected = newMoodLevel == level

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(horizontal = 2.dp)
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
                                            .border(1.dp, pipboyColors.primary)
                                            .clickable { newMoodLevel = level }
                                            .padding(vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "$level",
                                            style = PipboyTypography.labelLarge,
                                            color = if (isSelected) pipboyColors.background else pipboyColors.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedTextField(
                                value = newMoodNote,
                                onValueChange = { newMoodNote = it },
                                label = { Text(strings.shortNote, style = PipboyTypography.labelSmall) },
                                modifier = Modifier.fillMaxWidth(),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = pipboyColors.primary,
                                    unfocusedBorderColor = pipboyColors.dark,
                                    focusedTextColor = pipboyColors.primary,
                                    unfocusedTextColor = pipboyColors.primary
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            PipboyButton(
                                text = strings.saveEntry,
                                onClick = {
                                    val todayStr = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
                                    onAddMoodLog(MoodLog(moodLevel = newMoodLevel, energyAP = newMoodLevel * 2, note = newMoodNote.trim(), dateString = todayStr))
                                    newMoodNote = ""
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        RetroMoodCanvasGraph(moodLogs = moodLogs, isEnglish = isEnglish)
                    }

                    item {
                        Text(
                            text = strings.pastProtocols,
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    items(moodLogs.reversed(), key = { it.id }) { log ->
                        val dateFormatted = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date(log.timestamp))
                        PipboyCard(title = dateFormatted) {
                            Text(
                                text = "${strings.wellbeingState}: ${log.moodLevel}/5 ${if (log.note.isNotEmpty()) " - \"${log.note}\"" else ""}",
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                        }
                    }
                }
            }
            1 -> {
                // Journal Section
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        PipboyCard(title = strings.terminalThoughts) {
                            OutlinedTextField(
                                value = newJournalText,
                                onValueChange = { newJournalText = it },
                                label = { Text(strings.journalPlaceholder, style = PipboyTypography.labelSmall) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(110.dp),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = pipboyColors.primary,
                                    unfocusedBorderColor = pipboyColors.dark,
                                    focusedTextColor = pipboyColors.primary,
                                    unfocusedTextColor = pipboyColors.primary
                                )
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            PipboyButton(
                                text = strings.saveJournal,
                                onClick = {
                                    if (newJournalText.isNotBlank()) {
                                        onAddJournalEntry(JournalEntry(text = newJournalText.trim()))
                                        newJournalText = ""
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        Text(
                            text = strings.pastProtocols,
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    items(journalEntries.reversed(), key = { it.id }) { entry ->
                        val dateFormatted = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date(entry.timestamp))
                        PipboyCard(title = dateFormatted) {
                            Text(
                                text = entry.text,
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                        }
                    }
                }
            }
            2 -> {
                // Monthly Calendar Heatmap
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        EnergyCalendarGrid(
                            moodLogs = moodLogs,
                            journalEntries = journalEntries,
                            quests = quests,
                            isEnglish = isEnglish,
                            onAddQuest = onAddQuest
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RetroMoodCanvasGraph(
    moodLogs: List<MoodLog>,
    isEnglish: Boolean
) {
    val pipboyColors = LocalPipboyColors.current
    val logs = moodLogs.takeLast(7)

    PipboyCard(
        title = if (isEnglish) "7-DAY WELLBEING TREND" else "7-TAGE STIMMUNGS-TREND",
        badgeText = if (isEnglish) "ANALYSIS" else "ANALYSE"
    ) {
        Column {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .background(pipboyColors.dark)
                    .border(1.dp, pipboyColors.primary)
                    .padding(8.dp)
            ) {
                if (logs.size >= 2) {
                    val widthStep = size.width / (logs.size - 1).coerceAtLeast(1)
                    val points = logs.mapIndexed { index, log ->
                        val x = index * widthStep
                        val y = size.height - ((log.moodLevel - 1) / 4.0f * size.height)
                        Offset(x, y)
                    }

                    for (i in 0 until points.size - 1) {
                        drawLine(
                            color = pipboyColors.primary,
                            start = points[i],
                            end = points[i + 1],
                            strokeWidth = 3f
                        )
                    }

                    points.forEach { pt ->
                        drawCircle(
                            color = pipboyColors.primary,
                            radius = 6f,
                            center = pt
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EnergyCalendarGrid(
    moodLogs: List<MoodLog>,
    journalEntries: List<JournalEntry>,
    quests: List<Quest>,
    isEnglish: Boolean,
    onAddQuest: ((Quest) -> Unit)? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)

    val calendar = remember { java.util.Calendar.getInstance() }
    val year = calendar.get(java.util.Calendar.YEAR)
    val month = calendar.get(java.util.Calendar.MONTH) // 0-based

    val monthName = remember(month, isEnglish) {
        val cal = java.util.Calendar.getInstance()
        cal.set(java.util.Calendar.MONTH, month)
        val format = SimpleDateFormat("MMMM yyyy", if (isEnglish) Locale.ENGLISH else Locale.GERMAN)
        format.format(cal.time).uppercase()
    }

    val daysInMonth = remember(year, month) {
        val cal = java.util.Calendar.getInstance()
        cal.set(year, month, 1)
        cal.getActualMaximum(java.util.Calendar.DAY_OF_MONTH)
    }

    val firstDayOfWeek = remember(year, month) {
        val cal = java.util.Calendar.getInstance()
        cal.set(year, month, 1)
        val dow = cal.get(java.util.Calendar.DAY_OF_WEEK)
        if (dow == java.util.Calendar.SUNDAY) 6 else dow - 2
    }

    val todayDateStr = remember {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())
    }

    var selectedDayStr by remember { mutableStateOf(todayDateStr) }
    var showAddQuestDialog by remember { mutableStateOf(false) }

    val dayHeaders = if (isEnglish) listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN") else listOf("MO", "DI", "MI", "DO", "FR", "SA", "SO")

    PipboyCard(
        title = strings.calendarTitle,
        badgeText = monthName
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Day of week headers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                dayHeaders.forEach { header ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = header,
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Grid of days
            val totalCells = firstDayOfWeek + daysInMonth
            val rows = (totalCells + 6) / 7

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                for (rowIndex in 0 until rows) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        for (colIndex in 0..6) {
                            val dayNumber = rowIndex * 7 + colIndex - firstDayOfWeek + 1
                            if (dayNumber in 1..daysInMonth) {
                                val dateFormattedStr = String.format(Locale.getDefault(), "%02d.%02d.%04d", dayNumber, month + 1, year)

                                val moodCount = moodLogs.count { it.dateString == dateFormattedStr }
                                val questCount = quests.count { it.lastCompletedDate == dateFormattedStr }
                                val journalCount = journalEntries.count {
                                    SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date(it.timestamp)) == dateFormattedStr
                                }
                                val totalActivity = moodCount + questCount + journalCount

                                val cellAlpha = when {
                                    totalActivity >= 3 -> 1.0f
                                    totalActivity == 2 -> 0.65f
                                    totalActivity == 1 -> 0.35f
                                    else -> 0.1f
                                }

                                val isToday = dateFormattedStr == todayDateStr
                                val isSelected = dateFormattedStr == selectedDayStr

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .padding(2.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(pipboyColors.primary.copy(alpha = cellAlpha))
                                        .border(
                                            width = if (isSelected || isToday) 2.dp else 1.dp,
                                            color = if (isSelected) pipboyColors.primary else if (isToday) pipboyColors.secondary else pipboyColors.dark
                                        )
                                        .clickable { selectedDayStr = dateFormattedStr },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$dayNumber",
                                        style = PipboyTypography.labelSmall,
                                        color = if (cellAlpha > 0.5f) pipboyColors.background else pipboyColors.primary,
                                        fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            } else {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .padding(2.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Legend below grid
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (isEnglish) "0% ACTIVITY" else "0% AKTIVITÄT",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.textDim
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    listOf(0.1f, 0.35f, 0.65f, 1.0f).forEach { alpha ->
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(pipboyColors.primary.copy(alpha = alpha))
                                .border(1.dp, pipboyColors.dark)
                        )
                    }
                }
                Text(
                    text = if (isEnglish) "100% HIGH" else "100% HOCH",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.primary
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(10.dp))

    // Selected Day Detail Card
    val dayMoods = moodLogs.filter { it.dateString == selectedDayStr }
    val dayQuests = quests.filter { it.lastCompletedDate == selectedDayStr }
    val dayJournals = journalEntries.filter {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date(it.timestamp)) == selectedDayStr
    }

    PipboyCard(
        title = "${strings.dayDetailsTitle} $selectedDayStr",
        borderColor = pipboyColors.primary
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            if (dayMoods.isEmpty() && dayQuests.isEmpty() && dayJournals.isEmpty()) {
                Text(
                    text = strings.noActivityDay,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.textDim
                )
            } else {
                if (dayMoods.isNotEmpty()) {
                    Text(
                        text = if (isEnglish) "📊 MOOD LOGS:" else "📊 STIMMUNGS-EINTRÄGE:",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    dayMoods.forEach { mood ->
                        Text(
                            text = "• Level ${mood.moodLevel}/5 ${if (mood.note.isNotEmpty()) "- \"${mood.note}\"" else ""}",
                            style = PipboyTypography.bodyMedium,
                            color = pipboyColors.primary
                        )
                    }
                }

                if (dayQuests.isNotEmpty()) {
                    Text(
                        text = if (isEnglish) "✓ COMPLETED QUESTS:" else "✓ ERLEDIGTE QUESTS:",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    dayQuests.forEach { quest ->
                        Text(
                            text = "• ${quest.title} (${quest.durationMinutes}m)",
                            style = PipboyTypography.bodyMedium,
                            color = pipboyColors.primary
                        )
                    }
                }

                if (dayJournals.isNotEmpty()) {
                    Text(
                        text = if (isEnglish) "📖 TERMINAL LOGS:" else "📖 TERMINAL LOGBUCH:",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    dayJournals.forEach { entry ->
                        Text(
                            text = "• \"${entry.text}\"",
                            style = PipboyTypography.bodyMedium,
                            color = pipboyColors.primary
                        )
                    }
                }
            }

            if (onAddQuest != null) {
                Spacer(modifier = Modifier.height(6.dp))
                PipboyButton(
                    text = strings.addQuestFromHeatmap,
                    onClick = { showAddQuestDialog = true },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }

    if (showAddQuestDialog && onAddQuest != null) {
        AddQuestDialog(
            strings = strings,
            onDismiss = { showAddQuestDialog = false },
            onSave = { newQuest ->
                onAddQuest.invoke(newQuest)
                showAddQuestDialog = false
            }
        )
    }
}
