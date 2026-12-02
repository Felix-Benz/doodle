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

class DoodleViewModel : ViewModel() {

    private val _lines = mutableStateListOf<Line>()

    val lines: List<Line> = _lines

    val canUndo by derivedStateOf { _lines.isNotEmpty() }

    private val _recentColors = mutableStateListOf<Color>()
    val recentColors: List<Color> = _recentColors

    var brushColor by mutableStateOf(Color.Black)
        private set

    var brushSize by mutableFloatStateOf(8f)
        private set

    var isErasing by mutableStateOf(false)
        private set

    fun updateBrushColor(color: Color) {
        brushColor = color
        isErasing = false
    }

    fun updateErasing(erasing: Boolean) {
        isErasing = erasing
    }

    fun updateBrushSize(size: Float) {
        brushSize = size
    }

    fun startLine(point: Offset) {
        val color = if (isErasing) CanvasColor else brushColor
        _lines.add(Line(points = listOf(point), color = color, width = brushSize.dp))
        if (!isErasing) rememberColor(brushColor)
    }

    private fun rememberColor(color: Color) {
        _recentColors.remove(color)
        _recentColors.add(0, color)
        if (_recentColors.size > MAX_RECENT_COLORS) {
            _recentColors.removeAt(_recentColors.lastIndex)
        }
    }

    fun extendLine(point: Offset) {
        val last = _lines.lastOrNull() ?: return
        _lines[_lines.lastIndex] = last.copy(points = last.points + point)
    }

    fun undo() {
        if (_lines.isNotEmpty()) {
            _lines.removeAt(_lines.lastIndex)
        }
    }

    fun clearCanvas() {
        _lines.clear()
    }
}

private const val MAX_RECENT_COLORS = 6
