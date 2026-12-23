@file:OptIn(ExperimentalLayoutApi::class)
package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.pipboyenergy.data.model.AttributeXp
import com.example.pipboyenergy.data.model.Perk
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.SpecialAttribute
import com.example.pipboyenergy.data.model.endRegenerationBonus
import com.example.pipboyenergy.data.model.reactorXpBonus
import com.example.pipboyenergy.ui.components.DialogHeader
import com.example.pipboyenergy.ui.components.FilterChip
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.PipboyProgressBar
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import androidx.compose.foundation.layout.width
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun FocusScreen(
    attributeXp: AttributeXp,
    perks: List<Perk>,
    autoBreakEnabled: Boolean,
    isEnglish: Boolean,
    onAddXpAndCaps: (Int, Int) -> Unit,
    onToggleAutoBreak: () -> Unit,
    tutorialStep: Int? = null
) {
    val colors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    val reactorRequester = remember { BringIntoViewRequester() }
    val perksRequester = remember { BringIntoViewRequester() }

    LaunchedEffect(tutorialStep) {
        when (tutorialStep) {
            3 -> reactorRequester.bringIntoView()
            4 -> perksRequester.bringIntoView()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ReactorFocusTimer(
            modifier = Modifier
                .bringIntoViewRequester(reactorRequester)
                .tutorialTarget(
                    step = 3,
                    isActive = tutorialStep == 3,
                    accentColor = colors.primary,
                    targetId = "focus-reactor"
                ),
            strings = strings,
            isEnglish = isEnglish,
            autoBreakEnabled = autoBreakEnabled,
            onAddReward = onAddXpAndCaps,
            onToggleAutoBreak = onToggleAutoBreak
        )

        PipboyCard(
            modifier = Modifier.tutorialTarget(
                step = 4,
                isActive = tutorialStep == 4,
                accentColor = colors.primary,
                targetId = "focus-attributes"
            ),
            title = strings.attributesTitle
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SpecialAttribute.entries.forEach { attribute ->
                    val xp = attributeXp.xpFor(attribute)
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "${attribute.code} / ${if (isEnglish) attribute.nameEn else attribute.nameDe}",
                                style = PipboyTypography.labelSmall,
                                color = colors.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${strings.attributeLevel} ${attributeXp.levelFor(attribute)}  ${xp % AttributeXp.XP_PER_ATTRIBUTE_LEVEL}/${AttributeXp.XP_PER_ATTRIBUTE_LEVEL} XP",
                                style = PipboyTypography.labelSmall,
                                color = colors.secondary
                            )
                        }
                        PipboyProgressBar(progress = attributeXp.progressFor(attribute))
                        val bonusLabel = when (attribute) {
                            SpecialAttribute.END -> attributeXp.endRegenerationBonus()
                                .takeIf { it > 0 }
                                ?.let(strings::endRegenBonusLabel)
                            SpecialAttribute.INT -> attributeXp.reactorXpBonus()
                                .takeIf { it > 0 }
                                ?.let(strings::reactorBonusLabel)
                            else -> null
                        }
                        if (bonusLabel != null) {
                            Text(
                                text = bonusLabel,
                                style = PipboyTypography.labelSmall,
                                color = colors.secondary
                            )
                        }
                    }
                }
            }
        }

        PipboyCard(
            modifier = Modifier
                .bringIntoViewRequester(perksRequester)
                .tutorialTarget(
                    step = 4,
                    isActive = tutorialStep == 4,
                    accentColor = colors.primary,
                    targetId = "focus-perks"
                ),
            title = strings.perksTitle
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                perks.forEach { perk ->
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = if (isEnglish) perk.titleEn else perk.titleDe,
                                style = PipboyTypography.labelSmall,
                                color = if (perk.isUnlocked) colors.primary else colors.textDim,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (perk.isUnlocked) strings.perkUnlocked else strings.perkLocked,
                                style = PipboyTypography.labelSmall,
                                color = if (perk.isUnlocked) colors.secondary else colors.textDim
                            )
                        }
                        Text(
                            text = if (isEnglish) perk.descriptionEn else perk.descriptionDe,
                            style = PipboyTypography.bodyMedium,
                            color = if (perk.isUnlocked) colors.primary else colors.textDim
                        )
                        val rewardTitle = if (isEnglish) perk.itemRewardTitleEn else perk.itemRewardTitleDe
                        if (perk.isUnlocked && !rewardTitle.isNullOrBlank()) {
                            Text(
                                text = if (isEnglish) "🎁 REWARD: $rewardTitle" else "🎁 BELOHNUNG: $rewardTitle",
                                style = PipboyTypography.labelSmall,
                                color = colors.secondary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

enum class FocusTimerMode {
    FOCUS,
    BREAK
}

@Composable
fun ReactorFocusTimer(
    modifier: Modifier = Modifier,
    strings: PipboyStrings,
    isEnglish: Boolean,
    autoBreakEnabled: Boolean,
    onAddReward: (Int, Int) -> Unit,
    onToggleAutoBreak: () -> Unit
) {
    val colors = LocalPipboyColors.current
    val haptic = LocalHapticFeedback.current
    var selectedMinutes by remember { mutableIntStateOf(15) }
    var remainingSeconds by remember { mutableIntStateOf(15 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var timerMode by remember { mutableStateOf(FocusTimerMode.FOCUS) }
    var showManualDialog by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, remainingSeconds, timerMode, autoBreakEnabled) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
        } else if (isRunning && remainingSeconds <= 0) {
            try {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            } catch (_: Exception) {}

            if (timerMode == FocusTimerMode.FOCUS) {
                onAddReward(10, 5)
                if (autoBreakEnabled) {
                    timerMode = FocusTimerMode.BREAK
                    remainingSeconds = 5 * 60
                    isRunning = true
                } else {
                    timerMode = FocusTimerMode.FOCUS
                    remainingSeconds = selectedMinutes * 60
                    isRunning = false
                }
            } else {
                timerMode = FocusTimerMode.FOCUS
                remainingSeconds = selectedMinutes * 60
                isRunning = false
            }
        }
    }

    PipboyCard(
        modifier = modifier,
        title = if (timerMode == FocusTimerMode.BREAK) strings.cooldownTitle else strings.reactorTimerTitle,
        badgeText = if (timerMode == FocusTimerMode.BREAK) strings.cooldownBadge else "REACTOR",
        borderColor = if (timerMode == FocusTimerMode.BREAK) colors.secondary else colors.primary
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (timerMode == FocusTimerMode.FOCUS && !isRunning) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.autoBreakLabel,
                            style = PipboyTypography.labelSmall,
                            color = colors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        FilterChip(
                            text = if (autoBreakEnabled) strings.autoBreakOn else strings.autoBreakOff,
                            isSelected = autoBreakEnabled,
                            onClick = onToggleAutoBreak
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(2.dp))
                        .background(colors.dark)
                        .border(1.dp, colors.primary)
                        .clickable { showManualDialog = true }
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "[?]",
                        style = PipboyTypography.labelSmall,
                        color = colors.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            val mins = remainingSeconds / 60
            val secs = remainingSeconds % 60
            val timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", mins, secs)
            val totalSeconds = if (timerMode == FocusTimerMode.BREAK) 300f else (selectedMinutes * 60f)
            val progress = (remainingSeconds.toFloat() / totalSeconds).coerceIn(0f, 1f)

            Text(
                text = (if (timerMode == FocusTimerMode.BREAK) "☕ " else "⚡ ") + timeFormatted,
                style = PipboyTypography.titleLarge,
                color = if (timerMode == FocusTimerMode.BREAK) colors.secondary else colors.primary,
                fontWeight = FontWeight.Bold
            )

            PipboyProgressBar(
                progress = progress,
                label = if (timerMode == FocusTimerMode.BREAK) strings.cooldownRunning else if (isRunning) strings.focusRunning else "READY"
            )

            if (!isRunning && timerMode == FocusTimerMode.FOCUS) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(5, 15, 25).forEach { minsPreset ->
                        FilterChip(
                            text = "$minsPreset MIN",
                            isSelected = selectedMinutes == minsPreset,
                            onClick = {
                                selectedMinutes = minsPreset
                                remainingSeconds = minsPreset * 60
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
                PipboyButton(
                    text = if (isEnglish) "START REACTOR FOCUS" else "REAKTOR FOKUS STARTEN",
                    onClick = {
                        try {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        } catch (_: Exception) {}
                        isRunning = true
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            } else if (timerMode == FocusTimerMode.BREAK) {
                PipboyButton(
                    text = strings.skipBreak,
                    onClick = {
                        try {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        } catch (_: Exception) {}
                        timerMode = FocusTimerMode.FOCUS
                        remainingSeconds = selectedMinutes * 60
                        isRunning = false
                    },
                    isSecondary = true,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                PipboyButton(
                    text = strings.pauseOrCancel,
                    onClick = {
                        try {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        } catch (_: Exception) {}
                        isRunning = false
                        remainingSeconds = selectedMinutes * 60
                    },
                    isSecondary = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }

    if (showManualDialog) {
        Dialog(onDismissRequest = { showManualDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.surface)
                    .border(2.dp, colors.primary)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DialogHeader(
                        title = strings.reactorManualTitle,
                        onClose = { showManualDialog = false },
                        isEnglish = isEnglish
                    )
                    Text(
                        text = strings.reactorManualContent,
                        style = PipboyTypography.bodyMedium,
                        color = colors.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    PipboyButton(
                        text = strings.reactorManualGotIt,
                        onClick = { showManualDialog = false },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
