package com.example.dailyfocus.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "daily_focus")

class DataStoreManager(private val context: Context) {

    companion object {
        val TIMER_DURATION = intPreferencesKey("timer_duration")
        val SESSIONS = intPreferencesKey("sessions")
    }

    val timerDuration: Flow<Int> = context.dataStore.data.map {
        it[TIMER_DURATION] ?: 25
    }

    val sessions: Flow<Int> = context.dataStore.data.map {
        it[SESSIONS] ?: 0
    }

    suspend fun saveDuration(value: Int) {
        context.dataStore.edit {
            it[TIMER_DURATION] = value
        }
    }

    suspend fun incrementSession() {
        context.dataStore.edit {
            val current = it[SESSIONS] ?: 0
            it[SESSIONS] = current + 1
        }
    }

    suspend fun resetSessions() {
        context.dataStore.edit {
            it[SESSIONS] = 0
        }
    }
}