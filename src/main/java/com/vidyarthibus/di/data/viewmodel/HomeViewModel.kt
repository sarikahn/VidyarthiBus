package com.vidyarthibus.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vidyarthibus.data.model.*
import com.vidyarthibus.data.repository.PreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val prefsRepo: PreferencesRepository) : ViewModel() {
    val routes = RouteData.routes
    private val _selectedRoute = MutableStateFlow<BusRoute?>(null)
    val selectedRoute = _selectedRoute.asStateFlow()
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    init {
        viewModelScope.launch {
            val id = prefsRepo.lastRouteId.first()
            _selectedRoute.value = routes.find { it.routeId == id }
        }
    }
    fun onRouteSelected(r: BusRoute) {
        _selectedRoute.value = r
        viewModelScope.launch { prefsRepo.saveLastRouteId(r.routeId) }
    }
    fun onSearchQueryChanged(q: String) { _searchQuery.value = q }
    fun filteredRoutes() = routes.filter {
        val q = _searchQuery.value.lowercase()
        q.isEmpty() || it.routeNumber.lowercase().contains(q) || it.routeName.lowercase().contains(q)
    }
}