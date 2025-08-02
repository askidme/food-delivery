package com.codergm.foodcatalog.service

import com.codergm.foodcatalog.client.RestaurantClient
import com.codergm.foodcatalog.model.dto.RestaurantDto
import org.springframework.stereotype.Service

@Service
class RestaurantService(private val restaurantClient: RestaurantClient) {

    fun fetchRestaurant(id: Long): RestaurantDto = restaurantClient.fetchRestaurant(id)
}