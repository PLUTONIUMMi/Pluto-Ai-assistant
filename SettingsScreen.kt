package com.pluto.assistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var spokenReplies by remember { mutableStateOf(true) }
    var assistantName by remember { mutableStateOf("PLUTO") }
    Column(modifier.fillMaxSize().padding(22.dp)) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(20.dp))
        Text("ASSISTANT IDENTITY", color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge)
        OutlinedTextField(assistantName, { assistantName = it },
            Modifier.fillMaxWidth(), label = { Text("Assistant name") }, singleLine = true)
        Spacer(Modifier.height(20.dp))
        Text("VOICE", color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge)
        SwitchRow("Spoken replies", spokenReplies) { spokenReplies = it }
        ListItem(headlineContent = { Text("Speech locale") },
            supportingContent = { Text("English (United Kingdom) — device voice availability varies") })
        Spacer(Modifier.height(16.dp))
        Text("PRIVACY", color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.labelLarge)
        Text("Microphone access is requested only when you use voice input. " +
            "Online AI, notification access and file operations are not enabled in this starter build.",
            style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(20.dp))
        Text("VERSION 1.0.0 • STARTER BUILD",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .55f))
    }
}

@Composable
private fun SwitchRow(label: String, checked: Boolean, onChecked: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Switch(checked, onCheckedChange = onChecked)
    }
}
