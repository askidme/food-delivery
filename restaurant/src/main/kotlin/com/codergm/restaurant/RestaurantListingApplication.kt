package com.codergm.restaurant

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RestaurantListingApplication

fun main(args: Array<String>) {
	runApplication<RestaurantListingApplication>(*args)
}
