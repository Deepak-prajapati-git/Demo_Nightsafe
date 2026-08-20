package com.example.demo_nightsafe.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo_nightsafe.domain.model.LocationPoint
import com.example.demo_nightsafe.domain.model.SafetyRoute
import com.example.demo_nightsafe.domain.repository.RouteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RouteViewModel @Inject constructor(
    private val repository: RouteRepository
) : ViewModel() {

    private val _routes = MutableStateFlow<List<SafetyRoute>>(emptyList())
    val routes = _routes.asStateFlow()

    private val _selectedRoute = MutableStateFlow<SafetyRoute?>(null)
    val selectedRoute = _selectedRoute.asStateFlow()

    fun fetchRoutes(origin: LocationPoint, destination: LocationPoint) {
        viewModelScope.launch {
            _routes.value = repository.getRoutes(origin, destination)
        }
    }

    fun selectRoute(route: SafetyRoute) {
        _selectedRoute.value = route
    }
}
