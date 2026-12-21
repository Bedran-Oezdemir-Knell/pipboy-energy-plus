package com.example.pipboyenergy.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.VaultBoyStatusDisplay
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StatScreen(
    currentHp: Int,
    maxHp: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    onToggleLowEnergy: () -> Unit,
    tutorialStep: Int? = null
) {
    val colors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    val hpPercentage = if (maxHp > 0) ((currentHp.toFloat() / maxHp) * 100).toInt() else 100
    val lowEnergyRequester = remember { BringIntoViewRequester() }

    LaunchedEffect(tutorialStep) {
        if (tutorialStep == 2) lowEnergyRequester.bringIntoView()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        VaultBoyStatusDisplay(
            hpPercentage = hpPercentage,
            status = VaultBoyStatus.fromHp(currentHp),
            isEnglish = isEnglish
        )

        PipboyCard(
            modifier = Modifier
                .bringIntoViewRequester(lowEnergyRequester)
                .tutorialTarget(
                    step = 2,
                    isActive = tutorialStep == 2,
                    accentColor = colors.primary,
                    targetId = "stat-health-low-energy"
                ),
            title = strings.lifePointsTitle,
            badgeText = strings.bodyCondition,
            borderColor = colors.primary
        ) {
            Text(
                text = strings.lifePointsDesc,
                style = PipboyTypography.bodyMedium,
                color = colors.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.lowEnergyTitle,
                    style = PipboyTypography.labelSmall,
                    color = colors.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEnglish) {
                        if (lowEnergyMode) "ACTIVE" else "INACTIVE"
                    } else {
                        if (lowEnergyMode) "AKTIV" else "INAKTIV"
                    },
                    style = PipboyTypography.labelSmall,
                    color = colors.secondary
                )
            }
            Text(
                text = strings.lowEnergyDesc,
                style = PipboyTypography.bodyMedium,
                color = colors.primary
            )

            Spacer(modifier = Modifier.height(8.dp))
            PipboyButton(
                text = if (lowEnergyMode) strings.deactivateProtection else strings.activateProtection,
                onClick = onToggleLowEnergy,
                modifier = Modifier.fillMaxWidth(),
                isWarning = lowEnergyMode
            )
        }

        PipboyCard(title = strings.vaultImpulseTitle) {
            Text(
                text = strings.vaultImpulseText,
                style = PipboyTypography.bodyMedium,
                color = colors.secondary
            )
        }
    }
}
