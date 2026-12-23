package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.window.DialogProperties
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SurvivalHabit
import com.example.pipboyenergy.ui.components.DialogHeader
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.PipboyProgressBar
import com.example.pipboyenergy.ui.components.SectionChip
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import java.util.Locale

private fun localizedSurvivalHabitTitle(habit: SurvivalHabit, isEnglish: Boolean): String = when (habit.id) {
    "default-habit-water" -> if (isEnglish) "Drink 1 glass of water (+10 LP)" else "1 Glas Wasser trinken (+10 LP)"
    "default-habit-air" -> if (isEnglish) "Open window & breathe 3 times (+10 LP)" else "Fenster öffnen & 3x tief atmen (+10 LP)"
    "default-habit-cold" -> if (isEnglish) "Refresh face with cold water (+15 LP)" else "Gesicht mit kaltem Wasser erfrischen (+15 LP)"
    else -> when (habit.title) {
        "1 Glas Wasser trinken (+10 LP)" -> if (isEnglish) "Drink 1 glass of water (+10 LP)" else habit.title
        "Fenster öffnen & 3x tief atmen (+10 LP)" -> if (isEnglish) "Open window & breathe 3 times (+10 LP)" else habit.title
        "Gesicht mit kaltem Wasser erfrischen (+15 LP)" -> if (isEnglish) "Refresh face with cold water (+15 LP)" else habit.title
        else -> habit.title
    }
}

private fun localizedSurvivalHabitDescription(habit: SurvivalHabit, isEnglish: Boolean): String = when (habit.id) {
    "default-habit-water" -> if (isEnglish) "Rehydrate your body and restore your energy." else "Körper rehydrieren - bringt deine Lebensgeister zurück."
    "default-habit-air" -> if (isEnglish) "Fresh air supplies your brain with oxygen." else "Frische Luft versorgt dein Gehirn mit Sauerstoff."
    "default-habit-cold" -> if (isEnglish) "Activates the parasympathetic system and reduces stress." else "Aktiviert den Parasympathikus & reduziert Stress."
    else -> when (habit.description) {
        "Körper rehydrieren - bringt deine Lebensgeister zurück." -> if (isEnglish) "Rehydrate your body and restore your energy." else habit.description
        "Frische Luft versorgt dein Gehirn mit Sauerstoff." -> if (isEnglish) "Fresh air supplies your brain with oxygen." else habit.description
        "Aktiviert den Parasympathikus & reduziert Stress." -> if (isEnglish) "Activates the parasympathetic system and reduces stress." else habit.description
        else -> habit.description
    }
}

private fun localizedRewardTitle(reward: SelfCareReward, isEnglish: Boolean): String = when (reward.id) {
    "default-reward-rest" -> if (isEnglish) "15 minutes of guilt-free doing nothing" else "15 Minuten folgenfreies Nichtstun"
    "default-reward-drink" -> if (isEnglish) "Enjoy your favorite tea or coffee" else "Lieblings-Tee / Kaffee genießen"
    "default-reward-series" -> if (isEnglish) "Watch a favorite series or YouTube video" else "Lieblings-Serie / YouTube Video schauen"
    else -> when (reward.title) {
        "15 Minuten folgenfreies Nichtstun" -> if (isEnglish) "15 minutes of guilt-free doing nothing" else reward.title
        "Lieblings-Tee / Kaffee genießen" -> if (isEnglish) "Enjoy your favorite tea or coffee" else reward.title
        "Lieblings-Serie / YouTube Video schauen" -> if (isEnglish) "Watch a favorite series or YouTube video" else reward.title
        else -> reward.title
    }
}

private fun localizedRewardDescription(reward: SelfCareReward, isEnglish: Boolean): String = when (reward.id) {
    "default-reward-rest" -> if (isEnglish) "Lie down and relax without guilt." else "Leg dich hin und entspanne ohne schlechtes Gewissen."
    "default-reward-drink" -> if (isEnglish) "Enjoy a warm feel-good drink." else "Gönne dir ein warmes Wohlfühl-Getränk."
    "default-reward-series" -> if (isEnglish) "Watch one episode completely relaxed." else "1 Folge vollkommen entspannt anschauen."
    else -> when (reward.description) {
        "Leg dich hin und entspanne ohne schlechtes Gewissen." -> if (isEnglish) "Lie down and relax without guilt." else reward.description
        "Gönne dir ein warmes Wohlfühl-Getränk." -> if (isEnglish) "Enjoy a warm feel-good drink." else reward.description
        "1 Folge vollkommen entspannt anschauen." -> if (isEnglish) "Watch one episode completely relaxed." else reward.description
        else -> reward.description
    }
}

