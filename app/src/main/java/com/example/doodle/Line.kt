package com.example.doodle

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp

// one stroke of your finger from when it touches down til you lift it up
// its immutable on purpose bc compose cant see changes inside a mutable object
// so we just swap in a whole new line with copy() every time a point gets added
data class Line(
    val points: List<Offset>,
    val color: Color,
    val width: Dp,
)
