package com.codergm.order.mapper

import com.codergm.order.model.dto.OrderRequestDto
import com.codergm.order.model.entity.Order
import com.codergm.order.service.SequenceGenerator
import com.codergm.order.service.UserService

fun OrderRequestDto.toOrder(sequenceGenerator: SequenceGenerator, userService: UserService): Order =
    Order(
        id = sequenceGenerator.generateNextOrderId(),
        foodItemList = foodItemList,
        restaurant = restaurant,
        user = userService.findUserById(userId)
    )