package com.example.pipboyenergy.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.unit.dp

data class TutorialTargetBoundsEntry(val step: Int, val bounds: Rect)

class TutorialTargetBounds {
    val targets = mutableStateMapOf<String, TutorialTargetBoundsEntry>()
}

val LocalTutorialTargetBounds = staticCompositionLocalOf { TutorialTargetBounds() }

@Composable
fun Modifier.tutorialTarget(
    step: Int,
    isActive: Boolean,
    accentColor: Color,
    targetId: String = "tutorial-target-$step"
): Modifier {
    val boundsHolder = LocalTutorialTargetBounds.current
    val borderAlpha = if (isActive) {
        val transition = rememberInfiniteTransition(label = "tutorial-target")
        val alpha by transition.animateFloat(
            initialValue = 0.55f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 850),
                repeatMode = RepeatMode.Reverse
            ),
            label = "tutorial-target-alpha"
        )
        alpha
    } else {
        1f
    }

    DisposableEffect(boundsHolder, targetId) {
        onDispose { boundsHolder.targets.remove(targetId) }
    }

    return onGloballyPositioned { coordinates ->
        boundsHolder.targets[targetId] = TutorialTargetBoundsEntry(step, coordinates.boundsInRoot())
    }.then(
        if (isActive) {
            Modifier.drawWithContent {
                drawContent()
                drawRoundRect(color = accentColor.copy(alpha = 0.08f))
                drawRoundRect(
                    color = accentColor.copy(alpha = borderAlpha),
                    style = Stroke(width = 3.dp.toPx())
                )
            }
        } else {
            Modifier
        }
    )
}
