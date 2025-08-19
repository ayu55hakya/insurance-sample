package com.example.insurancedemo.data.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val dateOfBirth: String = "",
    val profileImage: String = ""
)
