package com.codergm.order.service

import com.codergm.order.client.UserClient
import org.springframework.stereotype.Service

@Service
class UserService(private val userClient: UserClient) {

    fun findUserById(id: Long) = userClient.findUserById(id)
}