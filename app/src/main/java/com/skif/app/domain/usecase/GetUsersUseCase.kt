package com.skif.app.domain.usecase

import com.skif.app.domain.model.HomeUserModel
import com.skif.app.domain.repository.UserRepository
import com.skif.app.util.network.DataResult
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): DataResult<List<HomeUserModel>> {
        return userRepository.getUsers()
    }
}
