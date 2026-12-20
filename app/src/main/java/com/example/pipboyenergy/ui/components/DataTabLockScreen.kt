package com.example.pipboyenergy.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

@Composable
fun DataTabLockScreen(
    strings: PipboyStrings,
    error: String?,
    onUnlock: () -> Unit
) {
    val colors = LocalPipboyColors.current
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        PipboyCard(title = strings.logLockRequired) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = strings.logLockRequiredDescription,
                    style = PipboyTypography.bodyMedium,
                    color = colors.primary,
                    textAlign = TextAlign.Center
                )
                if (!error.isNullOrBlank()) {
                    Text(
                        text = error,
                        style = PipboyTypography.labelSmall,
                        color = colors.warning,
                        textAlign = TextAlign.Center
                    )
                }
                PipboyButton(
                    text = strings.unlockLog,
                    onClick = onUnlock,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
