package com.codergm.order.model.dto

data class OrderRequestDto(
    val userId: Long,
    val foodItemList: List<FoodItemDto>,
    val restaurant: RestaurantDto
)