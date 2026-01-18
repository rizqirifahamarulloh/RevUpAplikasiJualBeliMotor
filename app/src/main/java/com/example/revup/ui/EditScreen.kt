package com.example.revup.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    navController: NavHostController,
    viewModel: MotorViewModel,
    motorId: Int
) {
    val allMotors by viewModel.allMotors.collectAsState()
    val motor = allMotors.find { it.id == motorId }

    // State untuk menampung data lama dan perubahan baru
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Matic") }
    var condition by remember { mutableStateOf("Bekas") }
    var description by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("A - Aceh") }
    var hasBpkb by remember { mutableStateOf(false) }
    var hasStnk by remember { mutableStateOf(false) }
    var imageUriString by remember { mutableStateOf("") }

    // Mengisi data awal saat motor ditemukan
    LaunchedEffect(motor) {
        motor?.let {
            name = it.name
            price = it.price.toString()
            category = it.category
            condition = it.condition
            description = it.description
            address = it.address
            hasBpkb = it.hasBpkb
            hasStnk = it.hasStnk
            imageUriString = it.imageUri
        }
    }

    val categories = listOf("Matic", "Sport", "Bebek", "Custom")
    val addresses = listOf("A - Aceh", "B - Banten", "D - Jabar", "L - Jatim", "N - Malang")

    var categoryExpanded by remember { mutableStateOf(false) }
    var addressExpanded by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { imageUriString = it.toString() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Iklan Motor", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { paddingValues ->
        if (motor == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Update Gambar
                Button(
                    onClick = { launcher.launch("image/*") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(if (imageUriString.isEmpty()) "Ganti Gambar Motor" else "Gambar Berhasil Diperbarui")
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama Motor") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Harga (Rp)") },
                    modifier = Modifier.fillMaxWidth()
                )

                // TextArea untuk Deskripsi
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Deskripsi") },
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    maxLines = 5
                )

                // Dropdown Kategori
                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = !categoryExpanded }
                ) {
                    OutlinedTextField(
                        value = category,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Kategori") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = categoryExpanded,
                        onDismissRequest = { categoryExpanded = false }
                    ) {
                        categories.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    category = option
                                    categoryExpanded = false
                                }
                            )
                        }
                    }
                }

                // Dropdown Alamat
                ExposedDropdownMenuBox(
                    expanded = addressExpanded,
                    onExpandedChange = { addressExpanded = !addressExpanded }
                ) {
                    OutlinedTextField(
                        value = address,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Alamat (Wilayah)") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = addressExpanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = addressExpanded,
                        onDismissRequest = { addressExpanded = false }
                    ) {
                        addresses.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    address = option
                                    addressExpanded = false
                                }
                            )
                        }
                    }
                }

                Text("Kondisi", fontWeight = FontWeight.Bold)
                Row {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = condition == "Baru", onClick = { condition = "Baru" })
                        Text("Baru")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(selected = condition == "Bekas", onClick = { condition = "Bekas" })
                        Text("Bekas")
                    }
                }

                // Checkbox Kelengkapan Surat
                Text("Kelengkapan Surat", fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = hasBpkb, onCheckedChange = { hasBpkb = it })
                    Text("BPKB")
                    Spacer(modifier = Modifier.width(16.dp))
                    Checkbox(checked = hasStnk, onCheckedChange = { hasStnk = it })
                    Text("STNK")
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        val updatedMotor = motor.copy(
                            name = name,
                            price = price.toLongOrNull() ?: 0L,
                            category = category,
                            condition = condition,
                            description = description,
                            address = address,
                            hasBpkb = hasBpkb,
                            hasStnk = hasStnk,
                            imageUri = imageUriString
                        )
                        viewModel.updateMotor(updatedMotor)
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2962FF)),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Simpan Perubahan", color = Color.White)
                }
            }
        }
    }
}