package com.example.revup.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Sell : Screen("sell_screen")

    object Edit : Screen("edit_screen/{motorId}") {
        fun createRoute(motorId: Int) = "edit_screen/$motorId"
    }

    // Pastikan string ini "detail_screen/{motorId}"
    object Detail : Screen("detail_screen/{motorId}") {
        fun createRoute(motorId: Int) = "detail_screen/$motorId"
    }
}