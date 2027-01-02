package com.azizaeffendi.shobatdrive.presentation.components.sobat

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import com.azizaeffendi.shobatdrive.presentation.theme.Accent

internal fun DrawScope.drawSobat(pose: SobatPose, snoreColor: Color) {
    drawOval(Ink.copy(alpha = 0.14f), Offset(62f, 376f), Size(276f, 32f))
    drawRoundRect(Rim, Offset(78f, 88f), Size(244f, 70f), CornerRadius(32f))
    drawRoundRect(Inside, Offset(92f, 100f), Size(216f, 56f), CornerRadius(26f))

    if (pose.eating) drawSnack(pose)

    drawRoundRect(LeftFoot, Offset(112f, 356f), Size(58f, 40f), CornerRadius(20f))
    drawRoundRect(RightFoot, Offset(230f, 356f), Size(58f, 40f), CornerRadius(20f))
    drawPath(SobatShapes.leftArm, LeftArm, style = ArmStroke)
    rotate(pose.wave, pivot = Offset(348f, 246f)) {
        drawPath(SobatShapes.rightArm, RightArm, style = ArmStroke)
    }

    drawPath(SobatShapes.body, Body)
    drawPath(SobatShapes.gloss, Gloss)
    drawOval(Cheek, Offset(85f, 257f), Size(34f, 22f))
    drawOval(Cheek, Offset(281f, 257f), Size(34f, 22f))

    drawEyes(pose)
    drawMouth(pose)
    drawBadge()

    if (pose.mood == SobatMood.SLEEPY && !pose.eating) {
        drawPath(
            SobatShapes.snore,
            snoreColor,
            style = Stroke(width = 8f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

private fun DrawScope.drawSnack(pose: SobatPose) {
    val accent = Accent.at(pose.snack)
    val top = -SNACK_HEIGHT + pose.bite * (OPENING + SNACK_HEIGHT)
    val lean = if (pose.snack % 2 == 0) -12f else 12f

    clipRect(left = 0f, top = -BOARD_HEIGHT, right = BOARD_WIDTH, bottom = OPENING) {
        rotate(lean * (1f - pose.bite), pivot = Offset(200f, top + SNACK_HEIGHT / 2)) {
            drawRoundRect(accent.seed, Offset(150f, top), Size(100f, SNACK_HEIGHT), CornerRadius(18f))
            drawCircle(Color.White.copy(alpha = 0.85f), 17f, Offset(184f, top + 40f))
            drawRoundRect(
                Color.White.copy(alpha = 0.7f),
                Offset(167f, top + 76f),
                Size(66f, 12f),
                CornerRadius(6f)
            )
        }
    }
}

private fun DrawScope.drawEyes(pose: SobatPose) {
    if (pose.mood == SobatMood.SLEEPY && !pose.eating) {
        drawPath(SobatShapes.closedEyes, Ink, style = FaceStroke)
        return
    }

    if (pose.mood == SobatMood.WORRIED) drawPath(SobatShapes.brows, Ink, style = FaceStroke)

    val lookUp = if (pose.eating) -12f else 0f

    scale(1f, 1f - 0.92f * pose.blink, pivot = Offset(200f, 226f)) {
        for (x in EYES) {
            drawOval(Color.White, Offset(x - 27f, 195f), Size(54f, 62f))
            drawCircle(Ink, 15f, Offset(x, 228f + lookUp))
            drawCircle(Color.White, 5f, Offset(x + 5f, 222f + lookUp))
        }
    }
}

private fun DrawScope.drawMouth(pose: SobatPose) {
    if (pose.mood == SobatMood.WORRIED && !pose.eating) {
        drawPath(SobatShapes.frown, Ink, style = FaceStroke)
        return
    }

    val open = if (pose.eating) 1.8f else 1f

    scale(if (pose.eating) 1.2f else 1f, open, pivot = Offset(200f, 264f)) {
        drawPath(SobatShapes.smile, Ink)
        drawPath(SobatShapes.smile, Ink, style = Stroke(width = 7f, join = StrokeJoin.Round))
    }
}

private fun DrawScope.drawBadge() {
    drawCircle(Color.White, 28f, BadgeCenter)
    drawCircle(Ring, 27f, BadgeCenter, style = Stroke(width = 3f))
    translate(BadgeCenter.x - 28f, BadgeCenter.y - 28f) {
        scale(56f / LOGO_UNITS, pivot = Offset.Zero) {
            drawPath(SobatShapes.logoTop, LogoRed)
            drawPath(SobatShapes.logoBottom, LogoCyan)
        }
    }
}

private const val SNACK_HEIGHT = 124f
private const val OPENING = 134f
private const val LOGO_UNITS = 1932f
private val EYES = floatArrayOf(146f, 254f)
private val BadgeCenter = Offset(200f, 338f)

private val Ink = Color(0xFF2A1B45)
private val Rim = Color(0xFF8E3F86)
private val Inside = Color(0xFF3A1F52)
private val LeftFoot = Color(0xFFC77BE0)
private val RightFoot = Color(0xFFF0AE62)
private val LeftArm = Color(0xFFF587A6)
private val RightArm = Color(0xFFF7BE82)
private val Cheek = Color(0x80FF6F82)
private val LogoRed = Color(0xFFDE3E60)
private val LogoCyan = Color(0xFF25CDF8)

private val Body = Brush.linearGradient(
    listOf(Color(0xFFFF8DA6), Color(0xFFD99BFA), Color(0xFFFFC877)),
    start = Offset(46f, 132f),
    end = Offset(354f, 378f)
)
private val Gloss = Brush.verticalGradient(
    listOf(Color.White.copy(alpha = 0.6f), Color.Transparent),
    startY = 150f,
    endY = 214f
)
private val Ring = Brush.linearGradient(
    listOf(Color(0xFFDE3E60), Color(0xFFD321F0), Color(0xFFFBB545)),
    start = Offset(173f, 311f),
    end = Offset(227f, 365f)
)
private val ArmStroke = Stroke(width = 24f, cap = StrokeCap.Round)
private val FaceStroke = Stroke(width = 9f, cap = StrokeCap.Round, join = StrokeJoin.Round)
