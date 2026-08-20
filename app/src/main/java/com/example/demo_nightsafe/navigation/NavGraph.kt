package com.example.demo_nightsafe.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.demo_nightsafe.presentation.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Onboarding.route
    ) {
        composable(Screen.Onboarding.route) { OnboardingScreen(navController) }
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Search.route) { SearchScreen(navController) }
        composable(Screen.RoutePreview.route) { RoutePreviewScreen(navController) }
        composable(Screen.ActiveNavigation.route) { ActiveNavigationScreen(navController) }
        composable(Screen.EmergencyCheckIn.route) { EmergencyCheckInScreen(navController) }
        composable(Screen.TrustedContacts.route) { TrustedContactsScreen(navController) }
        composable(Screen.Settings.route) { SettingsScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController) }
    }
}
