package com.codergm.user.controller

import com.codergm.user.model.dto.UserDto
import com.codergm.user.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.http.ResponseEntity.status
import org.springframework.web.bind.annotation.*
import org.springframework.http.HttpStatus.*
import org.springframework.http.ResponseEntity.ok

@RestController
@RequestMapping("/user")
class UserController(private val userService: UserService) {

    @GetMapping
    fun fetchAllUsers(): List<UserDto> = userService.findAll()

    @PostMapping
    fun saveUser(@RequestBody userDto: UserDto): ResponseEntity<UserDto> =
        status(CREATED).body(userService.addUser(userDto))

    @GetMapping("/{id}")
    fun fetchUserById(@PathVariable id: Long): UserDto = userService.findUserById(id)

}