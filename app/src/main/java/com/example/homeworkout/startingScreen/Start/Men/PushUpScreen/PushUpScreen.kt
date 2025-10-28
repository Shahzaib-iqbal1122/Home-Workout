package com.example.homeworkout.startingScreen.Start.Men.PushUpScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.startingScreen.Start.Men.FullPlanViewModel.PlanViewModel
import com.example.homeworkout.startingScreen.Start.ProgressBarComponent

@Composable
fun PushUpScreen(currentProgress: Float = 0.8f,
                 viewModel: PlanViewModel,
                 onNextClick: (String) -> Unit = {}){

    var selectedLevel by remember { mutableStateOf<String?>(null) }

    val levels = listOf(
        Level("\uD83E\uDD48 Silver", "Start with 5–8 push-ups"),
        Level("\uD83E\uDD47 Gold", "Try 8–12 push-ups"),
        Level("\uD83C\uDFC6 Immortal", "Go for 15 or more!")
    )

    // ✅ Fix: use setLevel instead of setGoal
    LaunchedEffect(selectedLevel) {
        selectedLevel?.let {
            viewModel.setLevel(it)
        }
    }



    //Main Content
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Progress Bar Component
        ProgressBarComponent(progress = currentProgress)

        Spacer(modifier = Modifier.height(18.dp))

        // Title
        Text(
            text = "How many push-ups\ncan you do in one go?",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        // Options List
        Column(
            verticalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            levels.forEach { level ->
                LevelCard(
                    level = level,
                    isSelected = level.title == selectedLevel,
                    onClick = { selectedLevel = level.title }
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        //next button
        Button(onClick = { selectedLevel?.let { onNextClick(it) }},
            modifier = Modifier.fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 90.dp).height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedLevel != null) Color(0xFFFF4444) else Color(0xFFD0D0D0),
                disabledContainerColor = Color(0xFFD0D0D0)
            ), enabled = selectedLevel != null
        ) {
            Text(
                text = "NEXT",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

//motivate Data Class
// ✅ Data class for push-up level
data class Level(val title: String, val description: String)

@Composable
fun LevelCard(level: Level, isSelected: Boolean, onClick: () -> Unit) {
    val borderColor = if (isSelected) Color(0xFFFF4444) else Color(0xFFE0E0E0)
    val backgroundColor = if (isSelected) Color(0xFFFF4444) else Color.White
    val textColor = if (isSelected) Color.White else Color.Black
    val subTextColor = if (isSelected) Color.White.copy(alpha = 0.9f) else Color.Gray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(backgroundColor)
            .border(2.dp, borderColor, RoundedCornerShape(28.dp))
            .clickable { onClick() }
            .padding(horizontal = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column  {
            Text(
                text = level.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = level.description,
                fontSize = 14.sp,
                color = subTextColor,
                modifier = Modifier.padding(start = 35.dp)
            )
        }

        if (isSelected) {
            Text(
                text = "✓",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview4() {
    PushUpScreen(
        currentProgress = 0.8f,
        viewModel = TODO(),
        onNextClick = TODO()
    )
}