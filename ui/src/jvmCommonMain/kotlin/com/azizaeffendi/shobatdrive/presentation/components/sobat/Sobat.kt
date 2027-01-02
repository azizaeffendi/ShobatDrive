package com.azizaeffendi.shobatdrive.presentation.components.sobat

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * The friend who keeps the files. Tapping feeds it a file; it is decoration, so it has no
 * semantics, and whatever it shows is also written next to it.
 *
 * It rests between gestures instead of moving without end, so an open Home screen does not keep
 * drawing frames.
 */
@Composable
fun Sobat(mood: SobatMood, modifier: Modifier = Modifier) {
    val scope = rememberCoroutineScope()
    val haptics = LocalHapticFeedback.current
    val snoreColor = MaterialTheme.colorScheme.onSurfaceVariant

    val bite = remember { Animatable(1f) }
    val squash = remember { Animatable(0f) }
    val blink = remember { Animatable(0f) }
    val wave = remember { Animatable(0f) }
    val snack = remember { intArrayOf(0) }

    suspend fun eat() {
        snack[0]++
        bite.snapTo(0f)
        bite.animateTo(1f, tween(durationMillis = BITE_MS, easing = FastOutLinearInEasing))
        squash.animateTo(0f, spring(dampingRatio = 0.3f, stiffness = 420f), initialVelocity = 16f)
    }

    LaunchedEffect(mood) {
        when (mood) {
            SobatMood.WORKING -> while (true) {
                eat()
                delay(CHEW_MS)
            }

            SobatMood.HAPPY -> while (true) {
                delay(REST_MS)
                blink.animateTo(1f, tween(BLINK_MS))
                blink.animateTo(0f, tween(BLINK_MS))
                wave.animateTo(0f, spring(dampingRatio = 0.15f, stiffness = 160f), initialVelocity = 260f)
            }

            SobatMood.WORRIED -> while (true) {
                delay(REST_MS)
                squash.animateTo(0f, spring(dampingRatio = 0.12f, stiffness = 900f), initialVelocity = 9f)
            }

            SobatMood.SLEEPY -> while (true) {
                delay(REST_MS)
                squash.animateTo(0.5f, tween(SIGH_MS))
                squash.animateTo(0f, tween(SIGH_MS))
            }
        }
    }

    Canvas(
        modifier = modifier
            .aspectRatio(BOARD_WIDTH / BOARD_HEIGHT)
            .graphicsLayer {
                transformOrigin = TransformOrigin(0.5f, 0.94f)
                scaleX = 1f + squash.value * 0.08f
                scaleY = 1f - squash.value * 0.10f
            }
            .pointerInput(Unit) {
                detectTapGestures {
                    if (bite.isRunning) return@detectTapGestures

                    haptics.performHapticFeedback(HapticFeedbackType.ContextClick)
                    scope.launch { eat() }
                }
            }
    ) {
        scale(size.width / BOARD_WIDTH, pivot = Offset.Zero) {
            drawSobat(
                SobatPose(
                    mood = mood,
                    bite = bite.value,
                    snack = snack[0],
                    blink = blink.value,
                    wave = wave.value
                ),
                snoreColor
            )
        }
    }
}

internal const val BOARD_WIDTH = 400f
internal const val BOARD_HEIGHT = 420f

private const val BITE_MS = 620
private const val CHEW_MS = 500L
private const val REST_MS = 4200L
private const val BLINK_MS = 90
private const val SIGH_MS = 900
