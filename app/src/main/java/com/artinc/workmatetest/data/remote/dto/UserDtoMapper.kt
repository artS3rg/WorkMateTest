package com.artinc.workmatetest.data.remote.dto

import com.artinc.workmatetest.domain.model.User

fun UserResult.toDomain(): User {
    return User(
        id = login.uuid,
        gender = gender,
        title = name.title,
        firstName = name.first,
        lastName = name.last,
        email = email,
        phone = phone,
        cell = cell,
        picture = picture.large,
        nationality = nat,
        street = "${location.street.number} ${location.street.name}",
        city = location.city,
        state = location.state,
        country = location.country,
        postcode = location.postcode,
        dateOfBirth = dob.date,
        age = dob.age,
        registeredDate = registered.date,
        registeredAge = registered.age
    )
}

