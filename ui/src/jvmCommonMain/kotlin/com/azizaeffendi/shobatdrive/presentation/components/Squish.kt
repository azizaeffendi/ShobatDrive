package com.azizaeffendi.shobatdrive.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.Role

/** Gives under the finger and bounces back. */
@Composable
fun Modifier.squish(interactionSource: InteractionSource): Modifier {
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) PRESSED_SCALE else 1f,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = 520f),
        label = "squish"
    )

    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}

/** A filled, clickable shape that squishes as a whole. */
@Composable
fun Modifier.squishClickable(color: Color, shape: Shape, onClick: () -> Unit): Modifier {
    val interactionSource = remember { MutableInteractionSource() }

    return squish(interactionSource)
        .clip(shape)
        .background(color)
        .clickable(
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            role = Role.Button,
            onClick = onClick
        )
}

private const val PRESSED_SCALE = 0.94f
