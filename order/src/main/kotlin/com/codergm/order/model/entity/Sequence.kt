package com.codergm.order.model.entity

import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "sequence")
class Sequence(
    val id: Long,
    val sequence: Long
)