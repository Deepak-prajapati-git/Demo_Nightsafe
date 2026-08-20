package com.example.demo_nightsafe.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SafetyRoute(
    val id: String,
    val name: String, // e.g., "Safest", "Fastest", "Balanced"
    val points: List<LocationPoint>,
    val distanceInMeters: Int,
    val durationInMinutes: Int,
    val safetyScore: Int, // 0-100
    val safetyExplanation: String,
    val type: RouteType
)

enum class RouteType {
    SAFEST, FASTEST, BALANCED
}
