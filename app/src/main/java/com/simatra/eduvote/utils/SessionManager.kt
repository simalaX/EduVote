package com.simatra.eduvote.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "eduvote_session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val VOTER_TOKEN    = stringPreferencesKey("voter_token")
        val VOTER_ID       = stringPreferencesKey("voter_id")
        val VOTER_NAME     = stringPreferencesKey("voter_name")
        val VOTER_ADM      = stringPreferencesKey("voter_adm")
        val ADMIN_TOKEN    = stringPreferencesKey("admin_token")
    }

    // ─── Voter Session ────────────────────────────────────────────────────────
    suspend fun saveVoterSession(token: String?, voterId: String, name: String, adm: String) {
        context.dataStore.edit { prefs ->
            token?.let { prefs[VOTER_TOKEN] = it }
            prefs[VOTER_ID]   = voterId
            prefs[VOTER_NAME] = name
            prefs[VOTER_ADM]  = adm
        }
    }

    suspend fun clearVoterSession() {
        context.dataStore.edit { prefs ->
            prefs.remove(VOTER_TOKEN)
            prefs.remove(VOTER_ID)
            prefs.remove(VOTER_NAME)
            prefs.remove(VOTER_ADM)
        }
    }

    val voterToken: Flow<String?> = context.dataStore.data.map { it[VOTER_TOKEN] }
    val voterId:    Flow<String?> = context.dataStore.data.map { it[VOTER_ID] }
    val voterName:  Flow<String?> = context.dataStore.data.map { it[VOTER_NAME] }
    val voterAdm:   Flow<String?> = context.dataStore.data.map { it[VOTER_ADM] }

    // ─── Admin Session ────────────────────────────────────────────────────────
    suspend fun saveAdminToken(token: String) {
        context.dataStore.edit { prefs -> prefs[ADMIN_TOKEN] = token }
    }

    suspend fun clearAdminToken() {
        context.dataStore.edit { prefs -> prefs.remove(ADMIN_TOKEN) }
    }

    val adminToken: Flow<String?> = context.dataStore.data.map { it[ADMIN_TOKEN] }
}
