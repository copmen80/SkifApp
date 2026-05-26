package com.skif.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val name: String,
    val surname: String,
    val imageUrl: String,
    val email: String,
    val phone: String,
    val address: String,
    val birthday: String,
    val country: String
)
