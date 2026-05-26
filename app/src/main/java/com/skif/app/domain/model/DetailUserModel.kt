package com.skif.app.domain.model

data class DetailUserModel(
    val name: String,
    val surname: String,
    val imageUrl: String,
    val email: String,
    val phone: String,
    val address: String,
    val birthday: String,
    val country: String,
)