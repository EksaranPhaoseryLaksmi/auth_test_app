package com.example.authapp.data

import com.example.authapp.models.User

object UserRepository {
    val users = mutableListOf<User>()

    fun addUser(user: User) {
        users.add(user)
    }

    fun login(email: String, password: String): Boolean {
        return users.any { it.email == email && it.password == password }
    }
}
