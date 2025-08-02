package com.codergm.foodcatalog.controller

import com.codergm.foodcatalog.model.dto.FoodCatalogPageDto
import com.codergm.foodcatalog.model.dto.FoodItemDto
import com.codergm.foodcatalog.service.FoodCatalogService
import com.codergm.foodcatalog.service.FoodItemService
import org.springframework.http.HttpStatus.*
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/foodCatalog")
class FoodCatalogController(
    private val foodCatalogService: FoodCatalogService,
    private val foodItemService: FoodItemService
) {

    @PostMapping
    fun addFoodItem(@RequestBody foodItemDto: FoodItemDto): ResponseEntity<FoodItemDto> =
        status(CREATED).body(foodItemService.addFoodItem(foodItemDto))

    @GetMapping("fetch-food-catalog/{restaurant_id}")
    fun fetchFoodCatalog(@PathVariable("restaurant_id") restaurantId: Long): FoodCatalogPageDto =
        foodCatalogService.fetchFoodCatalogPageDetails(restaurantId)
}