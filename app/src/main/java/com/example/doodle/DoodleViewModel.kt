package com.example.doodle

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

/**
 * Holds the drawing. Because the state lives in a ViewModel instead of the
 * Composition, the drawing survives configuration changes like rotating the
 * screen.
 */
class DoodleViewModel : ViewModel() {

    // mutableStateListOf is observable, so any composable (or Canvas) that
    // reads it is updated automatically when lines are added or changed.
    private val _lines = mutableStateListOf<Line>()

    // Expose a read-only view; only the functions below can change the lines.
    val lines: List<Line> = _lines

    /** Starts a new line at [point]. A tap on its own produces a single dot. */
    fun startLine(point: Offset) {
        _lines.add(Line(points = listOf(point), color = Color.Black, width = 8.dp))
    }

    /** Adds [point] to the end of the line currently being drawn. */
    fun extendLine(point: Offset) {
        val last = _lines.lastOrNull() ?: return
        _lines[_lines.lastIndex] = last.copy(points = last.points + point)
    }
}
