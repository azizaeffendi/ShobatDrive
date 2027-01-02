package com.azizaeffendi.shobatdrive.presentation.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/** Springs into place once. Scrolling away and back does not replay it. */
@Composable
fun Modifier.popIn(index: Int = 0): Modifier {
    var played by rememberSaveable { mutableStateOf(false) }
    val progress = remember { Animatable(if (played) 1f else 0f) }

    LaunchedEffect(Unit) {
        if (played) return@LaunchedEffect

        played = true
        delay(index * STAGGER_MS)
        progress.animateTo(1f, spring(dampingRatio = 0.6f, stiffness = 380f))
    }

    return graphicsLayer {
        val shown = progress.value

        alpha = shown.coerceIn(0f, 1f)
        scaleX = START_SCALE + (1f - START_SCALE) * shown
        scaleY = scaleX
        translationY = (1f - shown) * RISE.toPx()
    }
}

private const val STAGGER_MS = 45L
private const val START_SCALE = 0.82f
private val RISE = 20.dp
