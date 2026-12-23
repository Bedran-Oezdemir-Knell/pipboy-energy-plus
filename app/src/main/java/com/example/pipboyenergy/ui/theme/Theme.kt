package com.example.pipboyenergy.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity

enum class PipboyThemeStyle(val displayName: String) {
    GREEN("STANDARD GRÜN"),
    CUSTOM("EIGENE RGB-FARBE")
}

@Immutable
data class PipboyColors(
    val primary: Color,
    val secondary: Color,
    val dark: Color,
    val surface: Color,
    val background: Color,
    val scanline: Color,
    val textDim: Color,
    val warning: Color,
    val alert: Color
)

val GreenPipboyColors = PipboyColors(
    primary = PipboyGreenPrimary,
    secondary = PipboyGreenSecondary,
    dark = PipboyGreenDark,
    surface = PipboyGreenSurface,
    background = PipboyGreenBackground,
    scanline = PipboyGreenScanline,
    textDim = PipboyGreenTextDim,
    warning = PipboyGreenPrimary,
    alert = PipboyGreenSecondary
)

fun createCustomPipboyColors(r: Int, g: Int, b: Int): PipboyColors {
    // Prevent black screen by enforcing bright green default if RGB values are too dark
    val safeR = if (r <= 10 && g <= 10 && b <= 10) 0 else r.coerceIn(0, 255)
    val safeG = if (r <= 10 && g <= 10 && b <= 10) 255 else g.coerceIn(0, 255)
    val safeB = if (r <= 10 && g <= 10 && b <= 10) 102 else b.coerceIn(0, 255)

    val maxVal = maxOf(safeR, safeG, safeB, 50)
    val scale = 255f / maxVal

    val nr = (safeR * scale).toInt().coerceIn(0, 255)
    val ng = (safeG * scale).toInt().coerceIn(0, 255)
    val nb = (safeB * scale).toInt().coerceIn(0, 255)

    val primary = Color(nr, ng, nb)

    val secondary = Color(
        (nr * 0.90f + 25).toInt().coerceIn(0, 255),
        (ng * 0.90f + 25).toInt().coerceIn(0, 255),
        (nb * 0.90f + 25).toInt().coerceIn(0, 255)
    )

    val textDim = Color(
        (nr * 0.80f + 15).toInt().coerceIn(0, 255),
        (ng * 0.80f + 15).toInt().coerceIn(0, 255),
        (nb * 0.80f + 15).toInt().coerceIn(0, 255)
    )

    val dark = Color(
        (nr * 0.45f + 10).toInt().coerceIn(0, 255),
        (ng * 0.45f + 10).toInt().coerceIn(0, 255),
        (nb * 0.45f + 10).toInt().coerceIn(0, 255)
    )

    val surface = Color(
        (nr * 0.22f + 12).toInt().coerceIn(0, 255),
        (ng * 0.22f + 12).toInt().coerceIn(0, 255),
        (nb * 0.22f + 12).toInt().coerceIn(0, 255)
    )

    val background = Color(
        (nr * 0.10f + 6).toInt().coerceIn(0, 255),
        (ng * 0.10f + 6).toInt().coerceIn(0, 255),
        (nb * 0.10f + 6).toInt().coerceIn(0, 255)
    )

    return PipboyColors(
        primary = primary,
        secondary = secondary,
        dark = dark,
        surface = surface,
        background = background,
        scanline = primary.copy(alpha = 0.08f),
        textDim = textDim,
        warning = primary,
        alert = secondary
    )
}

val LocalPipboyColors = staticCompositionLocalOf { GreenPipboyColors }

@Composable
fun PipboyEnergyTheme(
    themeStyle: PipboyThemeStyle = PipboyThemeStyle.GREEN,
    appFont: AppFont = AppFont.SYSTEM,
    appFontScale: AppFontScale = AppFontScale.NORMAL,
    customR: Int = 0,
    customG: Int = 255,
    customB: Int = 102,
    content: @Composable () -> Unit
) {
    val customColors = when (themeStyle) {
        PipboyThemeStyle.GREEN -> GreenPipboyColors
        PipboyThemeStyle.CUSTOM -> createCustomPipboyColors(customR, customG, customB)
    }

    val dynamicTypography = getPipboyTypography(appFont.fontFamily)
    val currentDensity = LocalDensity.current
    val scaledDensity = remember(currentDensity, appFontScale) {
        androidx.compose.ui.unit.Density(
            density = currentDensity.density,
            fontScale = (currentDensity.fontScale * appFontScale.scaleFactor).coerceIn(0.85f, 1.5f)
        )
    }

    val materialColorScheme = darkColorScheme(
        primary = customColors.primary,
        secondary = customColors.secondary,
        background = customColors.background,
        surface = customColors.surface,
        onPrimary = customColors.background,
        onSecondary = customColors.background,
        onBackground = customColors.primary,
        onSurface = customColors.primary
    )

    CompositionLocalProvider(
        LocalPipboyColors provides customColors,
        LocalDensity provides scaledDensity
    ) {
        MaterialTheme(
            colorScheme = materialColorScheme,
            typography = dynamicTypography
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = customColors.background
            ) {
                content()
            }
        }
    }
}
