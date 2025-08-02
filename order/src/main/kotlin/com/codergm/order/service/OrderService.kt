package com.codergm.order.service

import com.codergm.order.mapper.toDto
import com.codergm.order.mapper.toOrder
import com.codergm.order.model.dto.OrderDto
import com.codergm.order.model.dto.OrderRequestDto
import com.codergm.order.model.entity.Order
import com.codergm.order.repo.OrderRepo
import org.springframework.stereotype.Service

@Service
class OrderService(
    private val orderRepo: OrderRepo,
    private val sequenceGenerator: SequenceGenerator,
    private val userService: UserService
) {

    fun saveOrder(orderRequestDto: OrderRequestDto): OrderDto =
        orderRepo.save(orderRequestDto.toOrder(sequenceGenerator,userService)).toDto()
}