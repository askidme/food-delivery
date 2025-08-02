package com.codergm.restaurant.controller

import com.codergm.restaurant.model.dto.RestaurantDto
import com.codergm.restaurant.service.RestaurantService
import org.springframework.http.HttpStatus.*
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/restaurant")
class RestaurantController(private val restaurantService: RestaurantService) {

    @GetMapping
    fun fetchAllRestaurants(): List<RestaurantDto> = restaurantService.findAllRestaurants()

    @PostMapping
    fun saveRestaurant(@RequestBody restaurantDto: RestaurantDto): ResponseEntity<RestaurantDto> =
         status(CREATED).body(restaurantService.createRestaurant(restaurantDto))

    @GetMapping("/{id}")
    fun fetchRestaurantById(@PathVariable id: Long): RestaurantDto = restaurantService.findById(id)
}