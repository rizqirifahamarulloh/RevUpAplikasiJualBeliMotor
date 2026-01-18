package com.example.revup.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavHostController,
    viewModel: MotorViewModel,
    motorId: Int
) {
    val motors by viewModel.allMotors.collectAsState()
    val motor = motors.find { it.id == motorId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Motor") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { paddingValues ->
        motor?.let { data ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = data.imageUri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth().height(300.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Rp ${data.price}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2962FF)
                    )
                    Text(
                        text = data.name,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Divider()
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Deskripsi", fontWeight = FontWeight.Bold)
                    Text(text = data.description, color = Color.Gray)

                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Lokasi", fontWeight = FontWeight.Bold)
                    Text(text = data.address)

                    Spacer(modifier = Modifier.height(16.dp))

                    Row {
                        Badge(containerColor = Color.LightGray) { Text(data.category) }
                        Spacer(modifier = Modifier.width(8.dp))
                        if (data.hasBpkb) Badge(containerColor = Color(0xFFE3F2FD)) { Text("BPKB") }
                        Spacer(modifier = Modifier.width(8.dp))
                        if (data.hasStnk) Badge(containerColor = Color(0xFFE3F2FD)) { Text("STNK") }
                    }
                }
            }
        }
    }
}