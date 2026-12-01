package com.example.doodle

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.doodle.ui.theme.DoodleTheme

// the eraser paints with this so it has to match the background
val CanvasColor = Color.White

@Composable
fun DrawingCanvas(
    lines: List<Line>,
    onStartLine: (Offset) -> Unit,
    onExtendLine: (Offset) -> Unit,
    modifier: Modifier = Modifier,
) {
    Canvas(
        modifier = modifier
            // drags keep going even off the edge so this stops lines from spilling over the tool panel
            .clip(RectangleShape)
            .background(CanvasColor)
            // taps and drags need their own pointerInputs bc one detector blocks anything after it
            .pointerInput(onStartLine) {
                detectTapGestures { offset -> onStartLine(offset) }
            }
            .pointerInput(onStartLine, onExtendLine) {
                detectDragGestures(
                    onDragStart = { offset -> onStartLine(offset) },
                    onDrag = { change, _ ->
                        change.consume()
                        onExtendLine(change.position)
                    },
                )
            }
    ) {
        // reading lines here in the draw phase means a new point just redraws the canvas and doesnt recompose
        lines.forEach { line ->
            val widthPx = line.width.toPx()
            if (line.points.size == 1) {
                drawCircle(color = line.color, radius = widthPx / 2, center = line.points.first())
            } else {
                val path = Path()
                path.moveTo(line.points.first().x, line.points.first().y)
                line.points.drop(1).forEach { point -> path.lineTo(point.x, point.y) }
                drawPath(
                    path = path,
                    color = line.color,
                    // round ends and corners or else thick lines look jagged
                    style = Stroke(width = widthPx, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
        }
    }
}

@Preview
@Composable
fun PreviewDrawingCanvas() {
    DoodleTheme {
        DrawingCanvas(
            lines = listOf(
                Line(
                    points = listOf(Offset(50f, 50f), Offset(250f, 150f), Offset(100f, 300f)),
                    color = Color.Blue,
                    width = 8.dp,
                ),
                Line(points = listOf(Offset(300f, 300f)), color = Color.Red, width = 20.dp),
            ),
            onStartLine = {},
            onExtendLine = {},
            modifier = Modifier.fillMaxSize(),
        )
    }
}
