package com.example.pipboyenergy.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import com.example.pipboyenergy.ui.theme.AppFont
import com.example.pipboyenergy.ui.theme.AppFontScale
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.components.DialogHeader
import com.example.pipboyenergy.ui.components.FilterChip
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.theme.PipboyTypography
import java.util.Locale

@Composable
private fun SettingsSectionHeader(title: String, color: Color) {
    Text(
        text = "> $title",
        style = PipboyTypography.titleSmall,
        color = color,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 2.dp)
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    currentThemeStyle: PipboyThemeStyle,
    currentAppFont: AppFont,
    currentAppFontScale: AppFontScale,
    isEnglish: Boolean,
    selectedCountry: String,
    customR: Int,
    customG: Int,
    customB: Int,
    userName: String,
    vaultNumber: String,
    logLockEnabled: Boolean,
    onToggleLanguage: () -> Unit,
    onToggleLogLock: () -> Unit,
    onUpdateCountry: (String) -> Unit,
    onSaveRgbTheme: (Int, Int, Int) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onExportBackup: () -> String,
    onImportBackup: (String) -> Boolean,
    onLogout: () -> Unit,
    onClearData: () -> Unit,
    onStartTutorial: () -> Unit,
    onTestMinigame: () -> Unit,
    onSelectAppFont: (AppFont) -> Unit,
    onSelectAppFontScale: (AppFontScale) -> Unit,
    onReopenDailyCheckin: () -> Unit = {},
    onClose: () -> Unit,
    tutorialStep: Int? = null
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish, selectedCountry)
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    var importJsonData by remember { mutableStateOf<String?>(null) }
    var importStats by remember { mutableStateOf<Triple<Int, Int, Int>?>(null) }
    var showImportConfirmDialog by remember { mutableStateOf(false) }
    var showInvalidJsonDialog by remember { mutableStateOf(false) }
    var showClearDataConfirmDialog by remember { mutableStateOf(false) }

    val jsonFileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            try {
                val inputStream = context.contentResolver.openInputStream(uri)
                val jsonStr = inputStream?.bufferedReader().use { it?.readText() }
                if (!jsonStr.isNullOrBlank()) {
                    val root = org.json.JSONObject(jsonStr)
                    val qCount = org.json.JSONArray(root.optString("quests", "[]")).length()
                    val mCount = org.json.JSONArray(root.optString("mood_logs", "[]")).length()
                    val jCount = org.json.JSONArray(root.optString("journal", "[]")).length()
                    importJsonData = jsonStr
                    importStats = Triple(qCount, mCount, jCount)
                    showImportConfirmDialog = true
                } else {
                    showInvalidJsonDialog = true
                }
            } catch (e: Exception) {
                showInvalidJsonDialog = true
            }
        }
    }

    var exportResultMessage by remember { mutableStateOf<String?>(null) }

    var rSlider by remember { mutableFloatStateOf(customR.toFloat()) }
    var gSlider by remember { mutableFloatStateOf(customG.toFloat()) }
    var bSlider by remember { mutableFloatStateOf(customB.toFloat()) }

    var nameInput by remember { mutableStateOf(userName) }
    var vaultInput by remember { mutableStateOf(vaultNumber) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .statusBarsPadding()
            .padding(horizontal = 12.dp)
            .navigationBarsPadding()
            .padding(top = 8.dp, bottom = 24.dp)
            .tutorialTarget(
                step = 9,
                isActive = tutorialStep == 9,
                accentColor = pipboyColors.primary,
                targetId = "settings-overlay"
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top Row with Close (X) Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.semantics {
                    contentDescription = if (isEnglish) "Close settings" else "Einstellungen schließen"
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = if (isEnglish) "Close settings" else "Einstellungen schließen",
                    tint = pipboyColors.primary
                )
            }
        }

        // Language Toggle Button (Deutsch / English)
        PipboyButton(
            text = strings.languageToggle,
            onClick = onToggleLanguage,
            modifier = Modifier.fillMaxWidth()
        )

        SettingsSectionHeader(
            title = if (isEnglish) "DISPLAY & READABILITY" else "DARSTELLUNG & LESBARKEIT",
            color = pipboyColors.primary
        )

        // Font Selection Card
        PipboyCard(
            title = strings.fontTitle,
            badgeText = strings.fontLabel,
            borderColor = pipboyColors.primary
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = strings.fontDescription,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.primary
                )

                var fontMenuExpanded by remember { mutableStateOf(false) }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .clickable { fontMenuExpanded = true }
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isEnglish) currentAppFont.displayNameEn else currentAppFont.displayNameDe,
                            style = PipboyTypography.labelLarge.copy(fontFamily = currentAppFont.fontFamily),
                            color = pipboyColors.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "▼",
                            style = PipboyTypography.labelSmall,
                            color = pipboyColors.secondary
                        )
                    }

                    DropdownMenu(
                        expanded = fontMenuExpanded,
                        onDismissRequest = { fontMenuExpanded = false },
                        modifier = Modifier
                            .background(pipboyColors.surface)
                            .border(1.dp, pipboyColors.primary)
                    ) {
                        AppFont.entries.forEach { fontOption ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = if (isEnglish) fontOption.displayNameEn else fontOption.displayNameDe,
                                        style = PipboyTypography.bodyMedium.copy(fontFamily = fontOption.fontFamily),
                                        color = if (fontOption == currentAppFont) pipboyColors.secondary else pipboyColors.primary
                                    )
                                },
                                onClick = {
                                    onSelectAppFont(fontOption)
                                    fontMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }

        // Text Size Selection Card
        PipboyCard(
            title = strings.textSizeTitle,
            badgeText = strings.textSizeLabel,
            borderColor = pipboyColors.primary
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = strings.textSizeDescription,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.primary
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AppFontScale.entries.forEach { scaleOption ->
                        val isSelected = currentAppFontScale == scaleOption
                        FilterChip(
                            text = if (isEnglish) scaleOption.displayNameEn else scaleOption.displayNameDe,
                            isSelected = isSelected,
                            onClick = { onSelectAppFontScale(scaleOption) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(pipboyColors.dark)
                        .border(1.dp, pipboyColors.primary)
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = strings.textSizePreview,
                        style = PipboyTypography.bodyLarge,
                        color = pipboyColors.secondary,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        SettingsSectionHeader(
            title = if (isEnglish) "FOCUS & GAMIFICATION" else "FOKUS & GAMIFICATION",
            color = pipboyColors.primary
        )

        PipboyButton(
            text = if (isEnglish) "Reopen daily energy check-in" else "Tages-Energie-Check-in erneut öffnen",
            onClick = onReopenDailyCheckin,
            modifier = Modifier.fillMaxWidth(),
            isSecondary = true
        )

        PipboyButton(
            text = strings.tutorialStart,
            onClick = {
                showImportConfirmDialog = false
                showInvalidJsonDialog = false
                importJsonData = null
                importStats = null
                onStartTutorial()
            },
            modifier = Modifier.fillMaxWidth(),
            isSecondary = true
        )

        SettingsSectionHeader(
            title = if (isEnglish) "DATA & BACKUP" else "DATEN & BACKUP",
            color = pipboyColors.primary
        )

        PipboyCard(
            title = strings.terminalHackTesterTitle,
            badgeText = strings.terminalHackTesterBadge
        ) {
            Text(
                text = strings.terminalHackTesterDescription,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            PipboyButton(
                text = strings.terminalHackTesterButton,
                onClick = onTestMinigame,
                modifier = Modifier.fillMaxWidth(),
                isSecondary = true
            )
        }

        PipboyCard(
            title = strings.logLockTitle,
            badgeText = if (logLockEnabled) strings.logLockEnabled else strings.logLockDisabled
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = strings.logLockDescription,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.primary,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = logLockEnabled,
                    onCheckedChange = { onToggleLogLock() }
                )
            }
        }

        // Region / Country Selector Card
        PipboyCard(
            title = if (isEnglish) "REGION / COUNTRY" else "LAND / REGION",
            badgeText = selectedCountry
        ) {
            Text(
                text = if (isEnglish) "Select your country to load local crisis hotlines:" else "Wähle dein Land, um die lokalen Krisen-Hotlines zu laden:",
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    text = "🇩🇪 Deutschland",
                    isSelected = selectedCountry == "DE",
                    onClick = { onUpdateCountry("DE") }
                )
                FilterChip(
                    text = "🇬🇧 UK",
                    isSelected = selectedCountry == "UK",
                    onClick = { onUpdateCountry("UK") }
                )
                FilterChip(
                    text = "🇺🇸 USA",
                    isSelected = selectedCountry == "US",
                    onClick = { onUpdateCountry("US") }
                )
            }
        }

        // RGB Color Sliders Section
        PipboyCard(
            title = strings.rgbSliders,
            badgeText = strings.displayColor
        ) {
            Text(
                text = strings.rgbDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Live Color Preview Box
            val previewColor = Color(rSlider.toInt(), gSlider.toInt(), bSlider.toInt())
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(45.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(previewColor)
                    .border(2.dp, pipboyColors.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${strings.colorPreview}: RGB(${rSlider.toInt()}, ${gSlider.toInt()}, ${bSlider.toInt()})",
                    style = PipboyTypography.labelSmall,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // RED SLIDER
            Text(
                text = "${strings.redColor} ${rSlider.toInt()}",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )
            Slider(
                value = rSlider,
                onValueChange = { rSlider = it },
                valueRange = 0f..255f,
                colors = SliderDefaults.colors(
                    thumbColor = pipboyColors.primary,
                    activeTrackColor = pipboyColors.primary,
                    inactiveTrackColor = pipboyColors.dark
                )
            )

            // GREEN SLIDER
            Text(
                text = "${strings.greenColor} ${gSlider.toInt()}",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )
            Slider(
                value = gSlider,
                onValueChange = { gSlider = it },
                valueRange = 0f..255f,
                colors = SliderDefaults.colors(
                    thumbColor = pipboyColors.primary,
                    activeTrackColor = pipboyColors.primary,
                    inactiveTrackColor = pipboyColors.dark
                )
            )

            // BLUE SLIDER
            Text(
                text = "${strings.blueColor} ${bSlider.toInt()}",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.primary,
                fontWeight = FontWeight.Bold
            )
            Slider(
                value = bSlider,
                onValueChange = { bSlider = it },
                valueRange = 0f..255f,
                colors = SliderDefaults.colors(
                    thumbColor = pipboyColors.primary,
                    activeTrackColor = pipboyColors.primary,
                    inactiveTrackColor = pipboyColors.dark
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Save RGB Theme Button INSIDE the box
                PipboyButton(
                    text = strings.saveColor,
                    onClick = {
                        onSaveRgbTheme(rSlider.toInt(), gSlider.toInt(), bSlider.toInt())
                    },
                    modifier = Modifier.weight(1f)
                )

                // Reset to Standard Green Button
                PipboyButton(
                    text = strings.standards,
                    onClick = {
                        rSlider = 0f
                        gSlider = 255f
                        bSlider = 102f
                        onSaveRgbTheme(0, 255, 102)
                    },
                    modifier = Modifier.weight(1f),
                    isSecondary = true
                )
            }
        }

        // Vault Dweller User Profile
        PipboyCard(title = strings.profileTitle, badgeText = strings.userBadge) {
            OutlinedTextField(
                value = nameInput,
                onValueChange = {
                    nameInput = it
                    onUpdateProfile(nameInput.trim(), vaultInput.trim())
                },
                label = { Text(strings.userNameLabel, style = PipboyTypography.labelSmall) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = pipboyColors.primary,
                    unfocusedBorderColor = pipboyColors.dark,
                    focusedTextColor = pipboyColors.primary,
                    unfocusedTextColor = pipboyColors.primary
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = vaultInput,
                onValueChange = {
                    vaultInput = it
                    onUpdateProfile(nameInput.trim(), vaultInput.trim())
                },
                label = { Text(strings.vaultNumLabel, style = PipboyTypography.labelSmall) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = pipboyColors.primary,
                    unfocusedBorderColor = pipboyColors.dark,
                    focusedTextColor = pipboyColors.primary,
                    unfocusedTextColor = pipboyColors.primary
                )
            )
        }

        // JSON Backup Export & Import Card
        PipboyCard(
            title = if (isEnglish) "DATA BACKUP (JSON)" else "DATEN-SICHERUNG (JSON)",
            badgeText = if (isEnglish) "BACKUP" else "SICHERUNG"
        ) {
            Text(
                text = if (isEnglish) "Export, share or import your Pip-Boy data as JSON:" else "Exportiere, teile oder importiere deine Pip-Boy Daten als JSON-Backup:",
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
            Text(
                text = if (isEnglish) "Backup folder: Documents/PipboyEnergy" else "Backup-Ordner: Dokumente/PipboyEnergy",
                style = PipboyTypography.labelSmall,
                color = pipboyColors.textDim
            )
            Spacer(modifier = Modifier.height(8.dp))
            PipboyButton(
                text = strings.exportJsonButton,
                onClick = {
                    val message = onExportBackup()
                    exportResultMessage = message
                },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(6.dp))
            PipboyButton(
                text = strings.importJsonButton,
                onClick = { jsonFileLauncher.launch("application/json") },
                modifier = Modifier.fillMaxWidth(),
                isSecondary = true
            )
        }

        SettingsSectionHeader(
            title = if (isEnglish) "INFO & SYSTEM" else "INFO & SYSTEM",
            color = pipboyColors.primary
        )
        Text(
            text = if (isEnglish) "Version ${com.example.pipboyenergy.BuildConfig.VERSION_NAME}" else "Version ${com.example.pipboyenergy.BuildConfig.VERSION_NAME}",
            style = PipboyTypography.bodyMedium,
            color = pipboyColors.textDim
        )

        // Emergency Crisis Hotlines Section (Country-Specific & 24/7 Free)
        PipboyCard(
            title = strings.emergencyHotlines,
            badgeText = strings.free247,
            borderColor = pipboyColors.warning
        ) {
            Text(
                text = strings.emergencyDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Hotline 1
            PipboyButton(
                text = strings.hotline1Display,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${strings.hotline1Number}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                isWarning = true
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Hotline 2
            PipboyButton(
                text = strings.hotline2Display,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${strings.hotline2Number}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Hotline 3
            PipboyButton(
                text = strings.hotline3Display,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${strings.hotline3Number}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                isSecondary = true
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Emergency
            PipboyButton(
                text = strings.emergencyDisplay,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL).apply {
                        data = Uri.parse("tel:${strings.emergencyNumber}")
                    }
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth(),
                isWarning = true
            )
        }

        // Two distinct buttons at bottom: Logout vs Clear Data
        PipboyButton(
            text = strings.logoutButton,
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            isSecondary = true
        )

        PipboyButton(
            text = strings.clearDataButton,
            onClick = { showClearDataConfirmDialog = true },
            modifier = Modifier.fillMaxWidth(),
            isWarning = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        PipboyButton(
            text = strings.settingsBack,
            onClick = onClose,
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = if (isEnglish) "Back to app" else "Zurück zur App"
                },
            isSecondary = true
        )
    }

    if (showImportConfirmDialog && importStats != null) {
        val (q, m, j) = importStats!!
        Dialog(onDismissRequest = { showImportConfirmDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.surface)
                    .border(2.dp, pipboyColors.primary)
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    DialogHeader(
                        title = strings.importSuccessTitle,
                        onClose = { showImportConfirmDialog = false },
                        isEnglish = isEnglish
                    )
                    Text(
                        text = String.format(Locale.getDefault(), strings.importSuccessMessage, q, m, j),
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        PipboyButton(
                            text = strings.cancel,
                            onClick = { showImportConfirmDialog = false },
                            isSecondary = true
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        PipboyButton(
                            text = strings.save,
                            onClick = {
                                if (importJsonData != null) {
                                    val success = onImportBackup(importJsonData!!)
                                    if (!success) {
                                        showInvalidJsonDialog = true
                                    }
                                }
                                showImportConfirmDialog = false
                            }
                        )
                    }
                }
            }
        }
    }

    if (exportResultMessage != null) {
        Dialog(onDismissRequest = { exportResultMessage = null }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.surface)
                    .border(2.dp, pipboyColors.primary)
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    DialogHeader(
                        title = if (isEnglish) "BACKUP EXPORT" else "BACKUP EXPORT",
                        onClose = { exportResultMessage = null },
                        isEnglish = isEnglish
                    )
                    Text(
                        text = exportResultMessage!!,
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
                    )
                    PipboyButton(
                        text = strings.save,
                        onClick = { exportResultMessage = null },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }

    if (showClearDataConfirmDialog) {
        Dialog(onDismissRequest = { showClearDataConfirmDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.surface)
                    .border(2.dp, pipboyColors.warning)
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    DialogHeader(
                        title = if (isEnglish) "RESET ALL DATA?" else "ALLE DATEN ZURÜCKSETZEN?",
                        onClose = { showClearDataConfirmDialog = false },
                        isEnglish = isEnglish
                    )
                    Text(
                        text = if (isEnglish) "This permanently deletes quests, logs, profile and settings." else "Dies löscht Aufgaben, Einträge, Profil und Einstellungen dauerhaft.",
                        style = PipboyTypography.bodyMedium,
                        color = pipboyColors.primary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        PipboyButton(
                            text = strings.cancel,
                            onClick = { showClearDataConfirmDialog = false },
                            isSecondary = true
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        PipboyButton(
                            text = strings.clearDataButton,
                            onClick = {
                                showClearDataConfirmDialog = false
                                onClearData()
                            },
                            isWarning = true
                        )
                    }
                }
            }
        }
    }

    if (showInvalidJsonDialog) {
        Dialog(onDismissRequest = { showInvalidJsonDialog = false }) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(pipboyColors.surface)
                    .border(2.dp, pipboyColors.warning)
                    .padding(16.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = strings.invalidJsonFormat,
                            style = PipboyTypography.titleMedium,
                            color = pipboyColors.warning,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { showInvalidJsonDialog = false },
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = if (isEnglish) "Close" else "Schließen",
                                tint = pipboyColors.warning
                            )
                        }
                    }
                    PipboyButton(
                        text = strings.cancel,
                        onClick = { showInvalidJsonDialog = false },
                        isSecondary = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}
