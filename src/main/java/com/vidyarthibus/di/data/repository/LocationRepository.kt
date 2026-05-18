package com.vidyarthibus.data.repository
import android.annotation.SuppressLint
import android.location.Location
import com.google.android.gms.location.*
import dagger.hilt.android.qualifiers.ApplicationContext
import android.content.Context
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.*

@Singleton
class LocationRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val fusedLocationClient: FusedLocationProviderClient
) {
    companion object { const val MAX_ROUTE_DISTANCE_METERS = 500.0 }

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Location? = runCatching {
        val cts = CancellationTokenSource()
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cts.token).await()
    }.getOrNull()

    fun isNearRoute(location: Location, stopCoordinates: List<Pair<Double, Double>>): Boolean {
        if (stopCoordinates.isEmpty()) return true
        return stopCoordinates.any { (lat, lng) ->
            haversine(location.latitude, location.longitude, lat, lng) <= MAX_ROUTE_DISTANCE_METERS
        }
    }

    private fun haversine(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6_371_000.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat/2).pow(2) + cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLon/2).pow(2)
        return R * 2 * atan2(sqrt(a), sqrt(1-a))
    }
}

// ← Add your real stop GPS coordinates here
val ROUTE_STOP_COORDINATES: Map<String, List<Pair<Double, Double>>> = mapOf(
    "R01" to listOf(Pair(13.9299, 75.5681), Pair(13.9317, 75.5620),
                    Pair(13.9256, 75.5540), Pair(13.9198, 75.5472)),
    "R02" to listOf(Pair(13.8534, 75.7093), Pair(13.8612, 75.7150),
                    Pair(13.8700, 75.7200), Pair(13.8780, 75.7280)),
    "R03" to listOf(Pair(14.1659, 75.0350), Pair(13.9800, 75.5500),
                    Pair(13.9450, 75.5640), Pair(13.9712, 75.5595)),
    "R04" to listOf(Pair(13.6878, 75.2436), Pair(13.6900, 75.2400),
                    Pair(13.6950, 75.2350), Pair(13.6980, 75.2300)),
)