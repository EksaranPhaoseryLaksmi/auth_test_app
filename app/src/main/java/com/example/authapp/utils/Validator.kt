package com.example.authapp.utils

object Validator {
    fun isValidEmail(email: String) = email.contains("@") || email.length >= 8
    fun isValidPassword(pass: String) = pass.length >= 4
}
