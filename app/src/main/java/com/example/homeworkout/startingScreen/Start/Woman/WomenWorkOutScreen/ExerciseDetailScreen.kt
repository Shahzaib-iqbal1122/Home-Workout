package com.example.homeworkout.startingScreen.Start.Woman.WomenWorkOutScreen

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import androidx.compose.material3.Icon
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import com.example.homeworkout.AllAds.InterstitialAds.AdManager
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.homeworkout.AllWorkoutViewModel.WorkoutViewModel
import com.example.homeworkout.R
import com.example.homeworkout.uiComposable.AllExercise.ExerciseItem.Exercise
import com.example.homeworkout.uiComposable.BottomAds.BottomAdsSection
import com.example.homeworkout.uiComposable.CircleButton.CircleButton
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun ExerciseDetailScreen(
    viewModel: WorkoutViewModel,
    exercise: Exercise,
    onExerciseDone: () -> Unit,
    currentExerciseIndex: Int,  // 👈 add
    totalExercises: Int,        // 👈 add
    exercisesForDay: List<Exercise>,            // ✅ add this
    navController: NavController?,
    selectedDay: Int,
    completedExercisesMap: MutableMap<Int, MutableList<Boolean>>,
    onNextExercise: () -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
  ) {

    val context = LocalContext.current
    val activity = context as Activity

    val selectedDay by viewModel.selectedDay.collectAsState()
    val completedExercisesMap by viewModel.completedExercisesMap.collectAsState()
    val totalExercises = exercisesForDay.size
    val exercise = exercisesForDay[currentExerciseIndex]


    var timeLeft by remember(exercise) { mutableStateOf(20) } // default 20 sec
    var isDoneVisible by remember(exercise) { mutableStateOf(false) }




    // ✅ Determine how many ads to show based on total exercises
    val adsToShowCount = when {
        totalExercises >= 15 -> 4
        totalExercises >= 11 -> 3
        totalExercises >= 7 -> 2
        else -> 1
    }

    // ✅ Randomly select indexes where ads will show
    val selectedAdIndexes by remember(selectedDay) {
        mutableStateOf(
            (1 until totalExercises - 1)
                .shuffled()
                .take(adsToShowCount)
                .sorted()
        )
    }

    // ✅ Load ad jab screen open ho
    LaunchedEffect(Unit) {
        AdManager.loadAd(context, "WomenWorkout") // apni screen name idhar do
    }




    //Timer Auto Start
    LaunchedEffect(key1 = exercise) {
        timeLeft = 20
        isDoneVisible = false
        var adShown = false



        while (timeLeft > 0) {
            delay(1000)
            timeLeft--;

            if (!adShown && currentExerciseIndex in selectedAdIndexes && timeLeft == 15) {
                AdManager.showAd(activity)
                adShown = true

                // ⏳ Wait a bit, then load next ad for future
                delay(2000)
                AdManager.loadAd(context, "WomenWorkout")
            }
        }


        isDoneVisible = true
    }



    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(30.dp))

            // Lottie Animation
            val composition by rememberLottieComposition(
                LottieCompositionSpec.RawRes(exercise.lottieResId)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp),
                contentAlignment = Alignment.Center
            ) {

                LottieAnimation(
                    composition = composition,
                    iterations = LottieConstants.IterateForever,
                    modifier = Modifier.fillMaxSize()
                )

                // 🔹 Top arrow for going back
                IconButton(
                    onClick =  { onBackPressed() },
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(top = 6.dp)
                        .size(60.dp)
                        .background(Color.LightGray.copy(alpha = 0.3f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack, // ya ap ArrowBack use kar sakte ho
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            // "READY TO GO!" Text
            Text(
                text = "READY TO GO!",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF4444),
                textAlign = TextAlign.Center,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Exercise title
            Text(
                text = exercise.title.uppercase(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Text(
                text = exercise.description.uppercase(),
                fontSize = 22.sp,
                fontWeight = FontWeight.Light,
                color = Color.Black
            )


                Spacer(modifier = Modifier.height(32.dp))


            // Fixed position Box for Timer/Button
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(120.dp)
            ) {
                // Circular Timer with Progress
                if (!isDoneVisible) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(120.dp)
                            .shadow(
                                elevation = 12.dp,
                                shape = CircleShape,
                                clip = false
                            )
                    ) {
                        // White background circle
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .background(Color(0xFFF5F5F5), CircleShape)
                        )

                        // Progress Circle
                        CircularProgressIndicator(
                            modifier = Modifier.size(120.dp),
                            color = Color.Red,
                            strokeWidth = 16.dp,
                            trackColor = Color(0xFFF5F5F5)
                        )

                        // Timer Text
                        Text(
                            text = "$timeLeft",
                            fontSize = 42.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }
                }

                // Done Button
                if (isDoneVisible) {
                    CircleButton(
                        text = "Done",
                        onClick = {
                            // Mark exercise as completed
                            exercisesForDay[currentExerciseIndex].isCompleted.value = true
                            completedExercisesMap[selectedDay]!![currentExerciseIndex] = true


                            // Move to next exercise
                            onNextExercise()
                        },

                        modifier = Modifier.size(120.dp),
                        gradient = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFFFF1744),
                                Color(0xFFFF4081)
                            )
                        )
                    )
                }
                // Arrow slightly right of timer
                IconButton(
                    onClick = { onNextExercise() },
                    modifier = Modifier
                        .align(Alignment.Center)
                        .offset(x = 120.dp) // timer ke right side
                        .size(60.dp)
                        .background(Color.LightGray.copy(alpha = 0.3f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowForward,
                        contentDescription = "Next",
                        tint = Color.Black
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Bottom Ads Section
            BottomAdsSection(screenName = "Home")


        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ExerciseDetailPreview() {
    val dummyExercise = Exercise(
        lottieResId = R.raw.jumping_jack, // raw folder me ye file honi chahiye
        title = "Jumping Jacks",
        description = "x20"
    )

    // Fake data for preview
    val dummyExercises = listOf(dummyExercise)
    val completedMap = mutableMapOf(
        1 to mutableListOf(false)
    )

    ExerciseDetailScreen(
        exercise = dummyExercise,
        onExerciseDone = {},
        currentExerciseIndex = 0,
        totalExercises = 1,
        exercisesForDay = dummyExercises,
        navController = null,
        selectedDay = 1,
        completedExercisesMap = completedMap,
        onNextExercise = {},
        onBackPressed = {},
        viewModel = viewModel(),
        modifier = Modifier
    )
}
