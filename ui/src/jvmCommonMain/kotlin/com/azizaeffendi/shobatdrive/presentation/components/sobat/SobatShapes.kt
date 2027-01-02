package com.azizaeffendi.shobatdrive.presentation.components.sobat

import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.PathParser

/** Drawn on a 400 by 420 board, except the logo, which has its own 1932 unit square. */
internal object SobatShapes {
    val body = path(
        "M46 168 C46 146 62 132 84 132 H316 C338 132 354 146 354 168 V288 " +
            "C354 344 318 378 262 378 H138 C82 378 46 344 46 288Z"
    )
    val gloss = path(
        "M66 172 C66 158 76 150 90 150 H310 C324 150 334 158 334 172 V196 " +
            "C250 218 150 218 66 196Z"
    )
    val leftArm = path("M52 246 C18 248 12 288 28 306")
    val rightArm = path("M348 246 C382 244 390 206 376 186")
    val smile = path("M172 264 Q200 294 228 264 Q200 278 172 264Z")
    val frown = path("M176 282 Q200 260 224 282")
    val closedEyes = path("M122 226 Q146 248 170 226 M230 226 Q254 248 278 226")
    val brows = path("M124 184 L164 172 M236 172 L276 184")
    val snore = path("M330 92 H352 L330 116 H352 M360 44 H390 L360 78 H390")

    val logoTop = path(
        "M1430 351 L948.5 351 A446.5 446.5 0 0 0 948.5 1244 L968 1244 " +
            "A100 100 0 0 0 968 1044 A246 246 0 0 1 969 552 L1278 552Z"
    )
    val logoBottom = path(
        "M502 1581 L983.5 1581 A446.5 446.5 0 0 0 983.5 688 L964 688 " +
            "A100 100 0 0 0 964 888 A246 246 0 0 1 963 1380 L654 1380Z"
    )

    private fun path(data: String): Path = PathParser().parsePathString(data).toPath()
}
