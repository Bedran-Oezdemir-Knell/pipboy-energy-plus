package com.example.pipboyenergy.ui.components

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import kotlin.random.Random
import kotlin.math.ceil

private data class TerminalToken(
    val text: String,
    val isWord: Boolean
)

private data class DualColumnRow(
    val leftAddress: String,
    val leftTokens: List<TerminalToken>,
    val rightAddress: String,
    val rightTokens: List<TerminalToken>
)

private fun maskWordWithPercent(word: String, percent: Double = 0.20): String {
    val revealCount = ceil(word.length * percent).toInt().coerceAtLeast(1).coerceAtMost(word.length)
    val revealedPositions = word.indices.shuffled().take(revealCount).toSet()
    return word.mapIndexed { index, character ->
        if (index in revealedPositions) character else '_'
    }.joinToString(" ")
}

/**
 * 1:1 Authentic Fallout 4 Terminal Hacking Interface
 * Features 2-column memory grid, hex addresses, monospace symbol strings, subtle hint prompt, and blinking cursor!
 */
@Composable
@OptIn(ExperimentalLayoutApi::class)
fun TerminalHackingDialog(
    isEnglish: Boolean,
    isTestMode: Boolean = false,
    availableCaps: Int = 0,
    onSpendCaps: (Int) -> Boolean = { false },
    onSolveMinigame: () -> Unit,
    onClose: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)

    val sequences = if (isEnglish) {
        listOf(
            listOf("TURN", "OFF", "ALARM"),
            listOf("STOP", "SIREN", "NOW"),
            listOf("HALT", "ALARM", "SYSTEM"),
            listOf("CUT", "SIGNAL", "LINE"),
            listOf("BREAK", "POWER", "CIRCUIT"),
            listOf("ENABLE", "QUIET", "MODULE")
        )
    } else {
        listOf(
            listOf("TON", "AUS", "SCHALTEN"),
            listOf("SIRENE", "SOFORT", "BEENDEN"),
            listOf("ALARM", "SYSTEM", "STOPPEN"),
            listOf("SIGNAL", "LEITUNG", "TRENNEN"),
            listOf("STROM", "KREIS", "UNTERBRECHEN"),
            listOf("MODUL", "RUHE", "AKTIVIEREN")
        )
    }
    val requiredSequence = remember(isEnglish) { sequences.random() }
    val maskedHints = remember(requiredSequence) {
        requiredSequence.map { maskWordWithPercent(it) }
    }

    val selectedWords = remember { mutableStateListOf<String>() }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var isBlinkingCursorVisible by remember { mutableStateOf(true) }
    var shuffleSeed by remember { mutableIntStateOf(1) } // Dynamic randomizer seed
    val activeModifiers = remember { mutableStateListOf<String>() }
    val paidModifiers = remember { mutableStateListOf<String>() }
    var remainingSeconds by remember { mutableIntStateOf(90) }
    var wrongAttempts by remember { mutableIntStateOf(0) }

    // Blinking cursor loop
    LaunchedEffect(Unit) {
        while (true) {
            delay(500)
            isBlinkingCursorVisible = !isBlinkingCursorVisible
        }
    }

    LaunchedEffect(activeModifiers.toSet()) {
        while (remainingSeconds > 0) {
            delay(if (activeModifiers.contains(strings.hackingTimeSlow)) 2000 else 1000)
            remainingSeconds--
        }
    }

    // Dynamic Randomizer: Generates fresh random 2-column memory grid every time shuffleSeed changes!
    val dualRows = remember(isEnglish, shuffleSeed, activeModifiers.contains(strings.hackingScanShield)) {
        val decoys = if (isEnglish) {
            listOf("ROBCO", "VAULT", "SYSTEM", "RADIO", "SECURITY", "KILOBYTE", "ATOMIC", "OVERRIDE", "STIMPAK", "NETWORK", "TERMINAL", "PIPELINE", "PROTOCOL", "FIREWALL")
        } else {
            listOf("ROBCO", "VAULT", "SYSTEM", "RADIO", "SICHERHEIT", "KILOBYTE", "ATOM", "OVERRIDE", "STIMPAK", "NETZWERK", "TERMINAL", "DATEN", "PROTOKOLL", "SCHUTZWALL")
        }

        // Combine targets and decoys, then spread them evenly across both columns.
        val cleanDecoys = decoys.filterNot { it in requiredSequence }
        val decoyPool = cleanDecoys
            .shuffled()
            .flatMap { decoy -> listOf(decoy, decoy) }
            .take(21)
        val allWordsPool = (requiredSequence + decoyPool).shuffled().toMutableList()

        val distributedPool = mutableListOf<String>()
        val targetsAndDecoys = allWordsPool.toMutableList()
        for (index in 0 until 24) {
            val candidate = targetsAndDecoys
                .withIndex()
                .firstOrNull { (_, word) ->
                    val leftOrRightPrevious = distributedPool.getOrNull(index - 2)
                    val previousRowColumn = distributedPool.getOrNull(index - 1)
                    word != previousRowColumn && word != leftOrRightPrevious
                }
                ?.value
                ?: targetsAndDecoys.firstOrNull()
            if (candidate != null) {
                targetsAndDecoys.remove(candidate)
                distributedPool.add(candidate)
            }
        }

        val randomBaseHex = Random.nextInt(0x5000, 0x9000)
        val symbolChars = "!@#$%^&*()_+-=[]{}|;:'\",.<>?/"

        fun randomNoise(length: Int): String {
            if (activeModifiers.contains(strings.hackingScanShield)) return ""
            return (1..length).map { symbolChars[Random.nextInt(symbolChars.length)] }.joinToString("")
        }

        (0..11).map { rowIndex ->
            val leftHex = "0x" + (randomBaseHex + rowIndex * 12).toString(16).uppercase()
            val rightHex = "0x" + (randomBaseHex + 0x0100 + rowIndex * 12).toString(16).uppercase()

            val leftWord = distributedPool.getOrNull(rowIndex * 2) ?: "VAULT"
            val rightWord = distributedPool.getOrNull(rowIndex * 2 + 1) ?: "ROBCO"

            val leftTokens = listOf(
                TerminalToken(randomNoise(3), false),
                TerminalToken(leftWord, true),
                TerminalToken(randomNoise(3), false)
            )

            val rightTokens = listOf(
                TerminalToken(randomNoise(3), false),
                TerminalToken(rightWord, true),
                TerminalToken(randomNoise(3), false)
            )

            DualColumnRow(
                leftAddress = leftHex,
                leftTokens = leftTokens,
                rightAddress = rightHex,
                rightTokens = rightTokens
            )
        }
    }

    fun handleTokenClick(tokenText: String) {
        val expected = requiredSequence.getOrNull(selectedWords.size)
        if (tokenText == expected) {
            selectedWords.add(tokenText)
            statusMessage = if (isEnglish) "> CODE ACCEPTED." else "> CODE AKZEPTIERT."
            if (selectedWords.size == requiredSequence.size) {
                statusMessage = if (isEnglish) "> ACCESS GRANTED! ALARM STOPPED." else "> ZUGRIFF GEWÄHRT! ALARM STOPP."
                onSolveMinigame()
            }
        } else {
            wrongAttempts++
            val maxWrongAttempts = if (activeModifiers.contains(strings.hackingTimeSlow)) 5 else 3
            statusMessage = if (wrongAttempts <= maxWrongAttempts) {
                if (isEnglish)
                    "> ACCESS DENIED! WRONG WORD. $wrongAttempts/$maxWrongAttempts."
                else
                    "> ZUGRIFF VERWEIGERT! FALSCHES WORT. $wrongAttempts/$maxWrongAttempts."
            } else {
                wrongAttempts = 0
                if (isEnglish) "> TOO MANY ERRORS! CODE RESET." else "> ZU VIELE FEHLER! CODE ZURÜCKGESETZT."
            }
            selectedWords.clear()
            shuffleSeed++
        }
    }

    Dialog(
        onDismissRequest = { },
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false, usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .background(pipboyColors.background)
                .border(3.dp, pipboyColors.primary)
                .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 8.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Header Line 1: Systems Name with Close Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ROBCO INDUSTRIES (TM) TERMLINK",
                        style = PipboyTypography.titleMedium.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = onClose,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = if (isEnglish) "Close" else "Schließen",
                            tint = pipboyColors.primary
                        )
                    }
                }

                // Header Line 2: Password Required (Full German/English translation)
                Text(
                    text = if (isEnglish) "Password Required" else "Passwort Erforderlich",
                    style = PipboyTypography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Subtle Hint Prompt (No longer gives away the exact words!)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .padding(8.dp)
                ) {
                    Column {
                        Text(
                            text = strings.hackingHowTo,
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.secondary,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (isEnglish)
                                "TARGET SEQUENCE: ${maskedHints.joinToString("  /  ")}"
                            else
                                "ZIEL-FOLGE: ${maskedHints.joinToString("  /  ")}",
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = if (isEnglish) "ENTERED CODE:" else "EINGEGEBENER CODE:",
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.primary
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            (0..2).forEach { index ->
                                val word = selectedWords.getOrNull(index)
                                Box(
                                    modifier = Modifier
                                        .background(if (word != null) pipboyColors.primary else pipboyColors.surface)
                                        .border(1.dp, pipboyColors.primary)
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = word ?: "_ _ _",
                                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                                        color = if (word != null) pipboyColors.background else pipboyColors.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isEnglish) "TRIES / TIMER" else "VERSUCHSZEIT",
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$remainingSeconds s",
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEnglish) "REWARD: 10 CAPS" else "BELOHNUNG: 10 KRONKORKEN",
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    maxItemsInEachRow = 3,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val hackModifiers = listOf(
                        strings.hackingTimeSlow to strings.hackingTimeSlowLegend,
                        strings.hackingScanShield to strings.hackingScanShieldLegend,
                        strings.hackingAutoHelp to strings.hackingAutoHelpLegend
                    )
                    hackModifiers.forEach { (modifierName, _) ->
                        val active = activeModifiers.contains(modifierName)
                        val alreadyPaid = paidModifiers.contains(modifierName)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(3.dp))
                                .background(if (active) pipboyColors.primary else pipboyColors.surface)
                                .border(1.dp, pipboyColors.primary)
                                .clickable {
                                    if (active) {
                                        activeModifiers.remove(modifierName)
                                        statusMessage = if (isEnglish) {
                                            "> $modifierName: DEACTIVATED."
                                        } else {
                                            "> $modifierName: DEAKTIVIERT."
                                        }
                                    } else if (!isTestMode && !alreadyPaid && availableCaps < 5) {
                                        statusMessage = if (isEnglish)
                                            "> NOT ENOUGH CAPS (5 REQUIRED)."
                                        else
                                            "> NICHT GENUG KRONKORKEN (5 BENÖTIGT)."
                                    } else {
                                        if (!isTestMode && !alreadyPaid) {
                                            if (!onSpendCaps(5)) {
                                                statusMessage = if (isEnglish)
                                                    "> NOT ENOUGH CAPS (5 REQUIRED)."
                                                else
                                                    "> NICHT GENUG KRONKORKEN (5 BENÖTIGT)."
                                                return@clickable
                                            }
                                            paidModifiers.add(modifierName)
                                        }
                                        activeModifiers.add(modifierName)
                                        statusMessage = if (isEnglish) {
                                            "> $modifierName: ACTIVE${if (isTestMode) " (FREE TEST)" else ""}."
                                        } else {
                                            "> $modifierName: AKTIV${if (isTestMode) " (GRATIS TEST)" else ""}."
                                        }
                                    }
                                }
                                .padding(horizontal = 8.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "$modifierName\n${if (active) (if (isEnglish) "ACTIVE" else "AKTIV") else if (isTestMode) (if (isEnglish) "FREE TEST" else "GRATIS TEST") else if (alreadyPaid) (if (isEnglish) "5 CAPS PAID" else "5 KRONKORKEN") else (if (isEnglish) "5 CAPS" else "5 KRONKORKEN")}",
                                style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                                color = if (active) pipboyColors.background else pipboyColors.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.surface)
                        .border(1.dp, pipboyColors.dark)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    if (isTestMode) {
                        Text(
                            text = if (isEnglish)
                                "TEST MODE: Free – in normal play each assist costs 5 Caps."
                            else
                                "TESTMODUS: Gratis – im normalen Spiel kostet jede Hilfe 5 Kronkorken.",
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.warning,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = strings.hackingLegendTitle,
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isTestMode) strings.hackingTestFree else strings.hackingCost,
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = if (isTestMode) pipboyColors.warning else pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    val legends = listOf(
                        "${strings.hackingTimeSlow}: ${strings.hackingTimeSlowLegend}",
                        "${strings.hackingScanShield}: ${strings.hackingScanShieldLegend}",
                        "${strings.hackingAutoHelp}: ${strings.hackingAutoHelpLegend}"
                    )
                    legends.forEach { legend ->
                        Text(
                            text = "• $legend",
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.secondary
                        )
                    }
                }

                // Status Message Feedback
                if (statusMessage != null) {
                    Text(
                        text = statusMessage!!,
                        style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                        color = pipboyColors.warning,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // 2-Column Fallout Monospace Memory Grid (Left & Right Hex Stream)
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(pipboyColors.dark.copy(alpha = 0.6f))
                        .border(1.dp, pipboyColors.dark)
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(dualRows) { row ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Left Memory Column
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${row.leftAddress} ",
                                    style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                    color = pipboyColors.primary
                                )

                                row.leftTokens.forEach { token ->
                                    if (token.isWord) {
                                        Box(
                                            modifier = Modifier
                                                .background(pipboyColors.surface)
                                                .border(
                                                    2.dp,
                                                    if (activeModifiers.contains(strings.hackingAutoHelp) &&
                                                        token.text == requiredSequence.getOrNull(selectedWords.size)
                                                    ) pipboyColors.warning else pipboyColors.primary
                                                )
                                                .clickable { handleTokenClick(token.text) }
                                                .padding(horizontal = 2.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = token.text,
                                                style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                                color = pipboyColors.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = token.text,
                                            style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                            color = pipboyColors.primary
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            // Right Memory Column
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${row.rightAddress} ",
                                    style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                    color = pipboyColors.primary
                                )

                                row.rightTokens.forEach { token ->
                                    if (token.isWord) {
                                        Box(
                                            modifier = Modifier
                                                .background(pipboyColors.surface)
                                                .border(
                                                    2.dp,
                                                    if (activeModifiers.contains(strings.hackingAutoHelp) &&
                                                        token.text == requiredSequence.getOrNull(selectedWords.size)
                                                    ) pipboyColors.warning else pipboyColors.primary
                                                )
                                                .clickable { handleTokenClick(token.text) }
                                                .padding(horizontal = 2.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = token.text,
                                                style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                                color = pipboyColors.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = token.text,
                                            style = PipboyTypography.bodySmall.copy(fontFamily = FontFamily.Monospace),
                                            color = pipboyColors.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Cursor + guaranteed escape action
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "> ",
                            style = PipboyTypography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        if (isBlinkingCursorVisible) {
                            Text(
                                text = "█",
                                style = PipboyTypography.bodyMedium.copy(fontFamily = FontFamily.Monospace),
                                color = pipboyColors.primary
                            )
                        }
                    }

                    PipboyButton(
                        text = strings.hackingCancel,
                        onClick = {
                            selectedWords.clear()
                            activeModifiers.clear()
                            statusMessage = null
                            onClose()
                        },
                        isSecondary = true,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
