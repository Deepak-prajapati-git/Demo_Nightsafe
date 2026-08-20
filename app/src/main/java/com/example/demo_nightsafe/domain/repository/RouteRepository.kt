package com.example.demo_nightsafe.domain.repository

import com.example.demo_nightsafe.domain.model.LocationPoint
import com.example.demo_nightsafe.domain.model.SafetyRoute
import kotlinx.coroutines.flow.Flow

interface RouteRepository {
    suspend fun getRoutes(origin: LocationPoint, destination: LocationPoint): List<SafetyRoute>
    suspend fun getSavedRoutes(): Flow<List<SafetyRoute>>
    suspend fun saveRoute(route: SafetyRoute)
    suspend fun deleteRoute(route: SafetyRoute)
}
