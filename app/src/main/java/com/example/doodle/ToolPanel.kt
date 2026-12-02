package com.example.doodle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doodle.ui.theme.DoodleTheme
import kotlin.math.roundToInt

@Composable
fun ToolPanel(
    brushSize: Float,
    onBrushSizeChange: (Float) -> Unit,
    brushColor: Color,
    onBrushColorChange: (Color) -> Unit,
    recentColors: List<Color>,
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
            RgbColorPicker(
                color = brushColor,
                onColorChange = onBrushColorChange,
            )
            Spacer(modifier = Modifier.height(8.dp))
            RecentColors(colors = recentColors, onColorClick = onBrushColorChange)

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                // filter chips can be selected and deselected so it works as an on off switch
                FilterChip(
                    selected = isErasing,
                    onClick = { onErasingChange(!isErasing) },
                    label = { Text("Eraser") },
                )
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

@Composable
fun RgbColorPicker(
    color: Color,
    onColorChange: (Color) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(color)
                // outline so white still shows up against the panel
                .border(width = 1.dp, color = MaterialTheme.colorScheme.outline, shape = CircleShape)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            // copy() swaps out one channel and keeps the other two the same
            ColorChannelSlider(
                label = "R",
                value = color.red,
                tint = Color.Red,
                onValueChange = { onColorChange(color.copy(red = it)) },
            )
            ColorChannelSlider(
                label = "G",
                value = color.green,
                tint = Color.Green,
                onValueChange = { onColorChange(color.copy(green = it)) },
            )
            ColorChannelSlider(
                label = "B",
                value = color.blue,
                tint = Color.Blue,
                onValueChange = { onColorChange(color.copy(blue = it)) },
            )
        }
    }
}

@Composable
fun RecentColors(
    colors: List<Color>,
    onColorClick: (Color) -> Unit,
    modifier: Modifier = Modifier,
) {
    // fixed height even when its empty or else the canvas jumps down mid stroke the first time a color shows up
    Row(
        modifier = modifier.height(32.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        colors.forEach { color ->
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(color)
                    .border(width = 1.dp, color = MaterialTheme.colorScheme.outline, shape = CircleShape)
                    .clickable { onColorClick(color) }
            )
        }
    }
}

// compose colors store each channel as 0 to 1 but people know rgb as 0 to 255
// so the slider works in floats and only the label gets converted
@Composable
fun ColorChannelSlider(
    label: String,
    value: Float,
    tint: Color,
    onValueChange: (Float) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = label, modifier = Modifier.width(16.dp))
        Slider(
            value = value,
            onValueChange = onValueChange,
            colors = SliderDefaults.colors(thumbColor = tint, activeTrackColor = tint),
            modifier = Modifier.weight(1f),
        )
        // fixed width so the slider doesnt jump around when the number goes from 1 to 3 digits
        Text(
            text = (value * 255).roundToInt().toString(),
            textAlign = TextAlign.End,
            modifier = Modifier.width(36.dp),
        )
    }
}

@Preview
@Composable
fun PreviewToolPanel() {
    DoodleTheme {
        ToolPanel(
            brushSize = 8f,
            onBrushSizeChange = {},
            brushColor = Color(0xFF1E88E5),
            onBrushColorChange = {},
            recentColors = listOf(Color(0xFF1E88E5), Color.Black, Color(0xFFE53935)),
            isErasing = false,
            onErasingChange = {},
            canUndo = true,
            onUndo = {},
            onClear = {},
        )
    }
}
