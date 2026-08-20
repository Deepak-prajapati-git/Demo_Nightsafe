package com.example.demo_nightsafe.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.demo_nightsafe.navigation.Screen
import com.example.demo_nightsafe.presentation.components.GlassContainer
import com.example.demo_nightsafe.ui.theme.SoftGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActiveNavigationScreen(navController: NavController) {
    val sheetState = rememberModalBottomSheetState()
    var showSafetySheet by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Mocked Nav Map
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text("Real-time Navigation View", color = Color.White.copy(alpha = 0.1f), fontSize = 24.sp)
        }

        // Top Navigation Info (Glassmorphic)
        Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
            GlassContainer(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Shield, contentDescription = "Safe Route", tint = SoftGold, modifier = Modifier.size(32.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("200m • Turn left onto Safe Ave", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Continuous well-lit path", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                    }
                }
            }
        }

        // Bottom Controls (Glassmorphic)
        Column(modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding()) {
            GlassContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                cornerRadius = 24.dp
            ) {
                Row(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("15 min", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 28.sp)
                        Text("5.5 km • 11:45 PM", color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { showSafetySheet = true },
                            modifier = Modifier.background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                        ) {
                            Icon(Icons.Default.Shield, contentDescription = "Safety Info", tint = Color(0xFF4CAF50))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = { navController.popBackStack(Screen.Home.route, false) },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Exit")
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Exit")
                        }
                    }
                }
            }
        }

        if (showSafetySheet) {
            ModalBottomSheet(
                onDismissRequest = { showSafetySheet = false },
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(modifier = Modifier.padding(24.dp).fillMaxWidth()) {
                    Text("Safety Insights", color = SoftGold, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    SafetyInsightItem("Street Lighting", "100% lit by municipal lamps.")
                    SafetyInsightItem("Help Points", "Passes 1 Police Hub in 300m.")
                    SafetyInsightItem("Crowd Density", "Moderate activity reported.")
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun SafetyInsightItem(title: String, desc: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(title, color = Color.White, fontWeight = FontWeight.Bold)
        Text(desc, color = Color.White.copy(alpha = 0.7f))
    }
}
