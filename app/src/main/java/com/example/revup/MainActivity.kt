package com.example.revup

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.revup.navigation.NavGraph
import com.example.revup.navigation.Screen
import com.example.revup.ui.BottomBar
import com.example.revup.ui.MotorViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val motorViewModel: MotorViewModel = viewModel(factory = MotorViewModel.Factory)

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            Scaffold(
                bottomBar = {
                    // Daftar rute yang diizinkan menampilkan bar navigasi bawah
                    val mainScreens = listOf(
                        Screen.Home.route,
                        Screen.Sell.route,
                        "favorite",
                        "activity",
                        "profile"
                    )

                    // BottomBar hanya muncul jika user sudah masuk ke area Main Module
                    if (currentRoute in mainScreens) {
                        BottomBar(navController)
                    }
                }
            ) { paddingValues ->
                Box(modifier = Modifier.padding(paddingValues)) {
                    NavGraph(
                        navController = navController,
                        viewModel = motorViewModel
                    )
                }
            }
        }
    }
}