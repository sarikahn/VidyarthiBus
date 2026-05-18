package com.vidyarthibus.data.model
import com.google.firebase.database.IgnoreExtraProperties

enum class CrowdStatus(val label: String, val kannadaText: String, val percent: Float) {
    EMPTY(  "Empty",   "ಬಸ್ ಖಾಲಿ ಇದೆ — ಬನ್ನಿ",         0.2f),
    SEATED( "Seated",  "ಬಸ್ ತುಂಬುತ್ತಿದೆ — ಬೇಗ ಬನ್ನಿ",   0.6f),
    FULL(   "Full",    "ಬಸ್ ತುಂಬಿದೆ — ಪರ್ಯಾಯ ಮಾಡಿ",    1.0f),
    UNKNOWN("Unknown", "ಮಾಹಿತಿ ಇಲ್ಲ",                   0.0f)
}

data class BusRoute(
    val routeId: String = "", val routeNumber: String = "",
    val routeName: String = "", val stops: List<String> = emptyList()
)

@IgnoreExtraProperties
data class CrowdReport(
    val reportId: String = "", val routeId: String = "",
    val status: String = CrowdStatus.UNKNOWN.name,
    val timestamp: Long = 0L, val anonymousUserId: String = "",
    val latitude: Double = 0.0, val longitude: Double = 0.0,
    val expiresAt: Long = 0L
) {
    fun crowdStatus() = try { CrowdStatus.valueOf(status) } catch (e: Exception) { CrowdStatus.UNKNOWN }
    fun isExpired() = System.currentTimeMillis() > expiresAt
}

@IgnoreExtraProperties
data class CancellationFlag(
    val routeId: String = "", val isCancelled: Boolean = false,
    val cancelledAt: Long = 0L, val reportedBy: String = ""
)

data class SharedAutoContact(
    val id: String = "", val driverName: String = "",
    val phoneNumber: String = "", val area: String = "",
    val routeCoverage: String = ""
)

data class CrowdMeterState(
    val routeId: String = "", val routeNumber: String = "",
    val routeName: String = "", val status: CrowdStatus = CrowdStatus.UNKNOWN,
    val crowdPercent: Float = 0f, val lastUpdated: Long = 0L,
    val isCancelled: Boolean = false, val isLoading: Boolean = false,
    val error: String? = null
)

sealed class ReportState {
    object Idle : ReportState()
    object CheckingLocation : ReportState()
    object Submitting : ReportState()
    object Success : ReportState()
    data class Error(val message: String) : ReportState()
}