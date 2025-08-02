package com.codergm.user.exception

import com.codergm.user.exception.ErrorCode.ERR_USR_NOT_FOUND
import com.codergm.user.model.bean.ErrorMessage
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus.*
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.time.LocalDateTime

@ControllerAdvice
class UserControllerAdvices {

    @ExceptionHandler(UserNotFoundException::class)
    fun userNotFound(userNotFound: UserNotFoundException, request: HttpServletRequest): ResponseEntity<ErrorMessage> =
        status(NOT_FOUND).body(
            ErrorMessage(
                error = userNotFound.message!!,
                code = ERR_USR_NOT_FOUND,
                status = NOT_FOUND.value(),
                statusCode = NOT_FOUND.name,
                path = request.requestURI,
                timeStamp = LocalDateTime.now()
            )
        )

}