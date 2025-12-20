package com.example.app.data.repository

import com.example.app.data.db.UserDao
import com.example.app.data.models.User
import javax.inject.Inject

class UserRepository @Inject constructor(private val userDao: UserDao) {
    suspend fun registerUser(user: User): Result<Unit> {
        return try {
            val existingUser = userDao.getUserByUsername(user.username)
            if (existingUser != null) {
                Result.failure(Exception("Username already exists"))
            } else {
                userDao.insert(user)
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(username: String, passwordHash: String): Result<User> {
        val user = userDao.getUserByUsername(username)
        return if (user != null && user.passwordHash == passwordHash) {
            Result.success(user)
        } else {
            Result.failure(Exception("Invalid username or password"))
        }
    }
}
