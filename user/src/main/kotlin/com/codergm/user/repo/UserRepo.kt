package com.codergm.user.repo

import com.codergm.user.model.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepo: JpaRepository<User, Long>