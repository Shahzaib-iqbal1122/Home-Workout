package com.example.homeworkout.AllWorkoutViewModel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.homeworkout.UserProgressManager.UserProgressManager
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.Exercise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WorkoutViewModel(private val context: Context) :ViewModel(){

    // ✅ User progress manager instance
    private val progressManager = UserProgressManager(context)

    // ✅ Current selected day
    private val _selectedDay = MutableStateFlow(1)
    val selectedDay: StateFlow<Int> = _selectedDay

    // ✅ Current exercise index (null = not in exercise detail)
    private val _currentExerciseIndex = MutableStateFlow<Int?>(null)
    val currentExerciseIndex: StateFlow<Int?> = _currentExerciseIndex

    // ✅ Map of completed exercises for all days
    private val _completedExercisesMap =
        MutableStateFlow<MutableMap<Int, MutableList<Boolean>>>(mutableMapOf())
    val completedExercisesMap: StateFlow<MutableMap<Int, MutableList<Boolean>>> = _completedExercisesMap

    // ✅ Loading state
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    // ✅ Load user progress from DataStore
    fun loadUserProgress() {
        viewModelScope.launch {
            val data = progressManager.loadProgress()
            _completedExercisesMap.value = data.toMutableMap()
            _isLoading.value = false
        }
    }

    // ✅ Save progress to DataStore
    fun saveUserProgress() {
        viewModelScope.launch {
            progressManager.saveProgress(_completedExercisesMap.value)
        }
    }

    // ✅ Change selected day
    fun selectDay(day: Int) {
        _selectedDay.value = day
    }

    // ✅ Start exercise (open ExerciseDetailScreen)
    fun startWorkout(exercisesForDay: List<Exercise>) {
        val firstIncompleteIndex = exercisesForDay.indexOfFirst { !it.isCompleted.value }
        _currentExerciseIndex.value = if (firstIncompleteIndex == -1) 0 else firstIncompleteIndex
    }

    // ✅ Go back to main day list
    fun closeExerciseDetail() {
        _currentExerciseIndex.value = null
    }

    // ✅ Mark current exercise as done
    fun markExerciseDone(exercisesForDay: List<Exercise>) {
        val day = _selectedDay.value
        val index = _currentExerciseIndex.value ?: return

        val map = _completedExercisesMap.value
        val list = map[day] ?: MutableList(exercisesForDay.size) { false }

        list[index] = true
        map[day] = list
        _completedExercisesMap.value = map

        saveUserProgress() // 🧠 save immediately
    }

    // ✅ Move to next exercise (or finish day)
    fun moveToNextExercise(exercisesForDay: List<Exercise>): Boolean {
        val index = _currentExerciseIndex.value ?: return false
        val nextIndex = index + 1

        return if (nextIndex < exercisesForDay.size) {
            _currentExerciseIndex.value = nextIndex
            false // workout not finished yet
        } else {
            _currentExerciseIndex.value = null
            true // all done
        }
    }


}