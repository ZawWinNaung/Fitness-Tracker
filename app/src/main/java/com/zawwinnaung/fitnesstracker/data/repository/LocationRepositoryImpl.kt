package com.zawwinnaung.fitnesstracker.data.repository

import com.zawwinnaung.fitnesstracker.domain.model.RoutePoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationRepositoryImpl @Inject constructor() : LocationRepository {

    private val _isTracking = MutableStateFlow(false)
    override val isTracking: StateFlow<Boolean> = _isTracking.asStateFlow()

    private val _elapsedTime = MutableStateFlow(0L)
    override val elapsedTime: StateFlow<Long> = _elapsedTime.asStateFlow()

    private val _routePoints = MutableStateFlow<List<RoutePoint>>(emptyList())
    override val routePoints: StateFlow<List<RoutePoint>> = _routePoints.asStateFlow()

    private val _currentSteps = MutableStateFlow(0)
    override val currentSteps: StateFlow<Int> = _currentSteps.asStateFlow()

    override fun setTrackingState(isTracking: Boolean) {
        _isTracking.value = isTracking
    }

    override fun addRoutePoints(points: List<RoutePoint>) {
        _routePoints.value += points
    }

    override fun incrementTime() {
        _elapsedTime.value += 1
    }

    override fun incrementSteps() {
        _currentSteps.value += 1
    }

    override fun resetTrackingData() {
        _elapsedTime.value = 0L
        _routePoints.value = emptyList()
        _currentSteps.value = 0
    }
}