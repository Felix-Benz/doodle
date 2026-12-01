package com.example.doodle

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

/**
 * One line drawn by the user, from the moment their finger touches the canvas
 * until it is lifted.
 *
 * This class is immutable: adding a point creates a new Line with copy().
 * Compose can't observe changes inside a mutable object, so we replace the
 * whole Line in an observable list instead.
 */
data class Line(
    val points: List<Offset>,
    val color: Color,
    val width: Dp,
)
