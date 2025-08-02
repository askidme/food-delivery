package com.codergm.foodcatalog.client

import com.codergm.foodcatalog.exception.RestaurantNotFond
import com.codergm.foodcatalog.model.bean.ErrorMessage
import com.codergm.foodcatalog.model.dto.RestaurantDto
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.springframework.stereotype.Component
import org.springframework.web.client.HttpClientErrorException
import org.springframework.web.client.RestTemplate

@Component
class RestaurantClient(private val restTemplate: RestTemplate) {

    val objectMapper: ObjectMapper = jacksonObjectMapper().registerModules(JavaTimeModule()).findAndRegisterModules()

    fun fetchRestaurant(id: Long): RestaurantDto {
        return try {
            restTemplate.getForObject("http://RESTAURANT-SERVICE/restaurant/$id", RestaurantDto::class.java)
                ?: throw RuntimeException("Empty response")
        } catch (ex: HttpClientErrorException.NotFound) {
            val errorMessage: ErrorMessage = objectMapper.readValue(ex.responseBodyAsString)
            throw RestaurantNotFond(errorMessage)
        }
    }

}