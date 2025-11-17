package com.zatswahm.quotify.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATA_STORE_FILE_NAME = "quotify_prefs.json"

val Context.appPreferencesDataStore: DataStore<AppPreferences> by dataStore(
    fileName = DATA_STORE_FILE_NAME,
    serializer = AppPreferencesSerializer
)

class AppPreferencesDataSource(private val dataStore: DataStore<AppPreferences>) {

    val data: Flow<AppPreferences> = dataStore.data

    fun onboardingStatus(): Flow<Boolean> = data.map { it.onboardingCompleted }

    suspend fun update(transform: (AppPreferences) -> AppPreferences) {
        dataStore.updateData(transform)
    }
}

