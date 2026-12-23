package com.example.pipboyenergy.ui.components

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

/**
 * Daily LP / Energy Check-in Dialog presented every new day on app start / Tageswechsel.
 * Allows the user to decide their starting LP (10%-100%) based on how they feel!
 */
@Composable
fun DailyLpCheckinDialog(
    isEnglish: Boolean,
    onConfirmLp: (Int) -> Unit,
    onDismiss: () -> Unit = {}
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedHpFloat by remember { mutableFloatStateOf(70f) }
    val selectedHp = selectedHpFloat.toInt().coerceIn(10, 100)
    val status = VaultBoyStatus.fromHp(selectedHp)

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
                    title = strings.howMuchEnergyTitle,
                    onClose = onDismiss,
                    isEnglish = isEnglish
                )

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = strings.dailyCalibration,
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(pipboyColors.dark)
                            .border(1.dp, pipboyColors.primary)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = strings.energyCheckinDesc,
                            style = PipboyTypography.bodyMedium,
                            color = pipboyColors.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    VaultBoyStatusDisplay(
                        hpPercentage = selectedHp,
                        status = status,
                        isEnglish = isEnglish
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Quick Presets
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf(25, 50, 75, 100).forEach { presetHp ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(2.dp))
                                    .background(if (selectedHp == presetHp) pipboyColors.primary else pipboyColors.surface)
                                    .border(1.dp, pipboyColors.primary)
                                    .clickable { selectedHpFloat = presetHp.toFloat() }
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "$presetHp%",
                                    style = PipboyTypography.labelSmall,
                                    color = if (selectedHp == presetHp) pipboyColors.background else pipboyColors.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Interactive Slider
                    Slider(
                        value = selectedHpFloat,
                        onValueChange = { selectedHpFloat = it },
                        valueRange = 10f..100f,
                        colors = SliderDefaults.colors(
                            thumbColor = pipboyColors.primary,
                            activeTrackColor = pipboyColors.primary,
                            inactiveTrackColor = pipboyColors.dark
                        )
                    )
                }

                PipboyButton(
                    text = strings.startWithLp(selectedHp),
                    onClick = { onConfirmLp(selectedHp) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
