package com.zawwinnaung.fitnesstracker.ui.screen.tracking

import androidx.lifecycle.ViewModel
import com.zawwinnaung.fitnesstracker.data.repository.LocationRepository
import com.zawwinnaung.fitnesstracker.domain.model.Activity
import com.zawwinnaung.fitnesstracker.domain.model.TrackedActivity
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class TrackingViewModel @Inject constructor(
    locationRepository: LocationRepository
) : ViewModel() {
    val isTracking = locationRepository.isTracking
    val elapsedSeconds = locationRepository.elapsedTime
    val currentSteps = locationRepository.currentSteps
    val route = locationRepository.routePoints

    fun createTrackedActivity(activity: Activity): TrackedActivity {
        return TrackedActivity(
            activity = activity,
            steps = currentSteps.value,
            time = elapsedSeconds.value,
            routes = route.value,
        )
    }
}