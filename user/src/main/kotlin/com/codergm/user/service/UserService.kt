package com.codergm.user.service

import com.codergm.user.exception.UserNotFoundException.Companion.userNotFound
import com.codergm.user.mapper.toDto
import com.codergm.user.mapper.toEntity
import com.codergm.user.model.dto.UserDto
import com.codergm.user.repo.UserRepo
import org.springframework.context.MessageSource
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepo: UserRepo, private val messageSource: MessageSource) {

    fun addUser(userDto: UserDto): UserDto = userRepo.save(userDto.toEntity()).toDto()

    fun findUserById(id: Long): UserDto = userRepo.findById(id).orElseThrow { userNotFound(id, messageSource) }.toDto()

    fun findAll(): List<UserDto> = userRepo.findAll().map { it.toDto() }
}