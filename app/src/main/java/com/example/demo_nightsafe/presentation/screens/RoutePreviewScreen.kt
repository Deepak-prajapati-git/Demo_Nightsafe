package com.example.demo_nightsafe.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.demo_nightsafe.domain.model.LocationPoint
import com.example.demo_nightsafe.domain.model.SafetyRoute
import com.example.demo_nightsafe.navigation.Screen
import com.example.demo_nightsafe.presentation.components.GlassContainer
import com.example.demo_nightsafe.presentation.viewmodel.RouteViewModel
import com.example.demo_nightsafe.ui.theme.SoftGold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoutePreviewScreen(
    navController: NavController,
    viewModel: RouteViewModel = hiltViewModel()
) {
    val routes by viewModel.routes.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchRoutes(
            origin = LocationPoint(0.0, 0.0),
            destination = LocationPoint(0.1, 0.1)
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Mock Map Background
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Map Route Preview", color = Color.White.copy(alpha = 0.2f), fontSize = 24.sp)
        }

        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .statusBarsPadding()
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White.copy(alpha = 0.1f))
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    "Select Route",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Route Options List (Glassmorphic)
            GlassContainer(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .heightIn(max = 400.dp),
                cornerRadius = 24.dp
            ) {
                LazyColumn(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(routes) { route ->
                        RouteOptionCard(
                            route = route,
                            onSelect = {
                                viewModel.selectRoute(route)
                                navController.navigate(Screen.ActiveNavigation.route)
                            }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.navigationBarsPadding().height(16.dp))
        }
    }
}

@Composable
fun RouteOptionCard(route: SafetyRoute, onSelect: () -> Unit) {
    Surface(
        onClick = onSelect,
        color = Color.White.copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(route.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    if (route.safetyScore > 80) {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(16.dp))
                    }
                }
                Text("${route.durationInMinutes} min • ${route.distanceInMeters / 1000.0} km", color = Color.White.copy(alpha = 0.6f))
                Spacer(modifier = Modifier.height(4.dp))
                Text(route.safetyExplanation, color = SoftGold, fontSize = 12.sp)
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    "${route.safetyScore}",
                    color = if (route.safetyScore > 80) Color(0xFF4CAF50) else SoftGold,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
                Text("Safety", color = Color.White.copy(alpha = 0.4f), fontSize = 10.sp)
            }
        }
    }
}
