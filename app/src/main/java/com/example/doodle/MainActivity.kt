package com.example.doodle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.doodle.ui.theme.DoodleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DoodleTheme {
                DoodleApp()
            }
        }
    }
}

// grabs the viewmodel and wires everything up so state goes down and events come back up
@Composable
fun DoodleApp(doodleViewModel: DoodleViewModel = viewModel()) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            ToolPanel(
                brushSize = doodleViewModel.brushSize,
                onBrushSizeChange = doodleViewModel::updateBrushSize,
                brushColor = doodleViewModel.brushColor,
                onBrushColorChange = doodleViewModel::updateBrushColor,
                recentColors = doodleViewModel.recentColors,
                isErasing = doodleViewModel.isErasing,
                onErasingChange = doodleViewModel::updateErasing,
                canUndo = doodleViewModel.canUndo,
                onUndo = doodleViewModel::undo,
                onClear = doodleViewModel::clearCanvas,
                modifier = Modifier.fillMaxWidth(),
            )
            // fillMaxSize here just takes whatever space is left under the panel
            DrawingCanvas(
                lines = doodleViewModel.lines,
                onStartLine = doodleViewModel::startLine,
                onExtendLine = doodleViewModel::extendLine,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
