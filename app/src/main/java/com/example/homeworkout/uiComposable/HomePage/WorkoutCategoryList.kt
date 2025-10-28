package com.example.homeworkout.uiComposable.HomePage

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.R
import com.example.homeworkout.uiComposable.LightningIcons.LightningIcons

// 👇 Custom data class for cleaner structure
data class WorkoutItem(
    val title: String,
    val description: String,
    val imageRes: Int,
    val level: Int
)


@Composable
fun WorkoutCategoryList(category: String, onCardClick: (String) -> Unit) {
    val data = when (category) {
        "Abs" -> listOf(
            WorkoutItem("Abs Beginner", "12x • 20 mins", R.drawable.women_abs_1, 1),
            WorkoutItem("Abs Intermediate", "10x • 25 mins", R.drawable.women_abs_2, 2),
            WorkoutItem("Abs Advanced", "14x • 30 mins", R.drawable.women_abs_3, 3)
        )
        "Arm" -> listOf(
            WorkoutItem("Arm Beginner", "8x • 15 mins", R.drawable.women_abs_1, 1),
            WorkoutItem("Arm Intermediate", "10x • 18 mins", R.drawable.women_abs_2, 2),
            WorkoutItem("Arm Advanced", "12x • 22 mins", R.drawable.women_abs_3, 3)
        )
        "Chest" -> listOf(
            WorkoutItem("Chest Beginner", "10x • 15 mins", R.drawable.women_abs_1, 1),
            WorkoutItem("Chest Intermediate", "12x • 20 mins", R.drawable.women_abs_2, 2),
            WorkoutItem("Chest Advanced", "15x • 25 mins", R.drawable.women_abs_3, 3)
        )
        "Leg" -> listOf(
            WorkoutItem("Leg Beginner", "10x • 18 mins", R.drawable.women_abs_1, 1),
            WorkoutItem("Leg Intermediate", "12x • 22 mins", R.drawable.women_abs_2, 2),
            WorkoutItem("Leg Advanced", "14x • 26 mins", R.drawable.women_abs_3, 3)
        )
        "Shoulder" -> listOf(
            WorkoutItem("Shoulder Beginner", "9x • 15 mins", R.drawable.women_abs_1, 1),
            WorkoutItem("Shoulder Intermediate", "11x • 20 mins", R.drawable.women_abs_2, 2),
            WorkoutItem("Shoulder Advanced", "13x • 24 mins", R.drawable.women_abs_3, 3)
        )
        else -> emptyList()
    }

    Column {
        data.forEachIndexed { index, item ->
            WorkoutCategoryCard(
                title = item.title,
                description = item.description,
                imageRes = item.imageRes,
                level = item.level
            ) { onCardClick(item.title) }

            if (index != data.lastIndex) {
                Divider(
                    color = Color.LightGray,
                    thickness = 1.dp,
                    modifier = Modifier.padding(start = 120.dp, end = 30.dp)
                )
            }

        }
    }
}

@Composable
fun WorkoutCategoryCard(title: String, description: String, imageRes: Int, level: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .clickable { onClick() }
            .padding(start = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier
                .size(110.dp)
                .clip(RoundedCornerShape(12.dp))
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 4.dp)
            )
            Spacer(modifier = Modifier.height(1.dp))
            // 👇 Now desc is shown just below title
            Text(
                text = description,
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 1.dp, bottom = 8.dp)
            )
            Row {
                LightningIcons(level)
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, showSystemUi = true)
@Composable
fun WorkoutCategoryListPreview() {
    androidx.compose.material3.MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F8F8))
                .padding(16.dp)
        ) {
            WorkoutCategoryList(category = "Abs", onCardClick = {})
        }
    }
}
