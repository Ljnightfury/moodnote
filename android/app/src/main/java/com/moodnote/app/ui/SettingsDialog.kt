package com.moodnote.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SettingsDialog(
    currentApiKey: String,
    autoAiEnabled: Boolean,
    onDismiss: () -> Unit,
    onSave: (apiKey: String, autoAi: Boolean) -> Unit
) {
    var apiKey by remember { mutableStateOf(currentApiKey) }
    var autoAi by remember { mutableStateOf(autoAiEnabled) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("AI Emotion Settings", fontWeight = FontWeight.SemiBold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    "Moodnote always works offline with its built-in On-device AI. " +
                        "Add a free Gemini API key to unlock deeper emotion understanding, " +
                        "custom per-note theme colors, and personalized advice.",
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp
                )
                OutlinedTextField(
                    value = apiKey,
                    onValueChange = { apiKey = it },
                    label = { Text("Gemini API Key (optional)") },
                    placeholder = { Text("AIza...") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )
                Text(
                    "Stored privately on this phone only. Get a free key at aistudio.google.com/apikey.",
                    fontSize = 11.5.sp
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Auto-switch theme while typing", fontSize = 13.sp)
                    Switch(checked = autoAi, onCheckedChange = { autoAi = it })
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onSave(apiKey.trim(), autoAi) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
