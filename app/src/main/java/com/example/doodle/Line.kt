package com.example.doodle

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

// immutable on purpose bc compose cant see changes inside a mutable object so extendLine swaps in a whole new copy
data class Line(
    val points: List<Offset>,
    val color: Color,
    val width: Dp,
)
