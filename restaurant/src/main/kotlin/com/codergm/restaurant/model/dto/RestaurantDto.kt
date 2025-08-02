package com.codergm.restaurant.model.dto

data class RestaurantDto(
    var id: Long? = null,
    val name: String,
    val address: String,
    val city: String,
    val description: String?,
)