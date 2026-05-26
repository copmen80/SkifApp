package com.skif.app.domain.usecase

import com.skif.app.domain.model.DetailUserModel
import com.skif.app.domain.repository.UserRepository
import com.skif.app.util.network.DataResult
import javax.inject.Inject

class GetUserDetailsUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(id: String): DataResult<DetailUserModel> {
        return userRepository.getUserById(id)
    }
}
