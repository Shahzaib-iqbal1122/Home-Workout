package com.example.homeworkout.startingScreen.Start.Woman.FullBodyScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.startingScreen.Start.ProgressBarComponent
import com.example.homeworkout.R
import com.example.homeworkout.startingScreen.Start.Men.FullPlanViewModel.PlanViewModel

@Composable
fun WomenFullBody(currentProgress: Float = 0.6f,
             viewModel: PlanViewModel? = null,
             onNextClick: (String) -> Unit = {}) {


    var selectedGoal by remember { mutableStateOf<String?>(null) }
    //goals
    val goals = listOf(
        Goal("Lose Weight",R.drawable.women_loose_weight ),
        Goal("Build Muscle",R.drawable.women_build_muscle ),
        Goal("Keep Fit",R.drawable.women_keep_fit )
    )

    LaunchedEffect(selectedGoal) {
        selectedGoal?.let {
            viewModel?.setGoal(it)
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

        //Text
        Text(
            text = "What are your main goals?",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier
                .padding(top = 34.dp, start = 20.dp, end = 20.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(18.dp))

        //Goals Card
        Column(verticalArrangement = Arrangement.spacedBy(15.dp),
            modifier = Modifier.fillMaxWidth().padding(20.dp))
        {
            goals.forEach { goal ->
                GoalCard(
                    goal = goal,
                    isSelected = goal.title == selectedGoal,
                    onClick = {selectedGoal= goal.title}

                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))


        //next button
        Button(onClick = { selectedGoal?.let { onNextClick(it) }},
            modifier = Modifier.fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 90.dp).height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedGoal != null) Color(0xFFFF4444) else Color(0xFFD0D0D0),
                disabledContainerColor = Color(0xFFD0D0D0)
            ), enabled = selectedGoal != null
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

//Goal Data Class
data class Goal(val title:String, val imageRes: Int)


// 🎨 Single Goal Card
@Composable
fun GoalCard(goal: Goal, isSelected: Boolean, onClick: () -> Unit) {
    val borderColor = if (isSelected) Color(0xFFFF4444) else Color(0xFFE0E0E0)
    val backgroundColor = if (isSelected) Color(0xFFFF4444) else Color.White

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(backgroundColor)
            .border(2.dp, borderColor, RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = goal.title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else Color.Black,
            modifier = Modifier.padding(start = 10.dp)
        )

        Image(
            painter = painterResource(id = goal.imageRes),
            contentDescription = goal.title,
            modifier = Modifier
                .fillMaxHeight() // 👈 take full height of card
                .aspectRatio(1f) // 👈 keeps image square (no stretch)
                .clip(RoundedCornerShape(14.dp)), // 👈 match corners
            contentScale = ContentScale.FillBounds
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview2() {
    WomenFullBody(
        currentProgress = 0.6f
    )
}