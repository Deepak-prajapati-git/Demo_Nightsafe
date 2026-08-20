package com.example.demo_nightsafe.data.repository

import com.example.demo_nightsafe.domain.model.LocationPoint
import com.example.demo_nightsafe.domain.model.RouteType
import com.example.demo_nightsafe.domain.model.SafetyRoute
import com.example.demo_nightsafe.domain.repository.RouteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import kotlin.random.Random

class RouteRepositoryImpl @Inject constructor() : RouteRepository {
    
    override suspend fun getRoutes(origin: LocationPoint, destination: LocationPoint): List<SafetyRoute> {
        // Mocking 3 route options
        return listOf(
            SafetyRoute(
                id = "1",
                name = "Fastest",
                points = generateMockPoints(origin, destination),
                distanceInMeters = 5000,
                durationInMinutes = 12,
                safetyScore = 65,
                safetyExplanation = "Avoids traffic but passes through 2 unlit segments.",
                type = RouteType.FASTEST
            ),
            SafetyRoute(
                id = "2",
                name = "Safest",
                points = generateMockPoints(origin, destination),
                distanceInMeters = 6200,
                durationInMinutes = 18,
                safetyScore = 95,
                safetyExplanation = "Well-lit main roads with high crowd density and police points.",
                type = RouteType.SAFEST
            ),
            SafetyRoute(
                id = "3",
                name = "Balanced",
                points = generateMockPoints(origin, destination),
                distanceInMeters = 5500,
                durationInMinutes = 15,
                safetyScore = 82,
                safetyExplanation = "Good balance between speed and lighting.",
                type = RouteType.BALANCED
            )
        )
    }

    override suspend fun getSavedRoutes(): Flow<List<SafetyRoute>> = flowOf(emptyList())

    override suspend fun saveRoute(route: SafetyRoute) {}

    override suspend fun deleteRoute(route: SafetyRoute) {}

    private fun generateMockPoints(origin: LocationPoint, destination: LocationPoint): List<LocationPoint> {
        // Just return origin and destination for mock
        return listOf(origin, destination)
    }
}
