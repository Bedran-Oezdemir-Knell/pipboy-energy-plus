package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.VaultBoyStatusDisplay
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

@Composable
fun StatScreen(
    currentHp: Int,
    maxHp: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    onToggleLowEnergy: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    val hpPercentage = if (maxHp > 0) ((currentHp.toFloat() / maxHp.toFloat()) * 100).toInt() else 100
    val vaultStatus = VaultBoyStatus.fromHp(currentHp)
    val scrollState = rememberScrollState()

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

        // Health Points Information Card
        PipboyCard(title = strings.lifePointsTitle, badgeText = strings.bodyCondition) {
            Text(
                text = strings.lifePointsDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
        }

        // Low Energy Mode Banner
        PipboyCard(
            title = strings.lowEnergyTitle,
            badgeText = if (lowEnergyMode) "AKTIV" else "INAKTIV",
            borderColor = if (lowEnergyMode) pipboyColors.warning else pipboyColors.dark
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
