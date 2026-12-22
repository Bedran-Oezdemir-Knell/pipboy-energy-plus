package com.example.pipboyenergy.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.zIndex
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.ui.theme.LocalPipboyColors
import com.example.pipboyenergy.ui.theme.PipboyTypography

@Composable
fun TutorialOverlay(
    step: Int,
    strings: PipboyStrings,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(enabled = true) {}
    val colors = LocalPipboyColors.current
    val targetBounds = LocalTutorialTargetBounds.current.targets.values
        .filter { it.step == step && !it.bounds.isEmpty }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val screenHeightPx = with(LocalDensity.current) { maxHeight.toPx() }
        val targetCenterY = targetBounds
            .takeIf { it.isNotEmpty() }
            ?.map { it.bounds.center.y }
            ?.average()
            ?.toFloat()
        val panelAtBottom = targetCenterY?.let { it < screenHeightPx / 2f }
            ?: (step in setOf(0, 2, 4, 5))
        val panelAlignment = if (panelAtBottom) Alignment.BottomCenter else Alignment.TopCenter

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer { compositingStrategy = CompositingStrategy.Offscreen }
                .pointerInput(Unit) {
                    awaitPointerEventScope {
                        while (true) {
                            awaitPointerEvent().changes.forEach { it.consume() }
                        }
                    }
                }
        ) {
            drawRect(Color.Black.copy(alpha = 0.72f))
            val cutoutPadding = 8.dp.toPx()
            val cornerRadius = 14.dp.toPx()

            targetBounds.forEach { target ->
                val bounds = target.bounds
                val left = (bounds.left - cutoutPadding).coerceIn(0f, size.width)
                val top = (bounds.top - cutoutPadding).coerceIn(0f, size.height)
                val right = (bounds.right + cutoutPadding).coerceIn(left, size.width)
                val bottom = (bounds.bottom + cutoutPadding).coerceIn(top, size.height)
                if (right > left && bottom > top) {
                    val topLeft = androidx.compose.ui.geometry.Offset(left, top)
                    val cutoutSize = androidx.compose.ui.geometry.Size(right - left, bottom - top)
                    val cutoutCorner = androidx.compose.ui.geometry.CornerRadius(cornerRadius)
                    drawRoundRect(
                        color = Color.Transparent,
                        topLeft = topLeft,
                        size = cutoutSize,
                        cornerRadius = cutoutCorner,
                        blendMode = BlendMode.Clear
                    )
                    drawRoundRect(
                        color = colors.primary,
                        topLeft = topLeft,
                        size = cutoutSize,
                        cornerRadius = cutoutCorner,
                        style = Stroke(width = 3.dp.toPx())
                    )
                }
            }
        }

        val panelInsetPadding = if (panelAtBottom) {
            Modifier.navigationBarsPadding().padding(bottom = 16.dp)
        } else {
            Modifier.statusBarsPadding().padding(top = 12.dp)
        }

        Column(
            modifier = Modifier
                .align(panelAlignment)
                .then(panelInsetPadding)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 24.dp)
                .background(colors.surface)
                .border(2.dp, colors.primary, RoundedCornerShape(4.dp))
                .padding(18.dp)
                .zIndex(1f),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = strings.tutorialTitle,
                    style = PipboyTypography.titleMedium,
                    color = colors.primary,
                    fontWeight = FontWeight.Bold
                )
                IconButton(
                    onClick = onSkip,
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = if (strings.isEnglish) "Close tour" else "Tour beenden",
                        tint = colors.primary
                    )
                }
            }
            Text(
                text = "${strings.tutorialStepLabel} ${step + 1} / ${com.example.pipboyenergy.data.model.TUTORIAL_STEP_COUNT}",
                style = PipboyTypography.labelSmall,
                color = colors.secondary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = strings.tutorialBody(step),
                style = PipboyTypography.bodyMedium,
                color = colors.primary,
                textAlign = TextAlign.Start,
                modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (step > 0) {
                    PipboyButton(
                        text = strings.tutorialBack,
                        onClick = onPrevious,
                        modifier = Modifier.weight(1f),
                        isSecondary = true
                    )
                }
                PipboyButton(
                    text = if (step == com.example.pipboyenergy.data.model.TUTORIAL_STEP_COUNT - 1) strings.tutorialFinish else strings.tutorialNext,
                    onClick = onNext,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
