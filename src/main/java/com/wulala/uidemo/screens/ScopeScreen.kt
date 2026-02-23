package com.wulala.uidemo.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.wulala.uidemo.ui.panel.IndustrialControlPanel
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

// ---------- THEME ----------

private val DarkColors = darkColorScheme(
    primary = Color(0xFF3B82F6),
    secondary = Color(0xFF00E5FF),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E),
    onBackground = Color(0xFFE0E0E0),
    onSurface = Color(0xFFE0E0E0)
)

@Composable
fun ScopeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        content = content
    )
}

// ---------- MAIN SCREEN ----------

@Composable
fun ScopeScreen() {

    ScopeTheme {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {

            // LEFT 75% Wave
            Box(
                modifier = Modifier
                    .weight(0.75f)
                    .fillMaxHeight()
            ) {
                WaveformView()
            }

            // RIGHT 25% Controls
            Box(
                modifier = Modifier
                    .weight(0.25f)
                    .fillMaxHeight()
            ) {
                IndustrialControlPanel()
                // ControlPanel()
            }
        }
    }
}

// ---------- WAVEFORM VIEW ----------

@Composable
fun WaveformView() {

    var phase by remember { mutableStateOf(0f) }

    // Fake data update loop
    LaunchedEffect(Unit) {
        while (true) {
            phase += 0.1f
            delay(30)
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(12.dp)
    ) {

        val width = size.width
        val height = size.height

        // -------- GRID --------
        val gridColor = Color(0xFF2F2F2F)

        val verticalLines = 10
        val horizontalLines = 8

        for (i in 0..verticalLines) {
            val x = width / verticalLines * i
            drawLine(
                gridColor,
                Offset(x, 0f),
                Offset(x, height),
                1f
            )
        }

        for (i in 0..horizontalLines) {
            val y = height / horizontalLines * i
            drawLine(
                gridColor,
                Offset(0f, y),
                Offset(width, y),
                1f
            )
        }

        // -------- WAVE --------
        val points = 200
        val step = width / points

        fun drawChannel(color: Color, amp: Float, freq: Float) {

            var prev = Offset.Zero

            for (i in 0 until points) {

                val x = i * step

                val yValue =
                    sin((i * freq + phase)).toFloat() * amp +
                            Random.nextFloat() * 5f

                val y = height / 2 - yValue

                val current = Offset(x, y)

                if (i > 0) {
                    drawLine(
                        color = color,
                        start = prev,
                        end = current,
                        strokeWidth = 3f,
                        cap = StrokeCap.Round
                    )
                }

                prev = current
            }
        }

        // Multi channel colors (oscilloscope style)
        drawChannel(Color(0xFF00E5FF), 120f, 0.05f)
        drawChannel(Color(0xFFFFD600), 80f, 0.08f)
    }
}
