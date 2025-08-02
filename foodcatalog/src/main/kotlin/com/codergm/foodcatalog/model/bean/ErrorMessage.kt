package com.codergm.foodcatalog.model.bean

import java.time.LocalDateTime

data class ErrorMessage(
    val error: String,
    val code: String,
    val path: String,
    val status: Int,
    val statusCode: String,
    val timeStamp: LocalDateTime
)