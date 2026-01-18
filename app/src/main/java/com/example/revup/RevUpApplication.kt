package com.example.revup

import android.app.Application
import com.example.revup.data.AppDatabase
import com.example.revup.data.MotorRepository

class RevUpApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }

    // Perbarui baris ini agar menyertakan userDao()
    val repository by lazy {
        MotorRepository(database.motorDao(), database.userDao())
    }
}