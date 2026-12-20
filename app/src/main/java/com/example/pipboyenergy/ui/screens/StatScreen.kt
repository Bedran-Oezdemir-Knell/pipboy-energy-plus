package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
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
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.AttributeXp
import com.example.pipboyenergy.data.model.Perk
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.SpecialAttribute
import com.example.pipboyenergy.data.model.StaticNoiseLevel
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.data.model.endRegenerationBonus
import com.example.pipboyenergy.data.model.reactorXpBonus
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.PipboyProgressBar
import com.example.pipboyenergy.ui.components.VaultBoyStatusDisplay
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StatScreen(
    currentHp: Int,
    maxHp: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    quests: List<Quest> = emptyList(),
    attributeXp: AttributeXp = AttributeXp(),
    perks: List<Perk> = emptyList(),
    staticNoiseLevel: StaticNoiseLevel = StaticNoiseLevel.OFF,
    isScreenActive: Boolean = true,
    onToggleLowEnergy: () -> Unit,
    onStaticNoiseLevelChange: (StaticNoiseLevel) -> Unit = {},
    onAddXpAndCaps: (Int, Int) -> Unit,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    val hpPercentage = if (maxHp > 0) ((currentHp.toFloat() / maxHp.toFloat()) * 100).toInt() else 100
    val vaultStatus = VaultBoyStatus.fromHp(currentHp)
    val scrollState = rememberScrollState()
    val reactorRequester = remember { BringIntoViewRequester() }
    val lowEnergyRequester = remember { BringIntoViewRequester() }
    val perksRequester = remember { BringIntoViewRequester() }

    LaunchedEffect(tutorialStep) {
        when (tutorialStep) {
            1 -> lowEnergyRequester.bringIntoView()
            2 -> reactorRequester.bringIntoView()
            3 -> perksRequester.bringIntoView()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Vault Boy Status Graphic & LP Condition Display (Internationalized!)
        VaultBoyStatusDisplay(
            hpPercentage = hpPercentage,
            status = vaultStatus,
            isEnglish = isEnglish
        )

        // Reactor Body-Doubling Focus Timer
        ReactorFocusTimer(
            modifier = Modifier
                .bringIntoViewRequester(reactorRequester)
                .tutorialTarget(
                    step = 2,
                    isActive = tutorialStep == 2,
                    accentColor = pipboyColors.primary,
                    targetId = "stat-reactor"
                ),
            strings = strings,
            isEnglish = isEnglish,
            staticNoiseLevel = staticNoiseLevel,
            isScreenActive = isScreenActive,
            onStaticNoiseLevelChange = onStaticNoiseLevelChange,
            onAddReward = onAddXpAndCaps
        )

        PipboyCard(
            modifier = Modifier.tutorialTarget(
                step = 3,
                isActive = tutorialStep == 3,
                accentColor = pipboyColors.primary,
                targetId = "stat-attributes"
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
                                color = pipboyColors.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${strings.attributeLevel} ${attributeXp.levelFor(attribute)}  ${xp % AttributeXp.XP_PER_ATTRIBUTE_LEVEL}/${AttributeXp.XP_PER_ATTRIBUTE_LEVEL} XP",
                                style = PipboyTypography.labelSmall,
                                color = pipboyColors.secondary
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
                                color = pipboyColors.secondary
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
                    step = 3,
                    isActive = tutorialStep == 3,
                    accentColor = pipboyColors.primary,
                    targetId = "stat-perks"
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
                                color = if (perk.isUnlocked) pipboyColors.primary else pipboyColors.textDim,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (perk.isUnlocked) strings.perkUnlocked else strings.perkLocked,
                                style = PipboyTypography.labelSmall,
                                color = if (perk.isUnlocked) pipboyColors.secondary else pipboyColors.textDim
                            )
                        }
                        Text(
                            text = if (isEnglish) perk.descriptionEn else perk.descriptionDe,
                            style = PipboyTypography.bodyMedium,
                            color = if (perk.isUnlocked) pipboyColors.primary else pipboyColors.textDim
                        )
                    }
                }
            }
        }

        // Health Points Information Card
        PipboyCard(
            modifier = Modifier.tutorialTarget(
                step = 1,
                isActive = tutorialStep == 1,
                accentColor = pipboyColors.primary,
                targetId = "stat-life-points"
            ),
            title = strings.lifePointsTitle,
            badgeText = strings.bodyCondition
        ) {
            Text(
                text = strings.lifePointsDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
        }

        // Low Energy Mode Banner
        PipboyCard(
            modifier = Modifier
                .bringIntoViewRequester(lowEnergyRequester)
                .tutorialTarget(
                    step = 1,
                    isActive = tutorialStep == 1,
                    accentColor = pipboyColors.primary,
                    targetId = "stat-low-energy"
                ),
            title = strings.lowEnergyTitle,
            badgeText = if (isEnglish) (if (lowEnergyMode) "ACTIVE" else "INACTIVE") else (if (lowEnergyMode) "AKTIV" else "INAKTIV"),
            borderColor = pipboyColors.primary
        ) {
            Text(
                text = strings.lowEnergyDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            PipboyButton(
                text = if (lowEnergyMode) strings.deactivateProtection else strings.activateProtection,
                onClick = onToggleLowEnergy,
                modifier = Modifier.fillMaxWidth(),
                isWarning = lowEnergyMode
            )
        }

        // Vault-Tec Support Wisdom
        PipboyCard(title = strings.vaultImpulseTitle) {
            Text(
                text = strings.vaultImpulseText,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.secondary
            )
        }
    }
}

