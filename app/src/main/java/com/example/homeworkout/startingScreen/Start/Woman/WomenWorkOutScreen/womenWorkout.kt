package com.example.homeworkout.startingScreen.Start.Woman.WomenWorkOutScreen

import android.app.Activity
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.homeworkout.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.navigation.NavController
import com.example.homeworkout.AllAds.InterstitialAds.AdManager
import com.example.homeworkout.AllAds.InterstitialAds.AdManager.ShowInterstitialAd
import com.example.homeworkout.AllWorkoutViewModel.WorkoutViewModel
import com.example.homeworkout.AllWorkoutViewModel.WorkoutViewModelFactory
import com.example.homeworkout.UserProgressManager.UserProgressManager
import com.example.homeworkout.uiComposable.AllExercise.DayExerciseData.getExercisesForDay
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.Exercise
import com.example.homeworkout.uiComposable.AllExercise.ExerciseSection.ExerciseSection
import com.example.homeworkout.uiComposable.BottomAds.BottomAdsSection
import com.example.homeworkout.uiComposable.StartButton.StartButton
import com.example.homeworkout.uiComposable.dayButton.DayButton
import com.example.homeworkout.uiComposable.topimage.TopImageSection
import kotlinx.coroutines.launch

@Composable
fun WomenWorkout(navController: NavController ) {


    val context = LocalContext.current
    val activity = context as Activity
    ShowInterstitialAd(context, activity, "WomenWorkout")

    // ✅ Create ViewModel with Factory (so it gets context)
    val workoutViewModel: WorkoutViewModel = viewModel(
        factory = WorkoutViewModelFactory(context)
    )

    val scope = rememberCoroutineScope()
    val progressManager = remember { UserProgressManager(context) }

    // ✅ Observe ViewModel states
    val selectedDay by workoutViewModel.selectedDay.collectAsState()
    val currentExerciseIndex by workoutViewModel.currentExerciseIndex.collectAsState()
    val completedExercisesMap by workoutViewModel.completedExercisesMap.collectAsState()
    val isLoading by workoutViewModel.isLoading.collectAsState()

    // ✅ Load progress once
    LaunchedEffect(Unit) {
        workoutViewModel.loadUserProgress()
    }



    // ✅ Show loading screen
    if (isLoading || completedExercisesMap == null) {
        Box(
            modifier = Modifier.fillMaxSize().background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFFFF4444))
        }
        return
    }

        // ✅ Initialize current day if not exists
        if (completedExercisesMap!![selectedDay] == null) {
            completedExercisesMap!![selectedDay] =
                MutableList(getExercisesForDay(selectedDay).size) { false }
        }

        // ✅ Create exercises with saved completion state
        val baseExercises = getExercisesForDay(selectedDay)
        val exercisesForDay = remember(selectedDay, completedExercisesMap) {
            val savedStates =
                completedExercisesMap!![selectedDay] ?: MutableList(baseExercises.size) { false }
            baseExercises.mapIndexed { index, it ->
                Exercise(
                    lottieResId = it.lottieResId,
                    title = it.title,
                    description = it.description,
                    isCompleted = mutableStateOf(savedStates.getOrNull(index) ?: false),
                    day = it.day
                )
            }
        }


        // ✅ Auto-scroll to selected day when it changes
        val scrollState = rememberScrollState()
        LaunchedEffect(selectedDay) {
            // Scroll to show selected day (approximate calculation)
            val targetScroll = (selectedDay - 1) * 92 // 80dp width + 12dp spacing
            scrollState.animateScrollTo(targetScroll)
        }



    // ✅ Screen Switch
    if (currentExerciseIndex != null) {
        // Detail Screen
        ExerciseDetailScreen(
            viewModel = workoutViewModel,
            exercise = exercisesForDay[currentExerciseIndex!!],
            currentExerciseIndex = currentExerciseIndex!!,
            totalExercises = exercisesForDay.size,
            onExerciseDone = {
                workoutViewModel.markExerciseDone(exercisesForDay)
                val isFinished = workoutViewModel.moveToNextExercise(exercisesForDay)

                if (isFinished && selectedDay < 28) {
                    workoutViewModel.selectDay(selectedDay + 1)
                }
            },
            navController = navController,
            selectedDay = selectedDay,
            completedExercisesMap = completedExercisesMap,
            onNextExercise = {
                workoutViewModel.moveToNextExercise(exercisesForDay)
            },
            modifier = Modifier,
            exercisesForDay = exercisesForDay,
            onBackPressed = {
                workoutViewModel.closeExerciseDetail()
            }
        )
    }  else {
        //Main Ui Context
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Top image
                    TopImageSection(R.drawable.women_workout_screen_in)

                    // White Rounded Section
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .offset(y = (-40).dp)
                            .background(
                                color = Color.White,
                                shape = RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp)
                            )
                    ) {
                        Column(modifier = Modifier) {
                            Column(modifier = Modifier.padding(16.dp)) {

                                // Horizontal scrollable day buttons
                                val scrollState = rememberScrollState()
                                Row(
                                    modifier = Modifier.horizontalScroll(scrollState),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {

                                    for (i in 1..28) {
                                        val allCompleted =
                                            completedExercisesMap!![i]?.all { it } ?: false
                                        DayButton(
                                            dayNumber = i,
                                            backgroundColor = if (allCompleted) Color.Red else Color(
                                                0xFFE0E0E0
                                            ),
                                            textColor = if (allCompleted) Color.White else Color.Black,
                                            isSelected = i == selectedDay,
                                            onClick = {
                                                workoutViewModel.selectDay(i)

                                            }

                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                    }
                                }
                            }



                            Spacer(modifier = Modifier.height(20.dp))

                            // Exercise list
                            ExerciseSection(
                                exercises = exercisesForDay,
                                modifier = Modifier.weight(1f)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Start Button
                            StartButton(
                                onClick = { workoutViewModel.startWorkout(exercisesForDay) },
                                text = "Start Workout",
                                gradientColors = listOf(Color(0xFFF81F86), Color(0xFFFF4444)),
                                textColor = Color.Black,
                                height = 60
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // Bottom Ads
                            BottomAdsSection(screenName = "WomenWorkout")
                        }
                    }
                }

                // Back Button overlay on top left
                IconButton(
                    onClick = {
                        // ✅ Save before navigating back
                        scope.launch {
                            progressManager.saveProgress(completedExercisesMap!!)
                        }
                        navController.navigate("Women_home_page")
                    },
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 16.dp, top = 40.dp)
                        .size(60.dp)
                        .background(Color.LightGray.copy(alpha = 0.3f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            }
        }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WomenWorkoutPreview123() {
    WomenWorkout(
        navController = TODO()
    )
}