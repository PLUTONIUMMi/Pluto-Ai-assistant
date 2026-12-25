package com.pluto.assistant.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.pluto.assistant.ui.screens.ChatScreen
import com.pluto.assistant.ui.screens.HomeScreen
import com.pluto.assistant.ui.screens.SettingsScreen

private enum class Page { HOME, CHAT, SETTINGS }

@Composable
fun PlutoApp() {
    var page by remember { mutableStateOf(Page.HOME) }
    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(page == Page.HOME, { page = Page.HOME },
                    icon = { Icon(Icons.Default.Home, null) }, label = { Text("Home") })
                NavigationBarItem(page == Page.CHAT, { page = Page.CHAT },
                    icon = { Icon(Icons.Default.Chat, null) }, label = { Text("Chat") })
                NavigationBarItem(page == Page.SETTINGS, { page = Page.SETTINGS },
                    icon = { Icon(Icons.Default.Settings, null) }, label = { Text("Settings") })
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        when (page) {
            Page.HOME -> HomeScreen(Modifier.padding(padding), onChat = { page = Page.CHAT })
            Page.CHAT -> ChatScreen(Modifier.padding(padding))
            Page.SETTINGS -> SettingsScreen(Modifier.padding(padding))
        }
    }
}
