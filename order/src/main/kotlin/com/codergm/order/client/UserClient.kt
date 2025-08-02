package com.codergm.order.client

import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate
import com.codergm.order.model.dto.*
import org.springframework.web.client.getForObject

@Component
class UserClient(private val restTemplate: RestTemplate) {

    fun findUserById(id: Long): UserDto{
        return restTemplate.getForObject("http://USER-SERVICE/user/$id", UserDto::class)
    }
}