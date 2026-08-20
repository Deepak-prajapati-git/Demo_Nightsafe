package com.example.demo_nightsafe.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class LocationPoint(
    val latitude: Double,
    val longitude: Double,
    val address: String? = null,
    val name: String? = null
)
