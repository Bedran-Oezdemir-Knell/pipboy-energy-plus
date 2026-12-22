@file:OptIn(ExperimentalLayoutApi::class)
package com.example.pipboyenergy.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.R
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.PipboyTab
import com.example.pipboyenergy.data.model.VaultBoyStatus
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography
import kotlinx.coroutines.delay

/**
 * Returns the Vault Boy drawable resource ID corresponding to the given HP percentage (0-100%).
 */
fun getVaultBoyDrawableResource(hpPercentage: Int): Int {
    val clamped = hpPercentage.coerceIn(0, 100)
    return when {
        clamped >= 91 -> R.drawable.vb_100
        clamped >= 81 -> R.drawable.vb_90
        clamped >= 71 -> R.drawable.vb_80
        clamped >= 61 -> R.drawable.vb_70
        clamped >= 51 -> R.drawable.vb_60
        clamped >= 41 -> R.drawable.vb_50
        clamped >= 31 -> R.drawable.vb_40
        clamped >= 21 -> R.drawable.vb_30
        clamped >= 11 -> R.drawable.vb_20
        clamped >= 1  -> R.drawable.vb_10
        else -> R.drawable.vb_0
    }
}

/**
 * CRT Screen Container
 */
@Composable
fun ScanlineOverlay(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(pipboyColors.background)
    ) {
        content()
    }
}

/**
 * Vault-Tec Startup Boot Loading Screen with Progress Bar
 */
@Composable
fun VaultTecSplashScreen(
    isEnglish: Boolean,
    onLoadingFinished: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    var progress by remember { mutableFloatStateOf(0f) }
    var bootText by remember { mutableStateOf(if (isEnglish) "INITIALIZING PIP-BOY KERNEL..." else "INITIALISIERE PIP-BOY KERNEL...") }

    LaunchedEffect(Unit) {
        val startTime = System.currentTimeMillis()
        while (progress < 1f) {
            delay(40)
            progress = ((System.currentTimeMillis() - startTime).toFloat() / 1500f).coerceIn(0f, 1f)
            bootText = when {
                progress < 0.3f -> if (isEnglish) "LOADING MEMORY MODULES..." else "LADE SPEICHERMODULE..."
                progress < 0.6f -> if (isEnglish) "CALIBRATING BIO-MONITOR..." else "KALIBRIERE BIO-MONITOR..."
                progress < 0.9f -> if (isEnglish) "CONNECTING TO VAULT-TEC NET..." else "VERBINDE MIT VAULT-TEC NETZ..."
                else -> if (isEnglish) "SYSTEM READY. WELCOME RESIDENT." else "SYSTEM BEREIT. WILLKOMMEN BEWOHNER."
            }
        }
        delay(300)
        onLoadingFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(pipboyColors.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.startbild),
                contentDescription = "Vault-Tec Boot Logo",
                modifier = Modifier.size(180.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "> VAULT-TEC TERMINAL OS",
                style = PipboyTypography.titleMedium,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = bootText,
                style = PipboyTypography.labelSmall,
                color = pipboyColors.secondary
            )

            Spacer(modifier = Modifier.height(24.dp))

            PipboyProgressBar(
                progress = progress,
                barColor = pipboyColors.primary,
                label = if (isEnglish) "BOOT PROGRESS" else "START-FORTSCHRITT"
            )
        }
    }
}

/**
 * Main Pip-Boy Top Status Bar with User Profile and persistent HP/Caps status
 */
