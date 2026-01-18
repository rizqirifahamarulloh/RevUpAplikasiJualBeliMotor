package com.example.revup.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.revup.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: MotorViewModel
) {
    // Menggunakan combinedMotors agar postingan dummy orang lain juga muncul
    val motors by viewModel.combinedMotors.collectAsState()

    // State untuk Search dan Filter
    var searchQuery by remember { mutableStateOf("") }
    val categories = listOf("Semua", "Matic", "Sport", "Bebek", "Custom")
    var selectedCategory by remember { mutableStateOf("Semua") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "RevUp Marketplace",
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF2962FF)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.Sell.route)
                },
                containerColor = Color(0xFF2962FF),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Jual Motor")
            }
        },
        containerColor = Color(0xFFF5F5F5)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Search Bar Canggih
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                placeholder = { Text("Cari motor impian Anda...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    containerColor = Color.White,
                    focusedBorderColor = Color(0xFF2962FF)
                )
            )

            // Barisan Kategori Horizontal
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category },
                        label = { Text(category) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF2962FF),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Logika Filter untuk Feed
            val filteredMotors = motors.filter { motor ->
                val matchQuery = motor.name.contains(searchQuery, ignoreCase = true)
                val matchCategory = selectedCategory == "Semua" || motor.category == selectedCategory
                matchQuery && matchCategory
            }

            if (filteredMotors.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Motor tidak ditemukan", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(filteredMotors) { motor ->
                        MotorcycleItem(
                            motor = motor,
                            onItemClick = {
                                navController.navigate(Screen.Detail.createRoute(motor.id))
                            },
                            onEditClick = {
                                navController.navigate(Screen.Edit.createRoute(motor.id))
                            },
                            onDeleteClick = { viewModel.deleteMotor(motor) }
                        )
                    }
                }
            }
        }
    }
}