@Composable
fun ReactorFocusTimer(
    modifier: Modifier = Modifier,
    strings: PipboyStrings,
    isEnglish: Boolean,
    staticNoiseLevel: StaticNoiseLevel,
    isScreenActive: Boolean,
    onStaticNoiseLevelChange: (StaticNoiseLevel) -> Unit,
    onAddReward: (Int, Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var selectedMinutes by remember { mutableIntStateOf(15) }
    var remainingSeconds by remember { mutableIntStateOf(15 * 60) }
    var isRunning by remember { mutableStateOf(false) }
    var showManualDialog by remember { mutableStateOf(false) }
    var audioUnavailable by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1000L)
            remainingSeconds -= 1
        } else if (isRunning && remainingSeconds <= 0) {
            isRunning = false
            remainingSeconds = selectedMinutes * 60
            onAddReward(10, 5) // +10 XP, +5 Caps reward
        }
    }

    LaunchedEffect(isRunning, isScreenActive, staticNoiseLevel) {
        audioUnavailable = false
        if (isRunning && isScreenActive && staticNoiseLevel != StaticNoiseLevel.OFF) {
            audioUnavailable = !playBrownNoise(staticNoiseLevel)
        }
    }

    PipboyCard(
        modifier = modifier,
        title = strings.reactorTimerTitle,
        badgeText = "REACTOR"
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // Info Row with [?] button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(2.dp))
                        .background(pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .clickable { showManualDialog = true }
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = "[?]",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            val mins = remainingSeconds / 60
            val secs = remainingSeconds % 60
            val timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", mins, secs)
            val progress = (remainingSeconds.toFloat() / (selectedMinutes * 60f)).coerceIn(0f, 1f)

            Text(
                text = "⚡ $timeFormatted",
                style = PipboyTypography.titleLarge,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )

            PipboyProgressBar(
                progress = progress,
                label = if (isRunning) strings.focusRunning else "READY"
            )

            Text(
                text = strings.staticNoiseTitle,
                style = PipboyTypography.labelSmall,
                color = pipboyColors.secondary,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                listOf(
                    StaticNoiseLevel.OFF to strings.staticNoiseOff,
                    StaticNoiseLevel.QUIET to strings.staticNoiseQuiet,
                    StaticNoiseLevel.MEDIUM to strings.staticNoiseMedium
                ).forEach { (level, label) ->
                    FilterChip(
                        text = label,
                        isSelected = staticNoiseLevel == level,
                        onClick = { onStaticNoiseLevelChange(level) }
                    )
                }
            }
            if (audioUnavailable) {
                Text(
                    text = strings.staticNoiseUnavailable,
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.warning
                )
            }

            if (!isRunning) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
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
                    FilterChip(
                        text = strings.presetBreak,
                        isSelected = selectedMinutes == 5 && remainingSeconds == 300,
                        onClick = {
                            selectedMinutes = 5
                            remainingSeconds = 300
                        }
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                PipboyButton(
                    text = if (isEnglish) "START REACTOR FOCUS" else "REAKTOR FOKUS STARTEN",
                    onClick = { isRunning = true },
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                PipboyButton(
                    text = strings.pauseOrCancel,
                    onClick = {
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
                    .background(pipboyColors.surface)
                    .border(2.dp, pipboyColors.primary)
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = strings.reactorManualTitle,
                        style = PipboyTypography.titleMedium,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = strings.reactorManualContent,
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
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
