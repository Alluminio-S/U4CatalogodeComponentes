package com.example.u4navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.u4navegacion.navigation.AppNavigation
import com.example.u4navegacion.ui.theme.U4NavegacionTheme

// IA generated: Main Activity that sets the content using the app's navigation host
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            U4NavegacionTheme {
                // IA generated: Calling the navigation host to manage screens
                AppNavigation()
            }
        }
    }
}