@Composable
fun PipboyTopHeader(
    userName: String = "Vault-Bewohner",
    vaultNumber: String = "Vault 101",
    currentHp: Int = 100,
    maxHp: Int = 100,
    level: Int,
    xp: Int,
    xpForNextLevel: Int = 100,
    xpProgress: Float = 0f,
    caps: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    onToggleLowEnergy: () -> Unit,
    onOpenSettings: () -> Unit,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)
    val safeTargetXp = xpForNextLevel.coerceAtLeast(1)
    val safeProgress = if (xpProgress != 0f) {
        xpProgress.coerceIn(0f, 1f)
    } else {
        (xp.coerceAtLeast(0) % safeTargetXp).toFloat() / safeTargetXp
    }
    val currentLevelXp = xp.coerceAtLeast(0) % safeTargetXp

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(pipboyColors.surface)
            .border(1.5.dp, pipboyColors.primary)
            .padding(horizontal = 10.dp, vertical = 6.dp)
            .tutorialTarget(
                step = 1,
                isActive = tutorialStep == 1,
                accentColor = pipboyColors.primary,
                targetId = "header-status-bar"
            )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f, fill = false)) {
                Text(
                    text = "PIP-BOY 3000",
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "$userName | $vaultNumber",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "${strings.capsHeader}: $caps",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.alert,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (lowEnergyMode) pipboyColors.primary.copy(alpha = 0.25f) else pipboyColors.dark)
                        .border(width = 1.5.dp, color = pipboyColors.primary)
                        .clickable { onToggleLowEnergy() }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (lowEnergyMode) strings.lowEnergyOn else strings.lowEnergyOff,
                        style = PipboyTypography.labelSmall,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier.tutorialTarget(
                        step = 9,
                        isActive = tutorialStep == 9,
                        accentColor = pipboyColors.primary,
                        targetId = "header-settings-gear"
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = strings.settingsGearDescription,
                        tint = pipboyColors.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        PipboyHeaderBarRow(
            label = if (isEnglish) "HP" else "LP",
            progress = if (maxHp > 0) {
                (currentHp.coerceAtLeast(0).toFloat() / maxHp.toFloat()).coerceIn(0f, 1f)
            } else 0f,
            valueText = "$currentHp/$maxHp",
            color = pipboyColors.primary
        )

        Spacer(modifier = Modifier.height(4.dp))

        PipboyHeaderBarRow(
            label = "LVL $level",
            progress = safeProgress,
            valueText = "$currentLevelXp/$safeTargetXp XP",
            color = pipboyColors.primary
        )
    }
}

@Composable
private fun PipboyHeaderBarRow(
    label: String,
    progress: Float,
    valueText: String,
    color: Color
) {
    val pipboyColors = LocalPipboyColors.current
    val safeProgress = progress.coerceIn(0f, 1f)

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label,
            style = PipboyTypography.labelSmall,
            color = color,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(58.dp),
            maxLines = 1,
            softWrap = false
        )

        Row(
            modifier = Modifier
                .weight(1f)
                .height(8.dp)
                .clip(RoundedCornerShape(2.dp))
                .border(1.dp, color)
                .background(pipboyColors.dark)
        ) {
            if (safeProgress > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(safeProgress)
                        .background(color)
                )
            }
            if (safeProgress < 1f) {
                Box(modifier = Modifier.weight(1f - safeProgress))
            }
        }

        Text(
            text = valueText,
            style = PipboyTypography.labelSmall,
            color = pipboyColors.secondary,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.width(88.dp),
            maxLines = 1,
            softWrap = false
        )
    }
}

/**
 * Top Tab Bar (STAT / FOKUS / QUESTS / DATA / ITEMS)
 */
@Composable
fun PipboyTabBar(
    selectedTab: PipboyTab,
    onTabSelected: (PipboyTab) -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        PipboyTab.entries.forEach { tab ->
            val isSelected = tab == selectedTab

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 1.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
                    .border(
                        width = 1.5.dp,
                        color = if (isSelected) pipboyColors.primary else pipboyColors.dark
                    )
                    .clickable { onTabSelected(tab) }
                    .padding(vertical = 6.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isSelected) "[ ${tab.label} ]" else tab.label,
                    style = PipboyTypography.labelSmall,
                    color = if (isSelected) pipboyColors.background else pipboyColors.primary,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Section Chip for Sub-Navigation Tabs
 */
@Composable
fun SectionChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pipboyColors = LocalPipboyColors.current

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
            .border(1.5.dp, pipboyColors.primary)
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = PipboyTypography.labelSmall,
            color = if (isSelected) pipboyColors.background else pipboyColors.primary,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Bracket Retro Button [ BUTTON TEXT ]
 */
@Composable
fun PipboyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isSecondary: Boolean = false,
    isWarning: Boolean = false
) {
    val pipboyColors = LocalPipboyColors.current
    val buttonColor = if (isSecondary) pipboyColors.secondary else pipboyColors.primary
    val displayColor = if (enabled) buttonColor else pipboyColors.dark

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (enabled) pipboyColors.surface else pipboyColors.background)
            .border(width = 1.5.dp, color = displayColor)
            .clickable(enabled = enabled) { onClick() }
            .padding(horizontal = 8.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "[ $text ]",
            style = PipboyTypography.labelLarge,
            color = displayColor,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            softWrap = true
        )
    }
}

