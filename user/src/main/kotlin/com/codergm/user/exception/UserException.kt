package com.codergm.user.exception

import com.codergm.user.config.MessageConfig.MessageCode.MSG_USER_NOT_FOUND
import org.springframework.context.MessageSource
import org.springframework.context.i18n.LocaleContextHolder

class UserNotFoundException(message: String) : RuntimeException(message) {
    companion object {
        fun userNotFound(id: Long, messageSource: MessageSource): UserNotFoundException {
            val message = messageSource.getMessage(MSG_USER_NOT_FOUND, arrayOf(id), LocaleContextHolder.getLocale())
            return UserNotFoundException(message)
        }
    }
}

object ErrorCode {
    const val ERR_USR_NOT_FOUND = "USER_NOT_FOUND"
}