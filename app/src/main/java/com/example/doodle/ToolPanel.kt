package com.example.doodle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doodle.ui.theme.DoodleTheme
import kotlin.math.roundToInt

/** The colors the user can pick from. */
val BrushColors = listOf(
    Color.Black,
    Color.Gray,
    Color(0xFFE53935), // red
    Color(0xFFFB8C00), // orange
    Color(0xFFFDD835), // yellow
    Color(0xFF43A047), // green
    Color(0xFF1E88E5), // blue
    Color(0xFF8E24AA), // purple
    Color(0xFFD81B60), // pink
    Color(0xFF6D4C41), // brown
)

/**
 * Controls for the brush size, brush color and clearing the canvas.
 * Stateless: it shows the values it is given and reports changes through
 * the callbacks.
 */
@Composable
fun ToolPanel(
    brushSize: Float,
    onBrushSizeChange: (Float) -> Unit,
    brushColor: Color,
    onBrushColorChange: (Color) -> Unit,
    isErasing: Boolean,
    onErasingChange: (Boolean) -> Unit,
    canUndo: Boolean,
    onUndo: () -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(modifier = modifier, shadowElevation = 4.dp) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Brush size: ${brushSize.roundToInt()} dp",
                style = MaterialTheme.typography.titleSmall,
            )
            Slider(
                value = brushSize,
                onValueChange = onBrushSizeChange,
                valueRange = 2f..50f,
            )

            Text(text = "Brush color", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(BrushColors) { color ->
                    ColorSwatch(
                        color = color,
                        // While erasing, no color is highlighted.
                        selected = !isErasing && color == brushColor,
                        onClick = { onBrushColorChange(color) },
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // A filter chip can be selected or deselected, so it works as an on/off toggle.
                FilterChip(
                    selected = isErasing,
                    onClick = { onErasingChange(!isErasing) },
                    label = { Text("Eraser") },
                )
                // Secondary action, so it uses the outlined style.
                OutlinedButton(onClick = onUndo, enabled = canUndo) {
                    Text("Undo")
                }
                Button(onClick = onClear) {
                    Text("Clear canvas")
                }
            }
        }
    }
}

/** A round color button. The selected color gets a thick outline. */
@Composable
fun ColorSwatch(
    color: Color,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color)
            .border(
                width = if (selected) 4.dp else 1.dp,
                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                shape = CircleShape,
            )
            .selectable(selected = selected, onClick = onClick)
    )
}

@Preview
@Composable
fun PreviewToolPanel() {
    DoodleTheme {
        ToolPanel(
            brushSize = 8f,
            onBrushSizeChange = {},
            brushColor = Color.Black,
            onBrushColorChange = {},
            isErasing = false,
            onErasingChange = {},
            canUndo = true,
            onUndo = {},
            onClear = {},
        )
    }
}