/**
 * Terminal Card Frame
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PipboyCard(
    modifier: Modifier = Modifier,
    title: String? = null,
    badgeText: String? = null,
    borderColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strokeColor = borderColor ?: pipboyColors.primary

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(pipboyColors.surface)
            .border(1.5.dp, strokeColor)
            .padding(12.dp)
    ) {
        Column {
            if (title != null || badgeText != null) {
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (title != null) {
                        Text(
                            text = "> $title",
                            style = PipboyTypography.titleMedium,
                            color = strokeColor,
                            fontWeight = FontWeight.Bold,
                            overflow = TextOverflow.Visible
                        )
                    }
                    if (badgeText != null) {
                        Box(
                            modifier = Modifier
                                .border(1.dp, strokeColor)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = badgeText,
                                style = PipboyTypography.labelSmall,
                                color = strokeColor,
                                softWrap = true
                            )
                        }
                    }
                }
            }
            content()
        }
    }
}

/**
 * Segmented Retro Progress Bar (e.g. [██████░░░░] 60%)
 */
@Composable
fun PipboyProgressBar(
    progress: Float, // 0.0f to 1.0f
    modifier: Modifier = Modifier,
    barColor: Color? = null,
    label: String? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val activeColor = barColor ?: pipboyColors.primary
    val clampedProgress = progress.coerceIn(0f, 1f)

    Column(modifier = modifier.fillMaxWidth()) {
        if (label != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    style = PipboyTypography.labelSmall,
                    color = activeColor,
                    modifier = Modifier.weight(1f, fill = false),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${(clampedProgress * 100).toInt()}%",
                    style = PipboyTypography.labelSmall,
                    color = activeColor,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .background(pipboyColors.dark)
                .border(1.5.dp, activeColor)
                .padding(2.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                val totalBlocks = 10
                val activeBlocks = (clampedProgress * totalBlocks).toInt()
                for (i in 0 until totalBlocks) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .background(
                                if (i < activeBlocks) activeColor else Color.Transparent
                            )
                    )
                }
            }
        }
    }
}

/**
 * Vault-Boy Status Illustration using ColorMatrix mapping green body pixels to active primary color
 */
@Composable
fun VaultBoyStatusDisplay(
    hpPercentage: Int,
    status: VaultBoyStatus,
    isEnglish: Boolean = false,
    modifier: Modifier = Modifier
) {
    val pipboyColors = LocalPipboyColors.current
    val color = pipboyColors.primary

    val drawableRes = getVaultBoyDrawableResource(hpPercentage)

    val pr = pipboyColors.primary.red
    val pg = pipboyColors.primary.green
    val pb = pipboyColors.primary.blue

    val colorFilter = ColorFilter.colorMatrix(
        ColorMatrix(
            floatArrayOf(
                0f, pr, 0f, 0f, 0f,
                0f, pg, 0f, 0f, 0f,
                0f, pb, 0f, 0f, 0f,
                0f, 0f, 0f, 1f, 0f
            )
        )
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(pipboyColors.surface)
            .border(1.5.dp, color)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Vault-Boy LP Condition Drawable Image Container
        Box(
            modifier = Modifier
                .padding(vertical = 4.dp)
                .background(pipboyColors.dark)
                .border(1.dp, color, RoundedCornerShape(4.dp))
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = drawableRes),
                contentDescription = "Vault Boy LP Status $hpPercentage%",
                modifier = Modifier.size(180.dp),
                colorFilter = colorFilter
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "${status.getTitle(isEnglish)} ($hpPercentage% ${if (isEnglish) "HP" else "LP"})",
            style = PipboyTypography.titleMedium,
            color = color,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = status.getAdvice(isEnglish),
            style = PipboyTypography.bodySmall,
            color = pipboyColors.secondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun FilterChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
    textAlign: TextAlign = TextAlign.Center
) {
    val pipboyColors = LocalPipboyColors.current

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
            .border(1.dp, pipboyColors.primary)
            .clickable { onClick() }
            .padding(contentPadding),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = PipboyTypography.labelSmall,
            color = if (isSelected) pipboyColors.background else pipboyColors.primary,
            fontWeight = FontWeight.Bold,
            textAlign = textAlign
        )
    }
}

@Composable
fun DialogHeader(
    title: String,
    onClose: () -> Unit,
    isEnglish: Boolean = false
) {
    val pipboyColors = LocalPipboyColors.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = PipboyTypography.titleMedium,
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
}
