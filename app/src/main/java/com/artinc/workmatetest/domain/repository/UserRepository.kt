package com.artinc.workmatetest.domain.repository

import com.artinc.workmatetest.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getRandomUser(gender: String?, nationality: String?): Result<User>
    fun getAllUsers(): Flow<List<User>>
    suspend fun saveUser(user: User)
    suspend fun deleteUser(user: User)
    suspend fun getUserById(id: String): User?
}

