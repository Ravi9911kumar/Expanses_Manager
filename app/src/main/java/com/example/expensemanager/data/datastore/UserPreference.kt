package com.example.expensemanager.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_prefs")

class UserPreference(private val context: Context) {

    companion object {
        val USERNAME = stringPreferencesKey("username")
        val PASSWORD = stringPreferencesKey("password")
        val IS_SETUP = booleanPreferencesKey("is_setup")
    }

    suspend fun saveUser(username: String, password: String) {
        context.dataStore.edit {
            it[USERNAME] = username
            it[PASSWORD] = password
            it[IS_SETUP] = true
        }
    }

    val isUserSetup: Flow<Boolean> =
        context.dataStore.data.map {
            it[IS_SETUP] ?: false
        }
}
