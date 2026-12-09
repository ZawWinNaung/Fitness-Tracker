package com.zawwinnaung.fitnesstracker.data.repository

import com.zawwinnaung.fitnesstracker.domain.model.RoutePoint
import kotlinx.coroutines.flow.StateFlow

interface LocationRepository {
    val isTracking: StateFlow<Boolean>
    val elapsedTime: StateFlow<Long>
    val routePoints: StateFlow<List<RoutePoint>>
    val currentSteps: StateFlow<Int>

    fun setTrackingState(isTracking: Boolean)
    fun addRoutePoints(points: List<RoutePoint>)
    fun incrementTime()
    fun incrementSteps()
    fun resetTrackingData()
}