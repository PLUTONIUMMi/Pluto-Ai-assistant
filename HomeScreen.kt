package com.pluto.assistant.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onChat: () -> Unit) {
    Column(
        modifier.fillMaxSize().padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("PLUTO AI", style = MaterialTheme.typography.headlineSmall)
                Text("PERSONAL INTELLIGENCE SYSTEM", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary)
            }
            AssistChip(onClick = {}, label = { Text("DEMO MODE") })
        }
        Spacer(Modifier.height(54.dp))
        Box(
            Modifier.size(210.dp).clip(CircleShape)
                .background(Brush.radialGradient(listOf(
                    MaterialTheme.colorScheme.primary.copy(alpha = .32f),
                    MaterialTheme.colorScheme.secondary.copy(alpha = .12f),
                    MaterialTheme.colorScheme.background
                ))),
            contentAlignment = Alignment.Center
        ) {
            Box(Modifier.size(142.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface),
                contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Mic, null, tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(54.dp))
            }
        }
        Spacer(Modifier.height(28.dp))
        Text("Good day.", style = MaterialTheme.typography.headlineMedium)
        Text("PLUTO is standing by.", color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f))
        Spacer(Modifier.height(34.dp))
        Button(onClick = onChat, modifier = Modifier.fillMaxWidth().height(54.dp)) {
            Text("START CONVERSATION")
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Default.ArrowForward, null)
        }
        Spacer(Modifier.height(22.dp))
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(18.dp)) {
                Text("SYSTEM STATUS", color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge)
                Spacer(Modifier.height(10.dp))
                StatusLine("Interface", "ONLINE")
                StatusLine("Voice input", "READY — PERMISSION REQUIRED")
                StatusLine("AI connection", "NOT CONNECTED")
                StatusLine("Memory", "LOCAL DEMO")
            }
        }
        Spacer(Modifier.weight(1f))
        Text("PLUTO • Built for useful, permission-based assistance",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = .5f))
    }
}

@Composable
private fun StatusLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = MaterialTheme.colorScheme.onSurface.copy(alpha = .7f))
        Text(value, style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary)
    }
}
