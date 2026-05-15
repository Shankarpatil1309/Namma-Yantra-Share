package com.example.yantra.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Home : Screen("home")
    object Details : Screen("details/{machineId}") {
        fun createRoute(machineId: String) = "details/$machineId"
    }
    object Booking : Screen("booking/{machineId}") {
        fun createRoute(machineId: String) = "booking/$machineId"
    }
    object OwnerDashboard : Screen("owner_dashboard")
    object Profile : Screen("profile")
    object BookingHistory : Screen("booking_history")
}
