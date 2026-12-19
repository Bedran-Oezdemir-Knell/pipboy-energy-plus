package com.example.pipboyenergy.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.components.PipboyButton
import com.example.pipboyenergy.ui.components.PipboyCard
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.theme.PipboyTypography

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
    onToggleLanguage: () -> Unit,
    onUpdateCountry: (String) -> Unit,
    onSaveRgbTheme: (Int, Int, Int) -> Unit,
    onUpdateProfile: (String, String) -> Unit,
    onExportBackup: () -> String,
    onLogout: () -> Unit,
    onClearData: () -> Unit
) {
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglish, selectedCountry)
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    var rSlider by remember { mutableFloatStateOf(customR.toFloat()) }
    var gSlider by remember { mutableFloatStateOf(customG.toFloat()) }
    var bSlider by remember { mutableFloatStateOf(customB.toFloat()) }

    var nameInput by remember { mutableStateOf(userName) }
    var vaultInput by remember { mutableStateOf(vaultNumber) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Language Toggle Button (Deutsch / English)
        PipboyButton(
            text = strings.languageToggle,
            onClick = onToggleLanguage,
            modifier = Modifier.fillMaxWidth()
        )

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
        PipboyCard(title = strings.rgbSliders, badgeText = strings.displayColor) {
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

        // JSON Backup Export Card
        PipboyCard(
            title = if (isEnglish) "DATA BACKUP (JSON)" else "DATEN-SICHERUNG (JSON)",
            badgeText = "BACKUP"
        ) {
            Text(
                text = if (isEnglish) "Export your Pip-Boy data as JSON or share your backup:" else "Exportiere deine Pip-Boy Daten als JSON-Backup oder teile deine Daten:",
                style = PipboyTypography.bodyMedium,
                color = pipboyColors.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            PipboyButton(
                text = if (isEnglish) "SHARE JSON BACKUP" else "JSON BACKUP TEILEN",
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
    }
}
