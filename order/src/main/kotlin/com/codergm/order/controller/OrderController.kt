package com.codergm.order.controller

import com.codergm.order.model.dto.OrderDto
import com.codergm.order.model.dto.OrderRequestDto
import com.codergm.order.service.OrderService
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.*
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.http.HttpStatus.*


@RestController
@RequestMapping("/order")
class OrderController(private val orderService: OrderService) {

    @PostMapping
    fun saveOrder(@RequestBody orderRequestDto: OrderRequestDto): ResponseEntity<OrderDto> =
        status(CREATED).body(orderService.saveOrder(orderRequestDto))
}