package com.skif.app.data.mapper

import com.skif.app.data.local.entity.UserEntity
import com.skif.app.data.models.response.User
import com.skif.app.domain.model.DetailUserModel
import com.skif.app.domain.model.HomeUserModel

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = this.login.uuid,
        name = this.name.first,
        surname = this.name.last,
        imageUrl = this.picture.large,
        email = this.email,
        phone = this.phone,
        address = "${this.location.street.number} ${this.location.street.name}, ${this.location.city}",
        birthday = this.dob.date.substringBefore("T"),
        country = this.location.country
    )
}

fun UserEntity.toHomeModel(): HomeUserModel {
    return HomeUserModel(
        id = this.id,
        name = this.name,
        surname = this.surname,
        imageUrl = this.imageUrl
    )
}

fun UserEntity.toDetailModel(): DetailUserModel {
    return DetailUserModel(
        name = this.name,
        surname = this.surname,
        imageUrl = this.imageUrl,
        email = this.email,
        phone = this.phone,
        address = this.address,
        birthday = this.birthday,
        country = this.country
    )
}
