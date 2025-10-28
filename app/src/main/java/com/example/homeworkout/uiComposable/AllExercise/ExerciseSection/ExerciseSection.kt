package com.example.homeworkout.uiComposable.AllExercise.ExerciseSection

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.lazy.items
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.Exercise
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.ExerciseItem

@Composable
fun ExerciseSection(
    exercises: List<Exercise>,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
            .fillMaxWidth()
    ) {
        items(exercises) { exercise ->
            ExerciseItem(exercise = exercise)
        }
    }
}