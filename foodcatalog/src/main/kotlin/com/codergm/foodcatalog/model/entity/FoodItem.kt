package com.codergm.foodcatalog.model.entity

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
class FoodItem(

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long,
    val restaurantId: Long,
    val item: String,
    val description: String?,
    @Column(name = "is_veg")
    val veg: Boolean,
    val price: BigDecimal,
    var quantity: Int = 0
)