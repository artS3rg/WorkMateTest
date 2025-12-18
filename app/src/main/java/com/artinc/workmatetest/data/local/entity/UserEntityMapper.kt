package com.artinc.workmatetest.data.local.entity

import com.artinc.workmatetest.domain.model.User

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        gender = gender,
        title = title,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phone = phone,
        cell = cell,
        picture = picture,
        nationality = nationality,
        street = street,
        city = city,
        state = state,
        country = country,
        postcode = postcode,
        dateOfBirth = dateOfBirth,
        age = age,
        registeredDate = registeredDate,
        registeredAge = registeredAge
    )
}

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        gender = gender,
        title = title,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phone = phone,
        cell = cell,
        picture = picture,
        nationality = nationality,
        street = street,
        city = city,
        state = state,
        country = country,
        postcode = postcode,
        dateOfBirth = dateOfBirth,
        age = age,
        registeredDate = registeredDate,
        registeredAge = registeredAge
    )
}

