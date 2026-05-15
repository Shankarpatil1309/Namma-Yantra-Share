package com.example.yantra.model

data class Booking(
    val id: String = "",
    val machineryId: String = "",
    val machineryName: String = "",
    val userId: String = "",
    val startDate: Long = 0L,
    val endDate: Long = 0L,
    val totalAmount: Double = 0.0,
    val status: String = "Pending", // Pending, Accepted, Declined
    val rentalType: String = "Hourly", // Hourly, Daily
    val quantity: Int = 1
)
