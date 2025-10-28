package com.example.homeworkout.UserProgressManager

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "user_progress")

class UserProgressManager(private val context: Context) {

    companion object {
        private val PROGRESS_KEY = stringPreferencesKey("workout_progress")
    }

    // ✅ Save progress map as JSON string
    suspend fun saveProgress(progressMap: Map<Int, List<Boolean>>) {
        withContext(Dispatchers.IO) {
            val json = JSONObject()
            progressMap.forEach { (day, list) ->
                json.put(day.toString(), list.joinToString(","))
            }
            context.dataStore.edit { prefs ->
                prefs[PROGRESS_KEY] = json.toString()
            }
        }
    }

    // ✅ Load saved progress
    suspend fun loadProgress(): MutableMap<Int, MutableList<Boolean>> {
        return withContext(Dispatchers.IO) {
            val prefs = context.dataStore.data
                .map { it[PROGRESS_KEY] ?: "{}" }
                .first()

            val json = JSONObject(prefs)
            val result = mutableMapOf<Int, MutableList<Boolean>>()

            for (key in json.keys()) {
                val list = json.getString(key).split(",").map { it == "true" }.toMutableList()
                result[key.toInt()] = list
            }

            result
        }
    }
}