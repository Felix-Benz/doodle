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

// holds the drawing and brush settings
// its in a viewmodel so nothing gets lost when you rotate the screen
class DoodleViewModel : ViewModel() {

    // observable list so the canvas redraws by itself whenever a line changes
    private val _lines = mutableStateListOf<Line>()

    // read only for the ui and only the functions down below get to change it
    val lines: List<Line> = _lines

    // lines changes on every drag event but this only ever flips between true and false
    // derivedStateOf makes it only recompose when it actually flips
    val canUndo by derivedStateOf { _lines.isNotEmpty() }

    var brushColor by mutableStateOf(Color.Black)
        private set

    var brushSize by mutableFloatStateOf(8f) // in dp
        private set

    // when its on new lines get drawn in the canvas color so they kinda erase stuff
    var isErasing by mutableStateOf(false)
        private set

    fun updateBrushColor(color: Color) {
        brushColor = color
        // picking a color means you wanna draw again so the eraser turns off
        isErasing = false
    }

    fun updateErasing(erasing: Boolean) {
        isErasing = erasing
    }

    fun updateBrushSize(size: Float) {
        brushSize = size
    }

    // a tap on its own just leaves a dot
    fun startLine(point: Offset) {
        val color = if (isErasing) CanvasColor else brushColor
        _lines.add(Line(points = listOf(point), color = color, width = brushSize.dp))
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
