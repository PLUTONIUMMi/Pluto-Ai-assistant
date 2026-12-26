package com.pluto.assistant.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.pluto.assistant.data.AssistantRepository
import com.pluto.assistant.voice.SpeechController
import com.pluto.assistant.voice.TtsController
import kotlinx.coroutines.launch

private data class ChatMessage(val text: String, val fromUser: Boolean)

@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val repository = remember { AssistantRepository() }
    val tts = remember { TtsController(context) }
    val scope = rememberCoroutineScope()
    var messages by remember { mutableStateOf(listOf(
        ChatMessage("PLUTO systems ready. This is the local demonstration mode. How may I assist?", false)
    )) }
    var input by remember { mutableStateOf("") }
    var voiceStatus by remember { mutableStateOf("Text and voice input available") }
    var pendingVoice by remember { mutableStateOf(false) }

    val speech = remember {
        SpeechController(context,
            onResult = { result ->
                input = result
                voiceStatus = if (result.isBlank()) "No speech detected" else "Speech captured"
            },
            onError = { voiceStatus = it }
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) speech.start() else voiceStatus = "Microphone permission was not granted."
    }

    fun sendMessage(raw: String) {
        val message = raw.trim()
        if (message.isEmpty()) return
        messages = messages + ChatMessage(message, true)
        input = ""
        scope.launch {
            val answer = repository.reply(message)
            messages = messages + ChatMessage(answer, false)
            tts.speak(answer)
        }
    }

    DisposableEffect(Unit) {
        onDispose { speech.destroy(); tts.destroy() }
    }

    Column(modifier.fillMaxSize().padding(16.dp)) {
        Text("Conversation", style = MaterialTheme.typography.headlineSmall)
        Text(voiceStatus, style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(12.dp))
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(messages) { message ->
                Row(Modifier.fillMaxWidth(),
                    horizontalArrangement = if (message.fromUser) Arrangement.End else Arrangement.Start) {
                    Surface(
                        color = if (message.fromUser) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.widthIn(max = 310.dp)
                    ) {
                        Text(message.text, Modifier.padding(14.dp),
                            color = if (message.fromUser) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurface)
                    }
                }
            }
        }
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(input, { input = it }, Modifier.weight(1f),
                placeholder = { Text("Ask PLUTO…") }, maxLines = 4)
            IconButton(onClick = {
                val granted = ContextCompat.checkSelfPermission(
                    context, Manifest.permission.RECORD_AUDIO
                ) == PackageManager.PERMISSION_GRANTED
                if (granted) speech.start()
                else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }) { Icon(Icons.Default.Mic, contentDescription = "Speak") }
            IconButton(onClick = { sendMessage(input) }) {
                Icon(Icons.Default.Send, contentDescription = "Send")
            }
        }
    }
}
