package com.codergm.foodcatalog.exception

import com.codergm.foodcatalog.model.bean.ErrorMessage
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class ExceptionAdviser {

    @ExceptionHandler(RestaurantNotFond::class)
    fun restaurantNotFond(notFound: RestaurantNotFond, request: HttpServletRequest): ResponseEntity<ErrorMessage> =
        status(NOT_FOUND).body(notFound.errorMessage)
}