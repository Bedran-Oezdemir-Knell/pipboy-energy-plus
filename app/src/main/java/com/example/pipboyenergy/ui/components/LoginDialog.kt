package com.example.pipboyenergy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.components.FilterChip
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WelcomeLoginDialog(
    initialName: String,
    initialVault: String,
    initialCountry: String,
    isEnglish: Boolean, // fallback / initial
    onLogin: (String, String, String) -> Unit
) {
    var selectedCountry by remember { mutableStateOf(initialCountry) }
    val isEnglishState = selectedCountry == "UK" || selectedCountry == "US"
    val pipboyColors = LocalPipboyColors.current
    val strings = PipboyStrings(isEnglishState)

    var name by remember { mutableStateOf(initialName) }
    var vault by remember { mutableStateOf(initialVault) }

    Dialog(onDismissRequest = { }) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(pipboyColors.surface)
                .border(2.dp, pipboyColors.primary)
                .padding(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = strings.loginTitle,
                    style = PipboyTypography.titleMedium,
                    color = pipboyColors.primary,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = strings.loginDesc,
                    style = PipboyTypography.bodyMedium,
                    color = pipboyColors.primary
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text(strings.userNameLabel, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                OutlinedTextField(
                    value = vault,
                    onValueChange = { vault = it },
                    label = { Text(strings.vaultNumLabel, style = PipboyTypography.labelSmall) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pipboyColors.primary,
                        unfocusedBorderColor = pipboyColors.dark,
                        focusedTextColor = pipboyColors.primary,
                        unfocusedTextColor = pipboyColors.primary
                    )
                )

                Text(
                    text = if (isEnglishState) "REGION / COUNTRY:" else "LAND / REGION:",
                    style = PipboyTypography.labelSmall,
                    color = pipboyColors.secondary,
                    fontWeight = FontWeight.Bold
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        text = "🇩🇪 DE",
                        isSelected = selectedCountry == "DE",
                        onClick = { selectedCountry = "DE" }
                    )
                    FilterChip(
                        text = "🇬🇧 UK",
                        isSelected = selectedCountry == "UK",
                        onClick = { selectedCountry = "UK" }
                    )
                    FilterChip(
                        text = "🇺🇸 US",
                        isSelected = selectedCountry == "US",
                        onClick = { selectedCountry = "US" }
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                PipboyButton(
                    text = strings.loginButton,
                    onClick = {
                        val finalName = if (name.isBlank()) "Vault-Bewohner" else name.trim()
                        val finalVault = if (vault.isBlank()) "Vault 101" else vault.trim()
                        onLogin(finalName, finalVault, selectedCountry)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = name.isNotBlank()
                )
            }
        }
    }
}
