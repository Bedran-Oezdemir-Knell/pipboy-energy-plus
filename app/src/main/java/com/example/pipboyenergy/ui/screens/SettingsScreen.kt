package com.example.pipboyenergy.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.components.tutorialTarget
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.theme.PipboyTypography
import java.util.Locale

@Composable
fun SettingsScreen(
    currentThemeStyle: PipboyThemeStyle,
    isEnglish: Boolean,
    selectedCountry: String,
    customR: Int,
    customG: Int,
    customB: Int,
    userName: String,
    vaultNumber: String,
    arschtrittEnabled: Boolean,
    overseerSlot10: Boolean,
    overseerSlot15: Boolean,
    overseerSlot18: Boolean,
    logLockEnabled: Boolean,
    onToggleLanguage: () -> Unit,
    onToggleLogLock: () -> Unit,
    onToggleArschtritt: () -> Unit,
    onUpdateOverseerSlots: (Boolean, Boolean, Boolean) -> Unit,
    onUpdateCountry: (String) -> Unit,
    onSaveRgbTheme: (Int, Int, Int) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onExportBackup: () -> String,
    onImportBackup: (String) -> Boolean,
    onLogout: () -> Unit,
    onClearData: () -> Unit,
    onStartTutorial: () -> Unit,
    onTestMinigame: () -> Unit,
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

    var rSlider by remember { mutableFloatStateOf(customR.toFloat()) }
    var gSlider by remember { mutableFloatStateOf(customG.toFloat()) }
    var bSlider by remember { mutableFloatStateOf(customB.toFloat()) }

    var nameInput by remember { mutableStateOf(userName) }
    var vaultInput by remember { mutableStateOf(vaultNumber) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(12.dp)
            .tutorialTarget(
                step = 9,
                isActive = tutorialStep == 9,
                accentColor = pipboyColors.primary,
                targetId = "settings-overlay"
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Language Toggle Button (Deutsch / English)
        PipboyButton(
            text = strings.languageToggle,
            onClick = onToggleLanguage,
            modifier = Modifier.fillMaxWidth()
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

        // Overseer Protocol Card in Settings
        PipboyCard(
            title = strings.arschtrittTitle,
            badgeText = if (isEnglish) (if (arschtrittEnabled) "ACTIVE" else "OFF") else (if (arschtrittEnabled) "AKTIV" else "INAKTIV")
        ) {
            Text(
                text = strings.arschtrittDesc,
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
            Spacer(modifier = Modifier.height(10.dp))
            PipboyButton(
                text = if (arschtrittEnabled) strings.arschtrittDisable else strings.arschtrittEnable,
                onClick = onToggleArschtritt,
                modifier = Modifier.fillMaxWidth(),
                isSecondary = arschtrittEnabled
            )

            if (arschtrittEnabled) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = if (isEnglish) "> NOTIFICATION TIME SLOTS:" else "> BENACHRICHTIGUNGS-ZEITEN:",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        FilterChip(
                            text = strings.slot10Label,
                            isSelected = overseerSlot10,
                            onClick = { onUpdateOverseerSlots(!overseerSlot10, overseerSlot15, overseerSlot18) }
                        )
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        FilterChip(
                            text = strings.slot15Label,
                            isSelected = overseerSlot15,
                            onClick = { onUpdateOverseerSlots(overseerSlot10, !overseerSlot15, overseerSlot18) }
                        )
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        FilterChip(
                            text = strings.slot18Label,
                            isSelected = overseerSlot18,
                            onClick = { onUpdateOverseerSlots(overseerSlot10, overseerSlot15, !overseerSlot18) }
                        )
                    }
                }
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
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
            Spacer(modifier = Modifier.height(8.dp))
            PipboyButton(
                text = strings.exportJsonButton,
                onClick = {
                    val json = onExportBackup()
                    val sendIntent = Intent().apply {
                        action = Intent.ACTION_SEND
                        putExtra(Intent.EXTRA_TEXT, json)
                        type = "text/plain"
                    }
                    val shareIntent = Intent.createChooser(sendIntent, null)
                    context.startActivity(shareIntent)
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
            onClick = onClearData,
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
                    Text(
                        text = strings.importSuccessTitle,
                        style = PipboyTypography.titleMedium,
                        color = pipboyColors.primary,
                        fontWeight = FontWeight.Bold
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
                                    onImportBackup(importJsonData!!)
                                }
                                showImportConfirmDialog = false
                            }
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
                    Text(
                        text = strings.invalidJsonFormat,
                        style = PipboyTypography.titleMedium,
                        color = pipboyColors.warning,
                        fontWeight = FontWeight.Bold
                    )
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
