package com.example.demo_nightsafe.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Search : Screen("search")
    object RoutePreview : Screen("route_preview")
    object ActiveNavigation : Screen("active_navigation")
    object EmergencyCheckIn : Screen("emergency_check_in")
    object TrustedContacts : Screen("trusted_contacts")
    object Settings : Screen("settings")
    object Profile : Screen("profile")
}
