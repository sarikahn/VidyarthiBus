package com.vidyarthibus.data.repository
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore("vidyarthi_prefs")

@Singleton
class PreferencesRepository @Inject constructor(@ApplicationContext private val context: Context) {
    private val LAST_ROUTE_ID = stringPreferencesKey("last_route_id")

    val lastRouteId: Flow<String?> = context.dataStore.data.map { it[LAST_ROUTE_ID] }

    suspend fun saveLastRouteId(id: String) {
        context.dataStore.edit { it[LAST_ROUTE_ID] = id }
    }
}