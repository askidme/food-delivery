package com.codergm.order.model.dto

class UserDto(
    val id: Long? = null,
    val username: String,
    val password: String,
    val address: String,
    val city: String
)