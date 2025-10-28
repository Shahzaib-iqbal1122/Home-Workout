package com.example.homeworkout.startingScreen.Start.Woman.FullPlanViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PlanViewModel : ViewModel() {

    var selectedAreas by mutableStateOf("")
        private set

    var selectedGoal by mutableStateOf("")
        private set

    var selectedLevel by mutableStateOf("")
        private set

    var updateWeight by mutableStateOf("")
        private set

    var updateHeight by mutableStateOf("")
        private set



    // --- setters ---
    fun setArea(value: String) {
        selectedAreas = value
    }

    fun setGoal(value: String) {
        selectedGoal = value
    }

    fun setLevel(value: String) {
        selectedLevel = value
    }

    fun setHeight(value: String) {
        updateHeight = value
    }

    fun setWeight(value: String) {
        updateWeight = value
    }







}