package com.example.revup.data

import kotlinx.coroutines.flow.Flow

class MotorRepository(
    private val motorDao: MotorDao,
    private val userDao: UserDao
) {

    // Manajemen Data Motor
    fun getAllMotors(): Flow<List<MotorEntity>> = motorDao.getAllMotors()

    suspend fun insertMotor(motor: MotorEntity) {
        motorDao.insertMotor(motor)
    }

    suspend fun updateMotor(motor: MotorEntity) {
        motorDao.updateMotor(motor)
    }

    suspend fun deleteMotor(motor: MotorEntity) {
        motorDao.deleteMotor(motor)
    }

    // Manajemen Data Pengguna (Auth)
    suspend fun register(user: UserEntity) {
        userDao.registerUser(user)
    }

    suspend fun login(email: String, psw: String): UserEntity? {
        return userDao.loginUser(email, psw)
    }
}