package com.codergm.foodcatalog.model.dto

data class FoodCatalogPageDto(
    val foodItemList: List<FoodItemDto>,
    val restaurant: RestaurantDto
)