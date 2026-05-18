package com.vidyarthibus.data.repository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*
import com.vidyarthibus.data.model.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CrowdRepository @Inject constructor(
    private val database: FirebaseDatabase,
    private val auth: FirebaseAuth
) {
    companion object {
        private const val REPORTS_PATH = "crowd_reports"
        private const val CANCELLATIONS_PATH = "cancellations"
        private const val EXPIRY_MILLIS = 15 * 60 * 1000L
    }

    suspend fun ensureAnonymousAuth(): String {
        return auth.currentUser?.uid
            ?: auth.signInAnonymously().await().user?.uid
            ?: UUID.randomUUID().toString()
    }

    fun observeCrowdReport(routeId: String): Flow<CrowdReport?> = callbackFlow {
        val ref = database.getReference("$REPORTS_PATH/$routeId")
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val now = System.currentTimeMillis()
                var latest: CrowdReport? = null; var latestTime = 0L
                for (child in snapshot.children) {
                    val r = child.getValue(CrowdReport::class.java) ?: continue
                    if (r.expiresAt > now && r.timestamp > latestTime) {
                        latestTime = r.timestamp; latest = r
                    }
                }
                trySend(latest)
            }
            override fun onCancelled(error: DatabaseError) { close(error.toException()) }
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    suspend fun submitCrowdReport(routeId: String, status: CrowdStatus,
                                   latitude: Double, longitude: Double): Result<Unit> = runCatching {
        val userId = ensureAnonymousAuth()
        val now = System.currentTimeMillis()
        val reportId = database.getReference(REPORTS_PATH).push().key ?: UUID.randomUUID().toString()
        val report = CrowdReport(reportId, routeId, status.name, now, userId,
                                  latitude, longitude, now + EXPIRY_MILLIS)
        database.getReference("$REPORTS_PATH/$routeId/$reportId").setValue(report).await()
    }

    fun observeCancellation(routeId: String): Flow<CancellationFlag?> = callbackFlow {
        val ref = database.getReference("$CANCELLATIONS_PATH/$routeId")
        val listener = object : ValueEventListener {
            override fun onDataChange(snap: DataSnapshot) {
                trySend(snap.getValue(CancellationFlag::class.java))
            }
            override fun onCancelled(error: DatabaseError) { close(error.toException()) }
        }
        ref.addValueEventListener(listener)
        awaitClose { ref.removeEventListener(listener) }
    }

    suspend fun setCancellation(routeId: String, isCancelled: Boolean): Result<Unit> = runCatching {
        val userId = ensureAnonymousAuth()
        val flag = CancellationFlag(routeId, isCancelled, System.currentTimeMillis(), userId)
        database.getReference("$CANCELLATIONS_PATH/$routeId").setValue(flag).await()
    }
}