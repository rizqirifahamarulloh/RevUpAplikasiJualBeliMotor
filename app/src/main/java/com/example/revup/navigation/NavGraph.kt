package com.example.revup.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.revup.ui.*

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: MotorViewModel
) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        // --- AUTH MODULE ---
        composable("splash") {
            SplashScreen(navController)
        }
        composable("onboarding") {
            OnboardingScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("register") {
            RegisterScreen(navController)
        }

        // --- MAIN MODULE ---
        // Pastikan rute ini terbaca sebagai "home" jika LoginScreen memanggil "home"
        composable("home") {
            HomeScreen(navController = navController, viewModel = viewModel)
        }

        composable("favorite") {
            FavoriteScreen(navController = navController, viewModel = viewModel)
        }

        // Gunakan string manual jika Screen.Sell.route bermasalah
        composable("sell") {
            SellScreen(navController = navController, viewModel = viewModel)
        }

        composable("activity") {
            ActivityScreen(navController)
        }

        composable("profile") {
            ProfileScreen(navController)
        }

        // --- OTHER SCREENS ---
        composable(
            route = "edit/{motorId}",
            arguments = listOf(navArgument("motorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val motorId = backStackEntry.arguments?.getInt("motorId") ?: 0
            EditScreen(
                navController = navController,
                viewModel = viewModel,
                motorId = motorId
            )
        }

        composable(
            route = Screen.Detail.route, // Ini akan terbaca sebagai "detail_screen/{motorId}"
            arguments = listOf(navArgument("motorId") { type = NavType.IntType })
        ) { backStackEntry ->
            val motorId = backStackEntry.arguments?.getInt("motorId") ?: 0
            DetailScreen(
                navController = navController,
                viewModel = viewModel,
                motorId = motorId
            )
        }
    }
}