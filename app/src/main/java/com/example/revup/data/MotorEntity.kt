package com.example.revup.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "motor_table")
data class MotorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Long,
    val category: String,
    val condition: String,
    val imageUri: String,
    val description: String,
    val address: String,
    val hasBpkb: Boolean,
    val hasStnk: Boolean
)