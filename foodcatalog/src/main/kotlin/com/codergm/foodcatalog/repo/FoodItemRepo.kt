package com.codergm.foodcatalog.repo

import com.codergm.foodcatalog.model.entity.FoodItem
import org.springframework.data.jpa.repository.JpaRepository

interface FoodItemRepo: JpaRepository<FoodItem, Long>{
    fun findByRestaurantId(id: Long): List<FoodItem>
}