@Composable
fun ItemsScreen(
    caps: Int,
    rewards: List<SelfCareReward>,
    survivalHabits: List<SurvivalHabit>,
    isEnglish: Boolean,
    onToggleSurvivalHabit: (SurvivalHabit) -> Unit,
    onAddSurvivalHabit: (SurvivalHabit) -> Unit,
    onDeleteSurvivalHabit: (String) -> Unit,
    onClaimReward: (SelfCareReward) -> Unit,
    onAddReward: (SelfCareReward) -> Unit,
    onDeleteReward: (String) -> Unit,
    onTickRewardTimers: () -> Unit,
    onHealHp: (Int) -> Unit,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedSection by remember { mutableIntStateOf(0) } // 0 = Survival & Tools, 1 = Caps Rewards Shop

    var showBreathingTool by remember { mutableStateOf(false) }
    var showGroundingTool by remember { mutableStateOf(false) }
    var showAddRewardDialog by remember { mutableStateOf(false) }
    var showAddHabitDialog by remember { mutableStateOf(false) }
    val survivalListState = rememberLazyListState()

    LaunchedEffect(tutorialStep, selectedSection, survivalHabits.size, showBreathingTool) {
        if (tutorialStep == 8) {
            if (selectedSection != 0) {
                selectedSection = 0
            } else {
                val groundingItemIndex = survivalHabits.size + 3 + if (showBreathingTool) 1 else 0
                survivalListState.animateScrollToItem(groundingItemIndex)
            }
        }
    }

    // Live Ticker for Claimed Reward Countdown Timers
    val hasRunningRewardTimer = rewards.any { it.isTimerRunning && it.remainingSeconds > 0L }
    LaunchedEffect(hasRunningRewardTimer) {
        while (hasRunningRewardTimer) {
            delay(1000)
            onTickRewardTimers()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        // Top Navigation Tabs: INVENTORY vs CAPS SHOP
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SectionChip(
                text = strings.survivalAndRelief,
                isSelected = selectedSection == 0,
                onClick = { selectedSection = 0 }
            )
            SectionChip(
                text = strings.shopTab,
                isSelected = selectedSection == 1,
                onClick = { selectedSection = 1 }
            )
        }

        when (selectedSection) {
            0 -> {
                // Survival Habits (LP Regenerators) & Grounding / Breathing Tools
                LazyColumn(
                    state = survivalListState,
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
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
                                    text = strings.survivalHabitsTitle,
                                    style = PipboyTypography.titleMedium,
                                    color = pipboyColors.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(2.dp))
                                        .background(pipboyColors.primary)
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = strings.healthBadge,
                                        style = PipboyTypography.labelSmall,
                                        color = pipboyColors.background,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            PipboyButton(
                                text = strings.addHabit,
                                onClick = { showAddHabitDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        PipboyCard(
                            title = if (isEnglish) "HP REGENERATION" else "LP REGENERATION",
                            badgeText = strings.healthBadge,
                            borderColor = pipboyColors.primary
                        ) {
                            Text(
                                text = strings.survivalHabitsDesc,
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                        }
                    }

                    // Survival Habits list
                    items(survivalHabits, key = { it.id }) { habit ->
                        val cardColor = if (habit.isCompleted) pipboyColors.textDim else pipboyColors.primary

                        PipboyCard(
                            title = localizedSurvivalHabitTitle(habit, isEnglish),
                            badgeText = "+${habit.lpRestoration} LP",
                            borderColor = cardColor
                        ) {
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Text(
                                    text = localizedSurvivalHabitDescription(habit, isEnglish),
                                    style = PipboyTypography.bodyMedium,
                                    color = cardColor,
                                    textDecoration = if (habit.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = strings.delete,
                                        style = PipboyTypography.labelSmall,
                                        color = pipboyColors.textDim,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.clickable { onDeleteSurvivalHabit(habit.id) }
                                    )

                                    PipboyButton(
                                        text = if (habit.isCompleted) "✓ (${habit.lpRestoration} LP)" else "${strings.completeHabit} (+${habit.lpRestoration} LP)",
                                        onClick = { onToggleSurvivalHabit(habit) },
                                        isSecondary = habit.isCompleted
                                    )
                                }
                            }
                        }
                    }

                    item {
                        PipboyCard(
                            title = strings.stimpakBreathing,
                            badgeText = strings.sosRelief,
                            borderColor = pipboyColors.primary
                        ) {
                            Text(
                                text = if (isEnglish) "Guided 4-4-4 breathing exercise for immediate nervous system calm." else "Geführte 4-4-4 Atemübung zur sofortigen Beruhigung des Nervensystems.",
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            PipboyButton(
                                text = if (showBreathingTool) (if (isEnglish) "CLOSE EXERCISE" else "ÜBUNG SCHLIESSEN") else (if (isEnglish) "START STIMPAK (4-4-4)" else "STIMPAK STARTEN (4-4-4)"),
                                onClick = { showBreathingTool = !showBreathingTool },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    if (showBreathingTool) {
                        item {
                            BreathingToolCard(
                                isEnglish = isEnglish,
                                onStop = { showBreathingTool = false },
                                onHealHp = onHealHp
                            )
                        }
                    }

                    item {
                        PipboyCard(
                            modifier = Modifier.tutorialTarget(
                                step = 8,
                                isActive = tutorialStep == 8,
                                accentColor = pipboyColors.primary,
                                targetId = "items-grounding"
                            ),
                            title = strings.radawayGrounding,
                            badgeText = strings.antiPanic,
                            borderColor = pipboyColors.secondary
                        ) {
                            Text(
                                text = if (isEnglish) "Sensory grounding during overload, panic, or racing thoughts." else "Sinnes-Erdung bei Überforderung, Panik oder Gedankenkarussell.",
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            PipboyButton(
                                text = if (showGroundingTool) (if (isEnglish) "CLOSE GROUNDING" else "ERDUNG SCHLIESSEN") else (if (isEnglish) "START RADAWAY GROUNDING" else "RADAWAY ERDUNG STARTEN"),
                                onClick = { showGroundingTool = !showGroundingTool },
                                modifier = Modifier.fillMaxWidth(),
                                isSecondary = true
                            )
                        }
                    }

                    if (showGroundingTool) {
                        item {
                            GroundingToolCard(
                                isEnglish = isEnglish,
                                onStop = { showGroundingTool = false },
                                onHealHp = onHealHp
                            )
                        }
                    }
                }
            }

            1 -> {
                // Caps Shop & Rewards
                val claimedRewards = rewards.filter { it.isClaimed }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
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
                                    text = "> ${strings.shopTab}:",
                                    style = PipboyTypography.titleMedium,
                                    color = pipboyColors.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            PipboyButton(
                                text = strings.addReward,
                                onClick = { showAddRewardDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    item {
                        PipboyCard(title = "${strings.capsAccount}: $caps ${strings.capsUnit}") {
                            Text(
                                text = strings.capsShopDesc,
                                style = PipboyTypography.bodyMedium,
                                color = pipboyColors.primary
                            )
                        }
                    }

                    // Prominent Active Claimed Rewards & Timers Section!
                    if (claimedRewards.isNotEmpty()) {
                        item {
                            Text(
                                text = if (isEnglish) "> ACTIVE REWARDS & TIMERS:" else "> AKTIVE BELOHNUNGEN & TIMER:",
                                style = PipboyTypography.titleMedium,
                                color = pipboyColors.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        items(claimedRewards, key = { "claimed_${it.id}" }) { reward ->
                            val totalSecs = (reward.durationMinutes * 60L).coerceAtLeast(1L)
                            val remainingSecs = reward.remainingSeconds
                            val mins = remainingSecs / 60
                            val secs = remainingSecs % 60
                            val timeStr = String.format(Locale.getDefault(), "%02d:%02d", mins, secs)
                            val progress = (remainingSecs.toFloat() / totalSecs.toFloat()).coerceIn(0f, 1f)

                            PipboyCard(
                                title = "⏱️ ${localizedRewardTitle(reward, isEnglish)}",
                                badgeText = if (isEnglish) (if (remainingSecs > 0L) "RUNNING" else "EXPIRED") else (if (remainingSecs > 0L) "LÄUFT" else "ABGELAUFEN"),
                                borderColor = if (remainingSecs > 0L) pipboyColors.primary else pipboyColors.warning
                            ) {
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = if (remainingSecs > 0L)
                                            (if (isEnglish) "Enjoy your reward! Siren will alarm when time is up." else "Genieße deine Belohnung! Die Atom-Sirene meldet sich bei Ablauf.")
                                        else
                                            (if (isEnglish) "TIME IS UP! Solve the Terminal Minigame to stop the siren." else "ZEIT ABGELAUFEN! Löse das Terminal Minigame um die Sirene zu stoppen."),
                                        style = PipboyTypography.bodyMedium,
                                        color = pipboyColors.primary
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    PipboyProgressBar(
                                        progress = progress,
                                        label = if (isEnglish) "TIME LEFT: $timeStr MIN" else "RESTZEIT: $timeStr MIN",
                                        barColor = if (remainingSecs <= 30L) pipboyColors.warning else pipboyColors.primary
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            text = if (isEnglish) "> AVAILABLE REWARDS IN SHOP:" else "> VERFÜGBARE BELOHNUNGEN IM SHOP:",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Available Rewards List (Unified Pip-Boy Phosphor Font Color!)
                    items(rewards, key = { it.id }) { reward ->
                        val canAfford = caps >= reward.costCaps
                        val cardTextColor = if (reward.isClaimed) pipboyColors.textDim else pipboyColors.primary

                        PipboyCard(
                            title = localizedRewardTitle(reward, isEnglish),
                            badgeText = "${reward.costCaps} ${strings.capsUnit} | ⏱️ ${reward.durationMinutes} MIN",
                            borderColor = cardTextColor
                        ) {
                            if (reward.description.isNotEmpty()) {
                                Text(
                                    text = localizedRewardDescription(reward, isEnglish),
                                    style = PipboyTypography.bodyMedium,
                                    color = cardTextColor
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                            }

                            Text(
                                text = "${strings.rewardDuration} ${reward.durationMinutes} ${if (isEnglish) "minutes" else "Minuten"}",
                                style = PipboyTypography.labelSmall,
                                color = cardTextColor,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = strings.delete,
                                    style = PipboyTypography.labelSmall,
                                    color = pipboyColors.textDim,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.clickable { onDeleteReward(reward.id) }
                                )

                                PipboyButton(
                                    text = if (reward.isClaimed) strings.redeemed else if (canAfford) "${strings.redeemFor} ${reward.costCaps} ${strings.capsUnit}" else strings.notEnoughCaps,
                                    onClick = { onClaimReward(reward) },
                                    enabled = !reward.isClaimed && canAfford,
                                    isSecondary = reward.isClaimed
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddRewardDialog) {
        AddRewardDialog(
            strings = strings,
            onDismiss = { showAddRewardDialog = false },
            onSave = { newReward ->
                onAddReward(newReward)
                showAddRewardDialog = false
            }
        )
    }

    if (showAddHabitDialog) {
        AddSurvivalHabitDialog(
            strings = strings,
            onDismiss = { showAddHabitDialog = false },
            onSave = { newHabit ->
                onAddSurvivalHabit(newHabit)
                showAddHabitDialog = false
            }
        )
    }
}

@Composable
fun BreathingToolCard(
    isEnglish: Boolean,
    onStop: () -> Unit,
    onHealHp: (Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var secondsLeft by remember { mutableIntStateOf(4) }
    var phase by remember { mutableStateOf(if (isEnglish) "INHALE (4s)" else "EINATMEN (4s)") }
    var showRegenDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            phase = if (isEnglish) "INHALE (4s)" else "EINATMEN (4s)"
            for (i in 4 downTo 1) {
                secondsLeft = i
                delay(1000)
            }
            phase = if (isEnglish) "HOLD (4s)" else "ATEM HALTEN (4s)"
            for (i in 4 downTo 1) {
                secondsLeft = i
                delay(1000)
            }
            phase = if (isEnglish) "EXHALE (4s)" else "AUSATMEN (4s)"
            for (i in 4 downTo 1) {
                secondsLeft = i
                delay(1000)
            }
        }
    }

    PipboyCard(
        title = if (isEnglish) "STIMPAK BREATHING GUIDE" else "STIMPAK ATEM-GUIDE",
        borderColor = pipboyColors.primary
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.dark)
                    .border(1.dp, pipboyColors.primary)
                    .padding(8.dp)
            ) {
                Text(
                    text = if (isEnglish)
                        "📖 INSTRUCTIONS: Sit comfortably. Follow the rhythm: Inhale for 4 seconds, hold for 4 seconds, exhale for 4 seconds. This activates the vagus nerve and calms your heartbeat instantly."
                    else
                        "📖 ANLEITUNG: Setze dich bequem hin. Folge dem Rhythmus: 4 Sekunden einatmen, 4 Sekunden anhalten, 4 Sekunden ausatmen. Dies aktiviert den Vagusnerv und senkt Stress sofort.",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.primary
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = phase,
                style = PipboyTypography.displayMedium,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "$secondsLeft",
                style = PipboyTypography.displayLarge,
                color = pipboyColors.secondary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            PipboyButton(
                text = if (isEnglish) "⏹️ STOP / HEAL LP" else "⏹️ ÜBUNG BEENDEN & LP HEILEN",
                onClick = { showRegenDialog = true },
                modifier = Modifier.fillMaxWidth(),
                isSecondary = true
            )
        }
    }

    if (showRegenDialog) {
        LpRegenerationDialog(
            toolName = "STIMPAK",
            isEnglish = isEnglish,
            onDismiss = onStop,
            onConfirmRegen = { lp ->
                onHealHp(lp)
                onStop()
            }
        )
    }
}

@Composable
fun GroundingToolCard(
    isEnglish: Boolean,
    onStop: () -> Unit,
    onHealHp: (Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var currentStepIndex by remember { mutableIntStateOf(0) }
    var showRegenDialog by remember { mutableStateOf(false) }

    val steps = if (isEnglish) listOf(
        "5 THINGS TO SEE: Look around and name 5 things in your environment.",
        "4 THINGS TO FEEL: Feel 4 things (e.g. your feet on the floor, your clothes).",
        "3 THINGS TO HEAR: Listen for 3 sounds nearby.",
        "2 THINGS TO SMELL: Notice 2 scents.",
        "1 THING TO TASTE: Notice 1 taste or take a deep breath."
    ) else listOf(
        "5 DINGE SEHEN: Schaue dich um und benenne 5 Dinge in deiner Umgebung.",
        "4 DINGE FÜHLEN: Spüre 4 Dinge (z.B. deine Füße am Boden, deine Kleidung).",
        "3 DINGE HÖREN: Lausche auf 3 Geräusche in deiner Nähe.",
        "2 DINGE RIECHEN: Nimm 2 Gerüche wahr.",
        "1 DING SCHMECKEN: Achte auf 1 Geschmack oder atme tief durch."
    )

    PipboyCard(
        title = if (isEnglish) "5-4-3-2-1 GROUNDING" else "5-4-3-2-1 ERDUNG",
        badgeText = if (isEnglish) "STEP ${currentStepIndex + 1}/5" else "SCHRITT ${currentStepIndex + 1}/5",
        borderColor = pipboyColors.secondary
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.dark)
                    .border(1.dp, pipboyColors.primary)
                    .padding(8.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = if (isEnglish) "🧠 WHAT IS 5-4-3-2-1 GROUNDING?" else "🧠 WAS BEDEUTET 5-4-3-2-1 ERDUNG?",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEnglish)
                            "When stressed or panicked, thoughts often race in circles. This technique gently pulls your brain back from anxiety into the 'here and now' by consciously engaging your 5 physical senses one by one. Take your time for each step!"
                        else
                            "Bei Stress oder Panik drehen sich die Gedanken oft im Kreis. Diese Methode holt dein Gehirn sanft aus den Sorgen zurück ins 'Hier und Jetzt', indem sie deine 5 Sinne nacheinander aktiviert. Nimm dir für jeden Schritt kurz Zeit!",
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = steps[currentStepIndex],
                style = PipboyTypography.titleMedium,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PipboyButton(
                    text = if (isEnglish) "BACK" else "ZURÜCK",
                    onClick = { if (currentStepIndex > 0) currentStepIndex-- },
                    enabled = currentStepIndex > 0,
                    isSecondary = true
                )
                PipboyButton(
                    text = if (currentStepIndex < steps.size - 1) (if (isEnglish) "NEXT STEP" else "NÄCHSTER SCHRITT") else (if (isEnglish) "CLOSE & HEAL LP" else "FERTIG & LP HEILEN"),
                    onClick = {
                        if (currentStepIndex < steps.size - 1) currentStepIndex++
                        else showRegenDialog = true
                    }
                )
            }
        }
    }

    if (showRegenDialog) {
        LpRegenerationDialog(
            toolName = "RADAWAY",
            isEnglish = isEnglish,
            onDismiss = onStop,
            onConfirmRegen = { lp ->
                onHealHp(lp)
                onStop()
            }
        )
    }
}

/**
 * Dialog letting the player choose how much LP to regenerate after completing Stimpak or RadAway.
 */
@Composable
fun LpRegenerationDialog(
    toolName: String,
    isEnglish: Boolean,
    onDismiss: () -> Unit,
    onConfirmRegen: (Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedLp by remember { mutableIntStateOf(20) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.90f)
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .imePadding()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DialogHeader(
                    title = "> $toolName - ${strings.lpHealingTitle}",
                    onClose = onDismiss,
                    isEnglish = isEnglish
                )

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (isEnglish)
                            "Great job completing the exercise! How many Life Points (LP) would you like to regenerate?"
                        else
                            "Großartig gemacht! Wie viele Lebenspunkte (LP) möchtest du dir jetzt gutschreiben?",
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf(10, 20, 30, 40, 50).forEach { lp ->
                            val isSelected = selectedLp == lp
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
                                    .border(1.dp, pipboyColors.primary)
                                    .clickable { selectedLp = lp }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "+$lp LP",
                                    style = PipboyTypography.labelSmall,
                                    color = if (isSelected) pipboyColors.background else pipboyColors.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    PipboyButton(
                        text = strings_cancel(isEnglish),
                        onClick = onDismiss,
                        isSecondary = true
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    PipboyButton(
                        text = if (isEnglish) "HEAL +$selectedLp LP" else "+$selectedLp LP HEILEN",
                        onClick = { onConfirmRegen(selectedLp) }
                    )
                }
            }
        }
    }
}

private fun strings_cancel(isEnglish: Boolean): String = if (isEnglish) "CANCEL" else "ABBRECHEN"

@Composable
fun AddSurvivalHabitDialog(
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onSave: (SurvivalHabit) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var lpRestorationText by remember { mutableStateOf("10") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.90f)
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .imePadding()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DialogHeader(
                    title = strings.newHabitTitle,
                    onClose = onDismiss,
                    isEnglish = strings.isEnglish
                )

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(strings.habitName, style = PipboyTypography.labelSmall) },
                        modifier = Modifier.fillMaxWidth(),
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
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = pipboyColors.primary,
                            unfocusedBorderColor = pipboyColors.dark,
                            focusedTextColor = pipboyColors.primary,
                            unfocusedTextColor = pipboyColors.primary
                        )
                    )

                    OutlinedTextField(
                        value = lpRestorationText,
                        onValueChange = { input -> lpRestorationText = input.filter { it.isDigit() } },
                        label = { Text(strings.lpRegenLabel, style = PipboyTypography.labelSmall) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = pipboyColors.primary,
                            unfocusedBorderColor = pipboyColors.dark,
                            focusedTextColor = pipboyColors.primary,
                            unfocusedTextColor = pipboyColors.primary
                        )
                    )
                }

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
                                val lp = lpRestorationText.toIntOrNull() ?: 10
                                onSave(SurvivalHabit(title = title.trim(), description = description.trim(), lpRestoration = lp))
                            }
                        },
                        enabled = title.isNotBlank()
                    )
                }
            }
        }
    }
}

@Composable
fun AddRewardDialog(
    strings: PipboyStrings,
    onDismiss: () -> Unit,
    onSave: (SelfCareReward) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var durationText by remember { mutableStateOf("15") }

    val durationMins = durationText.toIntOrNull() ?: 15
    val calculatedCost = (10 + durationMins).coerceIn(10, 300)

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.90f)
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .imePadding()
                .navigationBarsPadding()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DialogHeader(
                    title = strings.newRewardTitle,
                    onClose = onDismiss,
                    isEnglish = strings.isEnglish
                )

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text(strings.rewardName, style = PipboyTypography.labelSmall) },
                        modifier = Modifier.fillMaxWidth(),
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
                        label = { Text(strings.rewardDurationMin, style = PipboyTypography.labelSmall) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = pipboyColors.primary,
                            unfocusedBorderColor = pipboyColors.dark,
                            focusedTextColor = pipboyColors.primary,
                            unfocusedTextColor = pipboyColors.primary
                        )
                    )

                    // Informational Box showing automatic calculated cost based on duration
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(pipboyColors.dark)
                            .border(1.dp, pipboyColors.primary)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = if (strings.isEnglish)
                                "AUTOMATIC COST: $calculatedCost Caps ($durationMins Min)"
                            else
                                "AUTOMATISCHE KOSTEN: $calculatedCost KRONKORKEN ($durationMins Min)",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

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
                                onSave(SelfCareReward(title = title.trim(), description = description.trim(), durationMinutes = durationMins, costCaps = calculatedCost))
                            }
                        },
                        enabled = title.isNotBlank()
                    )
                }
            }
        }
    }
}
