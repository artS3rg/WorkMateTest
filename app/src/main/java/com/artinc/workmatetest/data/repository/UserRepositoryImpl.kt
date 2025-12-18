package com.artinc.workmatetest.data.repository

import com.artinc.workmatetest.data.local.dao.UserDao
import com.artinc.workmatetest.data.local.entity.toDomain
import com.artinc.workmatetest.data.local.entity.toEntity
import com.artinc.workmatetest.data.remote.api.RandomUserApi
import com.artinc.workmatetest.data.remote.dto.toDomain
import com.artinc.workmatetest.domain.model.User
import com.artinc.workmatetest.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: RandomUserApi,
    private val dao: UserDao
) : UserRepository {
    
    override suspend fun getRandomUser(gender: String?, nationality: String?): Result<User> {
        return try {
            val response = api.getRandomUser(gender, nationality)
            if (response.results.isNotEmpty()) {
                val user = response.results[0].toDomain()
                Result.success(user)
            } else {
                Result.failure(Exception("No user data received"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getAllUsers(): Flow<List<User>> {
        return dao.getAllUsers().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun saveUser(user: User) {
        dao.insertUser(user.toEntity())
    }
    
    override suspend fun deleteUser(user: User) {
        dao.deleteUser(user.id)
    }
    
    override suspend fun getUserById(id: String): User? {
        return dao.getUserById(id)?.toDomain()
    }
}

