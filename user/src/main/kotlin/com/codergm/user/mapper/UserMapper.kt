package com.codergm.user.mapper

import com.codergm.user.model.dto.UserDto
import com.codergm.user.model.entity.User

fun User.toDto(): UserDto =
    UserDto(
        id = id,
        username = username,
        password = password,
        address = address,
        city = city
    )

fun UserDto.toEntity(): User =
    User(
        id = id,
        username = username,
        password = password,
        address = address,
        city = city
    )