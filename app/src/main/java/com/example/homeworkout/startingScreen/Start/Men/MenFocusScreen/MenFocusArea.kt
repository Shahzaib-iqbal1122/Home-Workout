package com.example.homeworkout.startingScreen.Start.Men.MenFocusScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.startingScreen.Start.ProgressBarComponent
import com.example.homeworkout.R
import com.example.homeworkout.startingScreen.Start.Men.FullPlanViewModel.PlanViewModel

@Composable
fun menFocusArea(currentProgress: Float = 0.4f,
                 viewModel: PlanViewModel? = null,
                 onNextClick: (String) -> Unit = {}){

    //List of Body Parts
    val allAreas = listOf("Full Body", "Arm", "Chest", "Abs", "Leg")
    var selectedAreas by remember { mutableStateOf<Set<String>>(emptySet()) }

    fun onAreaClick(area: String) {
        selectedAreas = when (area) {
            "Full Body" -> {
                // ✅ Select all if not already all selected, otherwise unselect all
                if (selectedAreas.containsAll(allAreas)) emptySet()
                else allAreas.toSet()
            }
            else -> {
                // ✅ If currently full body is selected, switch to single select
                if (selectedAreas.containsAll(allAreas)) {
                    setOf(area) // only keep the one clicked
                } else {
                    // ✅ Normal single select behavior
                    val newSelection = selectedAreas.toMutableSet()
                    if (newSelection.contains(area))
                        newSelection.remove(area)
                    else {
                        newSelection.clear()
                        newSelection.add(area)
                    }
                    newSelection
                }
            }
        }
    }

    // ✅ Save focus area to ViewModel
    LaunchedEffect(selectedAreas) {
        viewModel?.setArea(selectedAreas.firstOrNull() ?: "")
    }



    //Main Content
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)
        .padding(horizontal = 14.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize(),
            ) {
            // Progress Bar Component
            ProgressBarComponent(progress = currentProgress)

            //Text
            Text(text = "Please choose your focus area",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(top = 34.dp, start = 20.dp, end = 20.dp)
            )

            Spacer(modifier = Modifier.height(62.dp))

            //All body Buttons
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically)
            {
                // List of Left side buttons
                Column(
                    verticalArrangement = Arrangement.spacedBy(30.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    allAreas.forEach { area ->
                        FocusButton(
                            text = area,
                            isSelected = selectedAreas.contains(area),
                            onClick = { onAreaClick(area) }
                        )
                    }
                }


                Spacer(modifier = Modifier.width(10.dp))

                //Body image
                Image(
                    painter = painterResource(id = R.drawable.focus_screen_men),
                    contentDescription = "Body Image",
                    contentScale = ContentScale.FillHeight,
                    modifier = Modifier.height(400.dp).weight(1f)
                )
            }

            Spacer(modifier = Modifier.weight(1f))


            //Next Button
            Button(onClick = { val selected = selectedAreas.firstOrNull() ?: ""
                             onNextClick(selected)},
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 4.dp, end = 4.dp, bottom = 90.dp).height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedAreas != null) Color(0xFFFF4444) else Color(0xFFD0D0D0),
                    disabledContainerColor = Color(0xFFD0D0D0)
                ), enabled = selectedAreas.isNotEmpty()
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
}

@Composable
fun FocusButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(if (isSelected) Color(0xFFFF4444) else Color.White) // ✅ background first
            .border(
                width = 2.dp,
                color = if (isSelected) Color(0xFFFF4444) else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = if (isSelected) Color.White else Color.Black // ✅ white text when selected
        )
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview1() {
    menFocusArea(currentProgress = 0.2f)
}