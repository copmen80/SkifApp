package com.skif.app.data.repository

import com.skif.app.data.api.service.UserService
import com.skif.app.data.local.dao.UserDao
import com.skif.app.data.mapper.toDetailModel
import com.skif.app.data.mapper.toEntity
import com.skif.app.data.mapper.toHomeModel
import com.skif.app.domain.model.DetailUserModel
import com.skif.app.domain.model.HomeUserModel
import com.skif.app.domain.repository.UserRepository
import com.skif.app.util.network.ConnectionManager
import com.skif.app.util.network.DataResult
import com.skif.app.util.network.safeApiCall
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userService: UserService,
    private val userDao: UserDao,
    private val connectionManager: ConnectionManager
) : UserRepository {

    private var isFirstSync = true

    override suspend fun getUsers(): DataResult<List<HomeUserModel>> = safeApiCall {
        if (isFirstSync) {
            if (connectionManager.isOnline()) {
                userDao.clearAll()
            }
            isFirstSync = false
        }

        val localUsers = userDao.getAllUsers()
        
        if (localUsers.isEmpty() && connectionManager.isOnline()) {
            val response = userService.getUsers()
            val entities = response.results.map { it.toEntity() }
            userDao.insertUsers(entities)
            entities.map { it.toHomeModel() }
        } else {
            localUsers.map { it.toHomeModel() }
        }
    }

    override suspend fun getUserById(id: String): DataResult<DetailUserModel> = safeApiCall {
        val user = userDao.getUserById(id)
        user?.toDetailModel() ?: throw Exception("User not found in database")
    }
}
