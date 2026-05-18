package com.vidyarthibus.viewmodel
import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vidyarthibus.data.model.*
import com.vidyarthibus.data.repository.*
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(
    @ApplicationContext private val ctx: Context,
    private val crowdRepo: CrowdRepository,
    private val locationRepo: LocationRepository
) : ViewModel() {
    private val _state = MutableStateFlow<ReportState>(ReportState.Idle)
    val reportState = _state.asStateFlow()

    fun submitReport(routeId: String, status: CrowdStatus) {
        viewModelScope.launch {
            if (ContextCompat.checkSelfPermission(ctx, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
                _state.value = ReportState.Error("Location permission required."); return@launch
            }
            _state.value = ReportState.CheckingLocation
            val loc = locationRepo.getCurrentLocation()
                ?: run { _state.value = ReportState.Error("Cannot get GPS. Enable location."); return@launch }
            val stopCoords = ROUTE_STOP_COORDINATES[routeId] ?: emptyList()
            if (!locationRepo.isNearRoute(loc, stopCoords)) {
                _state.value = ReportState.Error("You are not near this route (must be within 500 m).")
                return@launch
            }
            _state.value = ReportState.Submitting
            val result = crowdRepo.submitCrowdReport(routeId, status, loc.latitude, loc.longitude)
            _state.value = if (result.isSuccess) ReportState.Success
                           else ReportState.Error(result.exceptionOrNull()?.message ?: "Failed")
        }
    }
    fun resetState() { _state.value = ReportState.Idle }
}