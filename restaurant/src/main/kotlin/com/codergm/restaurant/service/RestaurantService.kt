package com.codergm.restaurant.service

import com.codergm.restaurant.exception.RestaurantNotFond
import com.codergm.restaurant.exception.RestaurantNotFond.Companion.restaurantNotFound
import com.codergm.restaurant.mapper.toDto
import com.codergm.restaurant.mapper.toEntity
import com.codergm.restaurant.model.dto.RestaurantDto
import com.codergm.restaurant.repo.RestaurantRepo
import org.springframework.context.MessageSource
import org.springframework.stereotype.Service

@Service
class RestaurantService(private val restaurantRepo: RestaurantRepo, private val messageSource: MessageSource) {

    fun findAllRestaurants(): List<RestaurantDto> = restaurantRepo.findAll().map { it.toDto() }

    fun createRestaurant(restaurantDto: RestaurantDto): RestaurantDto =
        restaurantRepo.save(restaurantDto.toEntity()).toDto()

    fun findById(id: Long): RestaurantDto =
        restaurantRepo.findById(id).orElseThrow { restaurantNotFound(id, messageSource) }.toDto()
}