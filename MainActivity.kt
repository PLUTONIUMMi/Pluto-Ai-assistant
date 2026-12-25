package com.pluto.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.pluto.assistant.ui.PlutoApp
import com.pluto.assistant.ui.theme.PlutoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlutoTheme { PlutoApp() }
        }
    }
}
