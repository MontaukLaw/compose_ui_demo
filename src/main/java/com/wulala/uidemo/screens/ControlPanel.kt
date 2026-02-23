package com.wulala.uidemo.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ControlPanel() {

    var selectedChannel by remember { mutableStateOf("CH1") }
    var enabled by remember { mutableStateOf(true) }
    var gain by remember { mutableStateOf(0.5f) }
    var textValue by remember { mutableStateOf("1000") }
    var expanded by remember { mutableStateOf(false) }
    var range by remember { mutableStateOf("1V") }

    val ranges = listOf("100mV", "500mV", "1V", "5V")
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFF1E1E1E))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        CompositionLocalProvider(
            LocalContentColor provides Color(0xFFE0E0E0)
        ) {

            Text("Control", style = MaterialTheme.typography.titleLarge)

            Divider()

            // ---------- Radio ----------
            Text("Channel")

            listOf("CH1", "CH2", "CH3").forEach { ch ->

                Row(verticalAlignment = Alignment.CenterVertically) {

                    RadioButton(
                        selected = selectedChannel == ch,
                        onClick = { selectedChannel = ch }
                    )

                    Text(ch)
                }
            }

            HorizontalDivider()

            // ---------- Switch ----------
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Enable Output")
                Switch(
                    checked = enabled,
                    onCheckedChange = { enabled = it }
                )
            }

            HorizontalDivider()

            // ---------- Text Input ----------
            Text("Frequency (Hz)")

            OutlinedTextField(
                value = textValue,
                onValueChange = { textValue = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // ---------- Dropdown ----------
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                OutlinedTextField(
                    value = range,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Voltage Range") },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {

                    ranges.forEach {

                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                range = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            HorizontalDivider()

            // ---------- Slider ----------
            Text("Gain")

            Slider(
                value = gain,
                onValueChange = { gain = it }
            )

            Text("Gain: ${(gain * 10).toInt()} x")

            HorizontalDivider()

            // ---------- Buttons ----------
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Start")
                }

                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Stop")
                }
            }

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Single Trigger")
            }

            HorizontalDivider()

            // ---------- Progress ----------
            Text("Buffer")

            LinearProgressIndicator(
                progress = 0.6f,
                modifier = Modifier.fillMaxWidth()
            )

            HorizontalDivider()

            // ---------- Status ----------
            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(Color(0xFF4CAF50), shape = CircleShape)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("BLE Connected")
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                "FW v1.0.2",
                color = Color(0xFF9E9E9E),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
