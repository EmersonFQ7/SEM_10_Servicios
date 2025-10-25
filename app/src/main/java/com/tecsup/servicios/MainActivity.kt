package com.tecsup.servicios

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tecsup.servicios.screen.UserListScreen
import com.tecsup.servicios.ui.theme.ServiciosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ServiciosTheme {
                UserListScreen()
            }
        }
    }
}