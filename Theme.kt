package com.example.yantra.model

data class Machinery(
    val id: String = "",
    val name: String = "",
    val category: String = "",
    val imageUrl: String = "",
    val pricePerHour: Double = 0.0,
    val pricePerDay: Double = 0.0,
    val distance: String = "",
    val isAvailable: Boolean = true,
    val ownerId: String = "",
    val ownerName: String = "",
    val lastServiceDate: String = "",
    val conditionRating: Float = 0.0f,
    val description: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)
