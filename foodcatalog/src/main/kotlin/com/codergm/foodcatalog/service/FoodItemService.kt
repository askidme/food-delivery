package com.codergm.foodcatalog.service

import com.codergm.foodcatalog.mapper.toDto
import com.codergm.foodcatalog.mapper.toEntity
import com.codergm.foodcatalog.model.dto.FoodItemDto
import com.codergm.foodcatalog.repo.FoodItemRepo
import org.springframework.stereotype.Service

@Service
class FoodItemService(private val foodItemRepo: FoodItemRepo) {

    fun addFoodItem(foodItemDto: FoodItemDto): FoodItemDto = foodItemRepo.save(foodItemDto.toEntity()).toDto()

    fun fetchFoodItems(restaurantId: Long): List<FoodItemDto> =
        foodItemRepo.findByRestaurantId(restaurantId).map { it.toDto() }

}