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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay
import kotlin.random.Random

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

/**
 * 1:1 Authentic Fallout 4 Terminal Hacking Interface
 * Features 2-column memory grid, hex addresses, monospace symbol strings, subtle hint prompt, and blinking cursor!
 */
@Composable
fun TerminalHackingDialog(
    isEnglish: Boolean,
    onSolveMinigame: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    val requiredSequence = remember(isEnglish) {
        if (isEnglish) listOf("TURN", "OFF", "ALARM") else listOf("TON", "AUS", "SCHALTEN")
    }

    val selectedWords = remember { mutableStateListOf<String>() }
    var statusMessage by remember { mutableStateOf<String?>(null) }
    var isBlinkingCursorVisible by remember { mutableStateOf(true) }
    var shuffleSeed by remember { mutableIntStateOf(1) } // Dynamic randomizer seed

    // Blinking cursor loop
    LaunchedEffect(Unit) {
        while (true) {
            delay(500)
            isBlinkingCursorVisible = !isBlinkingCursorVisible
        }
    }

    // Dynamic Randomizer: Generates fresh random 2-column memory grid every time shuffleSeed changes!
    val dualRows = remember(isEnglish, shuffleSeed) {
        val decoys = if (isEnglish) {
            listOf("ROBCO", "VAULT", "SYSTEM", "RADIO", "SECURITY", "KILOBYTE", "ATOMIC", "OVERRIDE", "STIMPAK", "NETWORK", "TERMINAL", "PIPELINE", "PROTOCOL", "FIREWALL")
        } else {
            listOf("ROBCO", "VAULT", "SYSTEM", "RADIO", "SICHERHEIT", "KILOBYTE", "ATOM", "OVERRIDE", "STIMPAK", "NETZWERK", "TERMINAL", "DATEN", "PROTOKOLL", "SCHUTZWALL")
        }

        // Combine required target words with decoys and SHUFFLE DYNAMICALLY!
        val allWordsPool = (requiredSequence + decoys.shuffled().take(21)).shuffled()

        val randomBaseHex = Random.nextInt(0x5000, 0x9000)
        val symbolChars = "!@#$%^&*()_+-=[]{}|;:'\",.<>?/"

        fun randomNoise(length: Int): String {
            return (1..length).map { symbolChars[Random.nextInt(symbolChars.length)] }.joinToString("")
        }

        (0..11).map { rowIndex ->
            val leftHex = "0x" + (randomBaseHex + rowIndex * 12).toString(16).uppercase()
            val rightHex = "0x" + (randomBaseHex + 0x0100 + rowIndex * 12).toString(16).uppercase()

            val leftWord = allWordsPool.getOrNull(rowIndex * 2) ?: "VAULT"
            val rightWord = allWordsPool.getOrNull(rowIndex * 2 + 1) ?: "ROBCO"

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

    Dialog(
        onDismissRequest = { },
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false, usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(pipboyColors.background)
                .border(3.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Header Line 1: Systems Name
                Text(
                    text = "ROBCO INDUSTRIES (TM) TERMLINK",
                    style = PipboyTypography.titleMedium.copy(fontFamily = FontFamily.Monospace),
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )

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
                            text = if (isEnglish)
                                "💡 HINT: To silence the siren, align acoustics, deactivation, and stop command in sequence!"
                            else
                                "💡 HINWEIS: Bringe Ton-Deaktivierung & Stopp-Befehl in die richtige Folge!",
                            style = PipboyTypography.labelSmall.copy(fontFamily = FontFamily.Monospace),
                            color = pipboyColors.secondary,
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
                                                .border(1.dp, pipboyColors.primary)
                                                .clickable {
                                                    val expected = requiredSequence.getOrNull(selectedWords.size)
                                                    if (token.text == expected) {
                                                        selectedWords.add(token.text)
                                                        statusMessage = if (isEnglish) "> CODE ACCEPTED." else "> CODE AKZEPTIERT."
                                                        if (selectedWords.size == requiredSequence.size) {
                                                            statusMessage = if (isEnglish) "> ACCESS GRANTED! ALARM STOPPED." else "> ZUGRIFF GEWÄHRT! ALARM STOPP."
                                                            onSolveMinigame()
                                                        }
                                                    } else {
                                                        statusMessage = if (isEnglish)
                                                            "> ACCESS DENIED! INCORRECT CODE - SHUFFLING..."
                                                        else
                                                            "> ZUGRIFF VERWEIGERT! CODE FEHLER - NEU MISCHEN..."
                                                        selectedWords.clear()
                                                        shuffleSeed++ // Reshuffle grid on error!
                                                    }
                                                }
                                                .padding(horizontal = 2.dp)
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
                                                .border(1.dp, pipboyColors.primary)
                                                .clickable {
                                                    val expected = requiredSequence.getOrNull(selectedWords.size)
                                                    if (token.text == expected) {
                                                        selectedWords.add(token.text)
                                                        statusMessage = if (isEnglish) "> CODE ACCEPTED." else "> CODE AKZEPTIERT."
                                                        if (selectedWords.size == requiredSequence.size) {
                                                            statusMessage = if (isEnglish) "> ACCESS GRANTED! ALARM STOPPED." else "> ZUGRIFF GEWÄHRT! ALARM STOPP."
                                                            onSolveMinigame()
                                                        }
                                                    } else {
                                                        statusMessage = if (isEnglish)
                                                            "> ACCESS DENIED! INCORRECT CODE - SHUFFLING..."
                                                        else
                                                            "> ZUGRIFF VERWEIGERT! CODE FEHLER - NEU MISCHEN..."
                                                        selectedWords.clear()
                                                        shuffleSeed++ // Reshuffle grid on error!
                                                    }
                                                }
                                                .padding(horizontal = 2.dp)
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

                // Solid Blinking Cursor Block line at bottom (> █)
                Row(verticalAlignment = Alignment.CenterVertically) {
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
            }
        }
    }
}
