package com.example.homeworkout.uiComposable.AllExercise.ExerciseItem

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.*
import com.example.homeworkout.R
import com.example.homeworkout.uiComposable.TicCircle.TicCircle


data class Exercise(
    val lottieResId: Int, // Lottie file resource
    val title: String,
    val description: String,
    var isCompleted: MutableState<Boolean> = mutableStateOf(false),
    val day: Int = 1,
    val nextExerciseId: Int? = null
)

@Composable
fun  ExerciseItem(exercise: Exercise) {
    val tickState = remember { mutableStateOf(exercise.isCompleted) }


    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent) // transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(exercise.lottieResId))
            LottieAnimation(
                composition,
                iterations = LottieConstants.IterateForever,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.width(20.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = exercise.title,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(15.dp))


                Text(
                    text = exercise.description,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
            // 🔹 Tic circle at end-center
            Spacer(modifier = Modifier.width(18.dp)) // 👈 extra gap to push tic left
            // 🔹 TicCircle overlay at end-center slightly left
            Box(
                modifier = Modifier
                    .padding(end = 30.dp) // 👈 adjust to shift left
            ) {
                TicCircle(
                    tickColor = if(exercise.isCompleted.value) Color.White else Color.Black,
                    backgroundColor = if(exercise.isCompleted.value) Color.Red else Color.White,
                    size = 30
                )
            }
        }
        // 🔹 Horizontal line at bottom of card
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .padding(horizontal = 35.dp)
                .background(Color.LightGray)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseItemPreview() {
    val sampleExercises = listOf(
        Exercise(R.raw.jumping_jack, "Jumping Jacks", " x20"),
        Exercise(R.raw.push_ups, "Push Ups", "x20"),
        Exercise(R.raw.burpee_and_jump, "Squats", "x20")
    )

    Column {
        for (exercise in sampleExercises) {
            ExerciseItem(exercise)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}