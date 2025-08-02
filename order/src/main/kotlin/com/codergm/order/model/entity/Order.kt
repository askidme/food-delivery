package com.codergm.order.model.entity

import com.codergm.order.model.dto.FoodItemDto
import com.codergm.order.model.dto.RestaurantDto
import com.codergm.order.model.dto.UserDto
import org.springframework.data.mongodb.core.mapping.Document

@Document("order")
class Order(
    var id: Long,
    val foodItemList: List<FoodItemDto>,
    val restaurant: RestaurantDto,
    val user: UserDto
)