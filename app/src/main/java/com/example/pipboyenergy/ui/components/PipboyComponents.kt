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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.style.TextAlign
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
        clamped >= 95 -> R.drawable.vb_100
        clamped >= 85 -> R.drawable.vb_90
        clamped >= 75 -> R.drawable.vb_80
        clamped >= 65 -> R.drawable.vb_70
        clamped >= 55 -> R.drawable.vb_60
        clamped >= 45 -> R.drawable.vb_50
        clamped >= 35 -> R.drawable.vb_40
        clamped >= 25 -> R.drawable.vb_30
        clamped >= 15 -> R.drawable.vb_20
        clamped >= 5 -> R.drawable.vb_10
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
 * Main Pip-Boy Top Status Bar with User Profile & Persistent LP Bar (AP removed, LVL centered)
 */
@Composable
fun PipboyTopHeader(
    userName: String = "Vault-Bewohner",
    vaultNumber: String = "Vault 101",
    currentHp: Int = 100,
    maxHp: Int = 100,
    level: Int,
    caps: Int,
    lowEnergyMode: Boolean,
    isEnglish: Boolean,
    onToggleLowEnergy: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(pipboyColors.surface)
            .border(1.5.dp, pipboyColors.primary)
            .padding(horizontal = 10.dp, vertical = 6.dp)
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

            // Low Energy Mode Toggle
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (lowEnergyMode) pipboyColors.warning.copy(alpha = 0.25f) else pipboyColors.dark)
                    .border(
                        width = 1.5.dp,
                        color = if (lowEnergyMode) pipboyColors.warning else pipboyColors.primary
                    )
                    .clickable { onToggleLowEnergy() }
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (lowEnergyMode) strings.lowEnergyOn else strings.lowEnergyOff,
                    style = PipboyTypography.labelSmall,
                    color = if (lowEnergyMode) pipboyColors.warning else pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Status Line: HP / LVL (Centered) / CAPS (AP removed)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "HP $currentHp/$maxHp",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "LVL $level",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.secondary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${strings.capsHeader}: $caps",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.alert,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Persistent LP Progress Bar in Header (Visible in every tab!)
        PipboyProgressBar(
            progress = currentHp.toFloat() / maxHp.toFloat(),
            barColor = if (currentHp <= 20) pipboyColors.warning else pipboyColors.primary
        )
    }
}

/**
 * Top Tab Bar (STAT / QUESTS / DATA / ITEMS / SETTINGS)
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
    onClick: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(if (isSelected) pipboyColors.primary else pipboyColors.surface)
            .border(1.5.dp, pipboyColors.primary)
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = PipboyTypography.labelSmall,
            color = if (isSelected) pipboyColors.background else pipboyColors.primary,
            fontWeight = FontWeight.Bold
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
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

/**
 * Terminal Card Frame (maxLines = 2 so titles never truncate!)
 */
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
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (title != null) {
                        Text(
                            text = "> $title",
                            style = PipboyTypography.titleMedium,
                            color = strokeColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f, fill = false),
                            maxLines = 2, // Never truncate titles!
                            overflow = TextOverflow.Visible
                        )
                    }
                    if (badgeText != null) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .border(1.dp, strokeColor)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = badgeText,
                                style = PipboyTypography.labelSmall,
                                color = strokeColor,
                                maxLines = 1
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
