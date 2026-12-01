package com.example.doodle

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel

/**
 * Holds the drawing and the brush settings. Because the state lives in a
 * ViewModel instead of the Composition, it survives configuration changes
 * like rotating the screen.
 */
class DoodleViewModel : ViewModel() {

    // mutableStateListOf is observable, so any composable (or Canvas) that
    // reads it is updated automatically when lines are added or changed.
    private val _lines = mutableStateListOf<Line>()

    // Expose a read-only view; only the functions below can change the lines.
    val lines: List<Line> = _lines

    // The lines change on every drag event, but this only flips between true
    // and false. derivedStateOf makes readers recompose only when it flips.
    val canUndo by derivedStateOf { _lines.isNotEmpty() }

    /** Color used for new lines. */
    var brushColor by mutableStateOf(Color.Black)
        private set

    /** Width used for new lines, in dp. */
    var brushSize by mutableFloatStateOf(8f)
        private set

    /** When true, new lines are drawn in the canvas color, so they erase. */
    var isErasing by mutableStateOf(false)
        private set

    fun updateBrushColor(color: Color) {
        brushColor = color
        // Picking a color means the user wants to draw again.
        isErasing = false
    }

    fun updateErasing(erasing: Boolean) {
        isErasing = erasing
    }

    fun updateBrushSize(size: Float) {
        brushSize = size
    }

    /** Starts a new line at [point]. A tap on its own produces a single dot. */
    fun startLine(point: Offset) {
        val color = if (isErasing) CanvasColor else brushColor
        _lines.add(Line(points = listOf(point), color = color, width = brushSize.dp))
    }

    /** Adds [point] to the end of the line currently being drawn. */
    fun extendLine(point: Offset) {
        val last = _lines.lastOrNull() ?: return
        _lines[_lines.lastIndex] = last.copy(points = last.points + point)
    }

    /** Removes the most recently drawn line, if there is one. */
    fun undo() {
        if (_lines.isNotEmpty()) {
            _lines.removeAt(_lines.lastIndex)
        }
    }

    /** Removes every line from the canvas. */
    fun clearCanvas() {
        _lines.clear()
    }
}
