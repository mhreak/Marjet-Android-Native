package com.hadiradan.marjet.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "home_order")

@Singleton
class HomeOrderDataStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val ORDER_KEY = stringPreferencesKey("item_order")

    suspend fun getOrder(): List<Int> =
        context.dataStore.data
            .map { prefs ->
                val raw = prefs[ORDER_KEY] ?: ""
                if (raw.isEmpty()) emptyList()
                else raw.split(",").mapNotNull { it.toIntOrNull() }
            }
            .first()

    suspend fun saveOrder(orderedIds: List<Int>) {
        context.dataStore.edit { prefs ->
            prefs[ORDER_KEY] = orderedIds.joinToString(",")
        }
    }
}