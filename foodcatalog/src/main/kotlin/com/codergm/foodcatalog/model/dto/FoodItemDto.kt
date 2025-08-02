package com.codergm.foodcatalog.model.dto

import java.math.BigDecimal

data class FoodItemDto(
    val id: Long,
    val restaurantId: Long,
    val item: String,
    val description: String?,
    val veg: Boolean,
    val price: BigDecimal,
    var quantity: Int = 0
)