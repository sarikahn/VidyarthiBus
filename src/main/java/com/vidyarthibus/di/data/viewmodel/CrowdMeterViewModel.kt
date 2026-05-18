package com.vidyarthibus.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vidyarthibus.data.model.*
import com.vidyarthibus.data.repository.CrowdRepository
import com.vidyarthibus.utils.KannadaTTSManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CrowdMeterViewModel @Inject constructor(
    private val repo: CrowdRepository, private val tts: KannadaTTSManager
) : ViewModel() {
    private val _state = MutableStateFlow(CrowdMeterState())
    val state = _state.asStateFlow()

    fun loadRoute(routeId: String) {
        val route = RouteData.routes.find { it.routeId == routeId } ?: return
        _state.update { it.copy(routeId=routeId, routeName=route.routeName,
            routeNumber=route.routeNumber, isLoading=true) }
        viewModelScope.launch {
            repo.observeCrowdReport(routeId).collect { report ->
                val s = report?.crowdStatus() ?: CrowdStatus.UNKNOWN
                _state.update { it.copy(status=s, crowdPercent=s.percent,
                    lastUpdated=report?.timestamp?:0L, isLoading=false) }
            }
        }
        viewModelScope.launch {
            repo.observeCancellation(routeId).collect { flag ->
                _state.update { it.copy(isCancelled = flag?.isCancelled == true) }
            }
        }
        viewModelScope.launch {
            kotlinx.coroutines.delay(800)
            announceCurrentStatus()
        }
    }

    fun announceCurrentStatus() {
        val s = _state.value
        if (s.isCancelled) tts.speak("ಬಸ್ ಇಂದು ರದ್ದಾಗಿದೆ", "Bus is cancelled today")
        else tts.speak(s.status.kannadaText, s.status.label)
    }
}