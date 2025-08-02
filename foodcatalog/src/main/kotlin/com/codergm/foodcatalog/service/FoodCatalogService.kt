package com.codergm.foodcatalog.service

import com.codergm.foodcatalog.model.dto.FoodCatalogPageDto
import org.springframework.stereotype.Service

@Service
class FoodCatalogService(
    private val foodItemService: FoodItemService,
    private val restaurantService: RestaurantService
) {

    fun fetchFoodCatalogPageDetails(restaurantId: Long): FoodCatalogPageDto {
        val foodItemList = foodItemService.fetchFoodItems(restaurantId)
        val restaurant = restaurantService.fetchRestaurant(restaurantId)

        return FoodCatalogPageDto(foodItemList, restaurant)
    }
}