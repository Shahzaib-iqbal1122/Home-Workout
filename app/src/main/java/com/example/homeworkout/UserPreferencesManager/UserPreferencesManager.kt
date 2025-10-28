package com.example.homeworkout.UserPreferencesManager

import android.content.Context
import android.content.SharedPreferences

class UserPreferencesManager(context: Context) {
    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("HomeWorkoutPrefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_IS_FIRST_TIME = "is_first_time"
        private const val KEY_USER_GENDER = "user_gender"
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
    }

    // Check if first time user
    fun isFirstTime(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_FIRST_TIME, true)
    }

    // Mark onboarding as completed
    fun setOnboardingCompleted() {
        sharedPreferences.edit().apply {
            putBoolean(KEY_IS_FIRST_TIME, false)
            putBoolean(KEY_ONBOARDING_COMPLETED, true)
            apply()
        }
    }

    // Save user gender
    fun saveUserGender(gender: String) {
        sharedPreferences.edit().apply {
            putString(KEY_USER_GENDER, gender)
            apply()
        }
    }

    // Get user gender
    fun getUserGender(): String? {
        return sharedPreferences.getString(KEY_USER_GENDER, null)
    }

    // Check if onboarding is completed
    fun isOnboardingCompleted(): Boolean {
        return sharedPreferences.getBoolean(KEY_ONBOARDING_COMPLETED, false)
    }

    // Get home screen route based on gender
    fun getHomeScreenRoute(): String {
        val gender = getUserGender()
        return when (gender?.lowercase()) {
            "Male" -> "Men_home_page"
            "Female" -> "Women_home_page"
            else -> "Start" // Default to start screen if gender not set
        }
    }

    // Clear all preferences (for testing or logout)
    fun clearAllPreferences() {
        sharedPreferences.edit().clear().apply()
    }

}