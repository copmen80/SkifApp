package com.skif.app.data.api.service

import com.skif.app.data.models.response.UsersResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface UserService {
    @GET("api/")
    suspend fun getUsers(
        @Query("results") results: Int = 20
    ): UsersResponse
}
