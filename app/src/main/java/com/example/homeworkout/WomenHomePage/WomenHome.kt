package com.example.homeworkout.WomenHomePage


import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import com.example.homeworkout.Card.ReusableCard
import com.example.homeworkout.R
import com.example.homeworkout.uiComposable.CardHomePage.HomePageCard
import com.example.homeworkout.uiComposable.HomePage.BodyFocusTabRow
import com.example.homeworkout.uiComposable.HomePage.WorkoutCategoryList

@Composable
fun WomenHome(navController: NavController) {
    val verticalScroll = rememberScrollState()
    val categories = listOf("Abs", "Arm", "Chest", "Leg", "Shoulder")
    var selectedCategory by remember { mutableStateOf(categories.first()) }



    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White) // ✅ Background set to white
            .verticalScroll(verticalScroll)
            .padding(4.dp)
    ) {
        // 🟣 Extra top spacing
        Spacer(modifier = Modifier.height(30.dp))

        // 🟣 Top Section
        Text(
            text = "Women Workout",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Start, // 👈 center align text
            modifier = Modifier
                .fillMaxWidth()            // 👈 ensures text takes full width for centering
                .padding(start = 10.dp)
        )

        Spacer(modifier = Modifier.height(25.dp))

        BodyFocusTabRow(
            categories = categories,
            selectedCategory = selectedCategory,
            onCategorySelected = { selectedCategory = it }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Column(
        ) {
            WorkoutCategoryList(
                category = selectedCategory,
                onCardClick = { title ->
                    // 👉 navigate here later
                    // navController.navigate("ExerciseDetail/$title")
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        // 🟣 Horizontal List of Cards
        val cards = listOf(
            Triple(
                "FULL\nBODY 7X4\nCHALLENGE",
                "Tone your body and target all muscle groups!",
                R.drawable.women_final_screen
            ),
            Triple(
                "YOGA\nSESSION",
                "Calm your mind and stretch your body.",
                R.drawable.women_final_screen
            ),
            Triple(
                "ABS\nWORKOUT",
                "Strengthen your core and define abs.",
                R.drawable.women_final_screen
            ),
            Triple(
                "LEG\nDAY",
                "Shape and strengthen your lower body.",
                R.drawable.women_final_screen
            )
        )

        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            items(cards.size) { index ->
                val (title, description, image) = cards[index]
                HomePageCard(
                    title = title,
                    description = description,
                    imageRes = image,
                    modifier = Modifier
                        .width(320.dp)
                        .height(240.dp),
                    gradientColors = when (index) {
                        0 -> listOf(Color(0xFF6A33F3), Color(0xFF0057FF))
                        1 -> listOf(Color(0xFF10B9A0), Color(0xFF2CF3AD))
                        2 -> listOf(Color(0xFF05FAF2), Color(0xFFDEEC14))
                        else -> listOf(Color(0xFF8E2DE2), Color(0xFFE0001A))
                    },
                    onClick = {
                        when (index) {
                            0 -> navController.navigate("women_workout")
                            1 -> navController.navigate("women_yoga_workout")
                            2 -> navController.navigate("women_abs_workout")
                            3 -> navController.navigate("women_leg_workout")
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))







        }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WomenHomePreview() {
    WomenHome(
        navController = rememberNavController()
    )
}
