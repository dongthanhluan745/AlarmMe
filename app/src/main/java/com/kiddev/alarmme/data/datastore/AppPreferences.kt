package com.kiddev.alarmme.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "app_preferences"
)

class AppPreferences(
    private val context: Context
) {

    companion object {

        // Onboarding
        private val SHOW_SKIP =
            booleanPreferencesKey("show_skip")

        // Premium
        private val IS_PREMIUM =
            booleanPreferencesKey("is_premium")
    }

    /*
     * --------------------------------
     * SHOW SKIP
     * --------------------------------
     */

    val showSkip: Flow<Boolean> =
        context.dataStore.data.map { pref ->
            pref[SHOW_SKIP] ?: false
        }

    suspend fun setShowSkip(
        show: Boolean
    ) {
        context.dataStore.edit { pref ->
            pref[SHOW_SKIP] = show
        }
    }

    /*
     * --------------------------------
     * PREMIUM
     * --------------------------------
     */

    val isPremium: Flow<Boolean> =
        context.dataStore.data.map { pref ->
            pref[IS_PREMIUM] ?: false
        }

    suspend fun setPremium(
        isPremium: Boolean
    ) {
        context.dataStore.edit { pref ->
            pref[IS_PREMIUM] = isPremium
        }
    }
}