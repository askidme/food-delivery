package com.codergm.order.model.dto

class OrderDto(
    var id: Long,
    val foodItemList: List<FoodItemDto>,
    val restaurant: RestaurantDto,
    val user: UserDto
)