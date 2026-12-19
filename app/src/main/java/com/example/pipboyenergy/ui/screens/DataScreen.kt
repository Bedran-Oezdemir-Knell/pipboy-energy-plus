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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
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
    isEnglish: Boolean,
    onAddMoodLog: (MoodLog) -> Unit,
    onAddJournalEntry: (JournalEntry) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedSection by remember { mutableIntStateOf(0) } // 0 = Mood Logger, 1 = Journal

    var newMoodLevel by remember { mutableIntStateOf(3) }
    var newMoodNote by remember { mutableStateOf("") }

    var newJournalText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Section Selector Tabs: STIMMUNG vs LOGBUCH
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
        }

        when (selectedSection) {
            0 -> {
                // Mood Tracker Section
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        PipboyCard(title = strings.recordWellbeing) {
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
                                    val sdf = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                                    val log = MoodLog(
                                        dateString = sdf.format(Date()),
                                        moodLevel = newMoodLevel,
                                        energyAP = newMoodLevel * 2,
                                        note = newMoodNote.trim()
                                    )
                                    onAddMoodLog(log)
                                    newMoodNote = ""
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Retro Vault-Tec Mood Trends Canvas Graph!
                    if (moodLogs.isNotEmpty()) {
                        item {
                            RetroMoodCanvasGraph(
                                moodLogs = moodLogs,
                                isEnglish = isEnglish
                            )
                        }
                    }

                    item {
                        Text(
                            text = strings.pastProtocols,
                            style = PipboyTypography.titleMedium,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    items(moodLogs.reversed(), key = { it.id }) { log ->
                        val status = VaultBoyStatus.fromAp(log.energyAP)
                        PipboyCard(
                            title = log.dateString,
                            badgeText = "${strings.wellbeingState}: ${log.moodLevel}/5"
                        ) {
                            Text(
                                text = "${strings.wellbeingState}: ${status.getTitle(isEnglish)}",
                                style = PipboyTypography.labelSmall,
                                color = pipboyColors.secondary
                            )
                            if (log.note.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "\"${log.note}\"",
                                    style = PipboyTypography.bodyMedium,
                                    color = pipboyColors.primary
                                )
                            }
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
                                    .height(120.dp),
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
                                        val entry = JournalEntry(
                                            text = newJournalText.trim()
                                        )
                                        onAddJournalEntry(entry)
                                        newJournalText = ""
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                enabled = newJournalText.isNotBlank()
                            )
                        }
                    }

                    items(journalEntries.reversed(), key = { it.id }) { entry ->
                        val sdf = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
                        PipboyCard(
                            title = entry.title,
                            badgeText = sdf.format(Date(entry.timestamp))
                        ) {
                            Text(
                                text = entry.text,
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                        }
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
        badgeText = "ANALYSIS"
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
                        val y = size.height - ((log.moodLevel.toFloat() / 5f) * size.height)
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
