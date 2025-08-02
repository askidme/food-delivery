package com.codergm.foodcatalog.mapper

import com.codergm.foodcatalog.model.dto.FoodItemDto
import com.codergm.foodcatalog.model.entity.FoodItem

fun FoodItem.toDto(): FoodItemDto =
    FoodItemDto(
        id = id,
        restaurantId = restaurantId,
        item = item,
        description = description,
        veg = veg,
        price = price,
        quantity = quantity
    )

fun FoodItemDto.toEntity(): FoodItem =
    FoodItem(
        id = id,
        restaurantId = restaurantId,
        item = item,
        description = description,
        veg = veg,
        price = price,
        quantity = quantity
    )