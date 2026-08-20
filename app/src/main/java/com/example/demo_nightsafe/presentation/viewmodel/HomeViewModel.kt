package com.example.demo_nightsafe.presentation.viewmodel

import android.annotation.SuppressLint
import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo_nightsafe.domain.model.MapTheme
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.PlacesClient
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val fusedLocationClient: FusedLocationProviderClient,
    private val placesClient: PlacesClient
) : ViewModel() {

    private val _currentLocation = MutableStateFlow<Location?>(null)
    val currentLocation = _currentLocation.asStateFlow()

    private val _nearbyPlaces = MutableStateFlow<List<Place>>(emptyList())
    val nearbyPlaces = _nearbyPlaces.asStateFlow()

    private val _mapTheme = MutableStateFlow(MapTheme.DARK)
    val mapTheme = _mapTheme.asStateFlow()

    init {
        val defaultMock = Location("mock").apply {
            latitude = 18.7481
            longitude = 73.4072
        }
        _currentLocation.value = defaultMock
        fetchNearbySafePlaces(defaultMock)
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation() {
        viewModelScope.launch {
            try {
                val location = fusedLocationClient.lastLocation.await()
                if (location != null) {
                    _currentLocation.value = location
                    fetchNearbySafePlaces(location)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun fetchNearbySafePlaces(location: Location) {
        val lat = location.latitude
        val lng = location.longitude
        
        val mockPlaces = listOf(
            Place.builder()
                .setName("City Police Station")
                .setLatLng(com.google.android.gms.maps.model.LatLng(lat + 0.003, lng + 0.003))
                .setTypes(listOf(Place.Type.POLICE))
                .build(),
            Place.builder()
                .setName("General Hospital")
                .setLatLng(com.google.android.gms.maps.model.LatLng(lat - 0.002, lng + 0.002))
                .setTypes(listOf(Place.Type.HOSPITAL))
                .build(),
            Place.builder()
                .setName("Safe Haven Library")
                .setLatLng(com.google.android.gms.maps.model.LatLng(lat + 0.002, lng - 0.004))
                .setTypes(listOf(Place.Type.LIBRARY))
                .build(),
            Place.builder()
                .setName("24/7 Pharmacy")
                .setLatLng(com.google.android.gms.maps.model.LatLng(lat - 0.001, lng - 0.002))
                .setTypes(listOf(Place.Type.PHARMACY))
                .build()
        )
        _nearbyPlaces.value = mockPlaces
    }

    fun setMapTheme(theme: MapTheme) {
        _mapTheme.value = theme
    }
}
