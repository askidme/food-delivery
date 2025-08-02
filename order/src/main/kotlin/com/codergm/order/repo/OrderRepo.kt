package com.codergm.order.repo

import com.codergm.order.model.entity.Order
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderRepo: MongoRepository<Order, Long>