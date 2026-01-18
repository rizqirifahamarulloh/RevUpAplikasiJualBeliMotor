package com.example.revup.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.revup.data.AppDatabase
import com.example.revup.data.MotorEntity
import com.example.revup.data.MotorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MotorViewModel(private val repository: MotorRepository) : ViewModel() {

    // Data Dummy untuk simulasi postingan orang lain di Marketplace
    private val dummyMotors = listOf(
        MotorEntity(
            id = 1001,
            name = "Kawasaki Ninja ZX-25R",
            price = 105000000,
            category = "Sport",
            condition = "Bekas",
            imageUri = "https://images.unsplash.com/photo-1568772585407-9361f9bf3a87",
            description = "Kondisi sangat mulus, jarang dipakai, KM rendah.",
            address = "B - Jakarta",
            hasBpkb = true,
            hasStnk = true
        ),
        MotorEntity(
            id = 1002,
            name = "Honda Vario 160",
            price = 26500000,
            category = "Matic",
            condition = "Baru",
            imageUri = "https://images.unsplash.com/photo-1622185135505-2d795003994a",
            description = "Ready stock semua warna, promo cicilan 0%.",
            address = "D - Jabar",
            hasBpkb = true,
            hasStnk = true
        ),
        MotorEntity(
            id = 1003,
            name = "Yamaha Fazzio Lux",
            price = 22000000,
            category = "Matic",
            condition = "Baru",
            imageUri = "https://images.unsplash.com/photo-1591637333184-19aa84b3e01f",
            description = "Desain klasik modern, irit bahan bakar.",
            address = "L - Jatim",
            hasBpkb = true,
            hasStnk = true
        ),
        MotorEntity(
            id = 1004,
            name = "Vespa Sprint S 150",
            price = 55000000,
            category = "Matic",
            condition = "Bekas",
            imageUri = "https://images.unsplash.com/photo-1449491026613-524df949d8a5",
            description = "Warna kuning favorit, servis rutin bengkel resmi.",
            address = "B - Banten",
            hasBpkb = true,
            hasStnk = true
        )
    )

    // Mengamati data list motor secara real-time dari database
    val allMotors: StateFlow<List<MotorEntity>> = repository.getAllMotors()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Aliran data gabungan (Data User + Data Dummy) untuk Feed Marketplace
    val combinedMotors: StateFlow<List<MotorEntity>> = repository.getAllMotors()
        .map { localMotors ->
            // Menggabungkan data inputan sendiri dengan data dummy orang lain
            (localMotors + dummyMotors).shuffled()
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = dummyMotors
        )

    fun saveMotor(
        name: String,
        price: String,
        category: String,
        condition: String,
        imageUri: String,
        description: String,
        address: String,
        hasBpkb: Boolean,
        hasStnk: Boolean
    ) {
        if (name.isBlank() || price.isBlank()) return

        viewModelScope.launch {
            val motor = MotorEntity(
                name = name,
                price = price.toLongOrNull() ?: 0L,
                category = category,
                condition = condition,
                imageUri = imageUri,
                description = description,
                address = address,
                hasBpkb = hasBpkb,
                hasStnk = hasStnk
            )
            repository.insertMotor(motor)
        }
    }

    fun updateMotor(motor: MotorEntity) {
        viewModelScope.launch { repository.updateMotor(motor) }
    }

    fun deleteMotor(motor: MotorEntity) {
        viewModelScope.launch { repository.deleteMotor(motor) }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as android.app.Application)
                val database = AppDatabase.getDatabase(application)
                val repository = MotorRepository(database.motorDao(), database.userDao())
                MotorViewModel(repository)
            }
        }
    }
}