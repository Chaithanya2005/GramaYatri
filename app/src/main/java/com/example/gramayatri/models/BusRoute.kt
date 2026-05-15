package com.example.gramayatri.models

data class BusRoute(
    val routeId: String = "",
    val routeName: String = "",
    val fromVillage: String = "",
    val toVillage: String = "",
    val stops: List<String> = emptyList()
)