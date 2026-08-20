package com.example.demo_nightsafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.demo_nightsafe.navigation.NavGraph
import com.example.demo_nightsafe.ui.theme.Demo_NightsafeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Demo_NightsafeTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
