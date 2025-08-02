package com.codergm.restaurant.exception

import com.codergm.restaurant.exception.ErrorCode.ERR_REST_NOT_FOUND
import com.codergm.restaurant.model.bean.ErrorMessage
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.time.LocalDateTime

@ControllerAdvice
class ExceptionAdviser {

    @ExceptionHandler(RestaurantNotFond::class)
    fun restaurantNotFond(notFound: RestaurantNotFond, request: HttpServletRequest): ResponseEntity<ErrorMessage> =
        status(NOT_FOUND).body(
            ErrorMessage(
                error = notFound.message!!,
                code = ERR_REST_NOT_FOUND,
                status = NOT_FOUND.value(),
                statusCode = NOT_FOUND.name,
                path = request.requestURI,
                timeStamp = LocalDateTime.now()
            )
        )
}