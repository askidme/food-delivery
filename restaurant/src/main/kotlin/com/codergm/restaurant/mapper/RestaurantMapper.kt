package com.codergm.restaurant.mapper

import com.codergm.restaurant.model.dto.RestaurantDto
import com.codergm.restaurant.model.entity.Restaurant

fun Restaurant.toDto(): RestaurantDto =
    RestaurantDto(
        id = id,
        name = name,
        description = description,
        city = city,
        address = address
    )

fun RestaurantDto.toEntity(): Restaurant =
    Restaurant(
        id = id,
        name = name,
        description = description,
        city = city,
        address = address
    )