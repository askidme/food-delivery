package com.codergm.order.mapper

import com.codergm.order.model.dto.OrderDto
import com.codergm.order.model.entity.Order

fun Order.toDto(): OrderDto =
    OrderDto(
        id = id,
        foodItemList = foodItemList,
        restaurant = restaurant,
        user = user
    )