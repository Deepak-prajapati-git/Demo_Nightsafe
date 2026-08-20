package com.example.demo_nightsafe.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import androidx.compose.foundation.clickable
import com.example.demo_nightsafe.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Safety Preferences", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            
            ListItem(
                headlineContent = { Text("Safety-First Routing") },
                supportingContent = { Text("Always prioritize well-lit paths") },
                trailingContent = { Switch(checked = true, onCheckedChange = {}) }
            )
            
            ListItem(
                headlineContent = { Text("Deviation Alerts") },
                supportingContent = { Text("Notify contacts if I go off-path") },
                trailingContent = { Switch(checked = true, onCheckedChange = {}) }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Emergency Check-In", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            
            ListItem(
                headlineContent = { Text("Countdown Duration") },
                supportingContent = { Text("90 seconds") },
                modifier = Modifier.clickable { /* Change duration */ }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Account", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(16.dp))
            
            ListItem(
                headlineContent = { Text("View Profile") },
                modifier = Modifier.clickable { navController.navigate(Screen.Profile.route) }
            )
        }
    }
}
