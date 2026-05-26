package com.skif.app.domain.repository

import com.skif.app.domain.model.DetailUserModel
import com.skif.app.domain.model.HomeUserModel
import com.skif.app.util.network.DataResult

interface UserRepository {
    suspend fun getUsers(): DataResult<List<HomeUserModel>>
    suspend fun getUserById(id: String): DataResult<DetailUserModel>
}

