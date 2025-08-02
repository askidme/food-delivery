package com.codergm.user.model.entity

import jakarta.persistence.*

@Entity
@Table(name = "users")
class User(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: Long? = null,
    val username: String,
    val password: String,
    val address: String,
    val city: String
)