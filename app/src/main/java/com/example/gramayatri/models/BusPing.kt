package com.example.gramayatri.models

data class BusPing(
    val pingId: String = "",
    val routeId: String = "",
    val stopName: String = "",
    val status: String = "",
    val timestamp: Long = 0L,
    val userId: String = ""
)