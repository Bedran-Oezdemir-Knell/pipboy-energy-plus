package com.example.pipboyenergy.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.pipboyenergy.R

enum class AppFont(val displayNameDe: String, val displayNameEn: String, val fontFamily: FontFamily) {
    SYSTEM("Standard Monospace", "Standard Monospace", FontFamily.Monospace),
    SHARE_TECH_MONO("Share Tech Mono", "Share Tech Mono", FontFamily(Font(R.font.share_tech_mono))),
    IBM_PLEX_MONO("IBM Plex Mono", "IBM Plex Mono", FontFamily(Font(R.font.ibm_plex_mono_regular, FontWeight.Normal), Font(R.font.ibm_plex_mono_bold, FontWeight.Bold))),
    SPACE_MONO("Space Mono", "Space Mono", FontFamily(Font(R.font.space_mono_bold, FontWeight.Bold))),
    FIRA_CODE("Fira Code", "Fira Code", FontFamily(Font(R.font.fira_code))),
    VT323("VT323", "VT323", FontFamily(Font(R.font.vt323)));
}

enum class AppFontScale(val displayNameDe: String, val displayNameEn: String, val scaleFactor: Float) {
    SMALL("Klein", "Small", 0.90f),
    NORMAL("Normal", "Normal", 1.00f),
    LARGE("Groß", "Large", 1.15f),
    XLARGE("Sehr groß", "X-Large", 1.30f);
}

fun getPipboyTypography(fontFamily: FontFamily): Typography {
    return PipboyTypography.let { t ->
        Typography(
            displayLarge = t.displayLarge.copy(fontFamily = fontFamily),
            displayMedium = t.displayMedium.copy(fontFamily = fontFamily),
            titleLarge = t.titleLarge.copy(fontFamily = fontFamily),
            titleMedium = t.titleMedium.copy(fontFamily = fontFamily),
            bodyLarge = t.bodyLarge.copy(fontFamily = fontFamily),
            bodyMedium = t.bodyMedium.copy(fontFamily = fontFamily),
            labelLarge = t.labelLarge.copy(fontFamily = fontFamily),
            labelSmall = t.labelSmall.copy(fontFamily = fontFamily),
            bodySmall = t.bodySmall.copy(fontFamily = fontFamily)
        )
    }
}

// Pip-Boy Terminal Typography using Monospace Font Family (Optimized for Readability)
val PipboyTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = 1.5.sp
    ),
    displayMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = 1.2.sp
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = 1.0.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 23.sp,
        letterSpacing = 0.8.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.5.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.4.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 1.0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.8.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    )
)

val Typography = PipboyTypography
