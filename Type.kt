package com.example.yantra.model

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val role: String = "Farmer", // Farmer, Owner
    val profileImageUrl: String = ""
)
