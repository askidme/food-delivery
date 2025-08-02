package com.codergm.restaurant.repo

import com.codergm.restaurant.model.entity.Restaurant
import org.springframework.data.jpa.repository.JpaRepository

interface RestaurantRepo: JpaRepository<Restaurant, Long> {
}