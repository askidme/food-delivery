package com.codergm.restaurant.exception

import com.codergm.restaurant.config.MessageConfig.Companion.MSG_REST_NOT_FOUND
import org.springframework.context.MessageSource
import org.springframework.context.i18n.LocaleContextHolder

class RestaurantNotFond(message: String) : RuntimeException(message) {
    companion object {
        fun restaurantNotFound(id: Long, messageSource: MessageSource): RestaurantNotFond {
            val message = messageSource.getMessage(MSG_REST_NOT_FOUND, arrayOf(id), LocaleContextHolder.getLocale())
            return RestaurantNotFond(message)
        }
    }
}

object ErrorCode {
    const val ERR_REST_NOT_FOUND = "RESTAURANT_NOT_FOUND"
}