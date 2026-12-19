package com.example.pipboyenergy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

/**
 * Daily LP Check-in Dialog presented every new day on first login.
 * Allows the user to decide their starting LP (10%-100%) based on how they feel!
 */
@Composable
fun DailyLpCheckinDialog(
    isEnglish: Boolean,
    onConfirmLp: (Int) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    var selectedHpFloat by remember { mutableFloatStateOf(70f) }
    val selectedHp = selectedHpFloat.toInt().coerceIn(10, 100)
    val status = VaultBoyStatus.fromHp(selectedHp)

    Dialog(onDismissRequest = { }) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = if (isEnglish) "> VAULT-TEC DAILY BIO-CALIBRATION" else "> VAULT-TEC TAGES-KALIBRIERUNG",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isEnglish) "HOW MUCH LP DO YOU HAVE TODAY?" else "WIE VIEL LP HAST DU HEUTE ZUR VERFÜGUNG?",
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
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
                        text = if (isEnglish)
                            "Listen to your body. It is completely okay to start today at 30% or 60% LP. Your Pip-Boy will adapt to protect your energy."
                        else
                            "Höre auf deinen Körper. Es ist völlig in Ordnung, heute mit 30% oder 60% LP zu starten. Dein Pip-Boy schützt deine Reserven.",
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Vault Boy Live Status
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
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(2.dp))
                            .background(if (selectedHp == 20) pipboyColors.primary else pipboyColors.surface)
                            .border(1.dp, pipboyColors.primary)
                            .clickable { selectedHpFloat = 20f }
                            .padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "20%",
                            style = PipboyTypography.labelSmall,
                            color = if (selectedHp == 20) pipboyColors.background else pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(2.dp))
                            .background(if (selectedHp == 50) pipboyColors.primary else pipboyColors.surface)
                            .border(1.dp, pipboyColors.primary)
                            .clickable { selectedHpFloat = 50f }
                            .padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "50%",
                            style = PipboyTypography.labelSmall,
                            color = if (selectedHp == 50) pipboyColors.background else pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(2.dp))
                            .background(if (selectedHp == 75) pipboyColors.primary else pipboyColors.surface)
                            .border(1.dp, pipboyColors.primary)
                            .clickable { selectedHpFloat = 75f }
                            .padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "75%",
                            style = PipboyTypography.labelSmall,
                            color = if (selectedHp == 75) pipboyColors.background else pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(2.dp))
                            .background(if (selectedHp == 100) pipboyColors.primary else pipboyColors.surface)
                            .border(1.dp, pipboyColors.primary)
                            .clickable { selectedHpFloat = 100f }
                            .padding(vertical = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "100%",
                            style = PipboyTypography.labelSmall,
                            color = if (selectedHp == 100) pipboyColors.background else pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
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

                PipboyButton(
                    text = if (isEnglish) "⚡ START TODAY WITH $selectedHp LP" else "⚡ HEUTE MIT $selectedHp LP STARTEN",
                    onClick = { onConfirmLp(selectedHp) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
