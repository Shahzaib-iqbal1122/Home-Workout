package com.example.homeworkout.startingScreen.Start.Men.WeightAndHeight

import androidx.compose.foundation.background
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
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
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
import kotlin.math.roundToInt

@Composable
fun WeightAndHeight(currentProgress: Float = 1.0f,
                    viewModel: PlanViewModel,
                      onNextClick: () -> Unit = {})  {

    var isKg by remember { mutableStateOf(false) }
    var isCm by remember { mutableStateOf(false) }

    var weight by remember { mutableStateOf(165f) }
    var height by remember { mutableStateOf(175f) } // default height in cm


    // ✅ Update ViewModel only when values change
    LaunchedEffect(weight, height, isKg, isCm) {
        val weightUnit = if (isKg) "Kg" else "lbs"
        val heightUnit = if (isCm) "cm" else "ft"

        val weightValue = if (isKg) weight else weight * 2.205f // convert kg→lbs if needed
        val heightValue = if (isCm) height else height / 30.48f // convert cm→ft if needed

        viewModel.setWeight("${"%.1f".format(weightValue)} $weightUnit")
        viewModel.setHeight("${"%.1f".format(heightValue)} $heightUnit")
    }


    //Main Content
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Progress Bar Component
        ProgressBarComponent(progress = currentProgress)

        Spacer(modifier = Modifier.height(28.dp))

        // Title
        Text(
            text = "What’s your record?",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
        )

        Text(
            text = "We’ll customize your workout \n just share a few details",
            fontSize = 18.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(38.dp))

        // Weight Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Weight",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            UnitSwitch(
                leftLabel = "kg",
                rightLabel = "lbs",
                isRightSelected = !isKg,
                onSwitch = { isKg = !it }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = String.format("%.1f %s", weight, if (isKg) "kg" else "lbs"),
            fontSize = 45.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFF4444),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Slider(
            value = weight,
            onValueChange = { weight = it },
            valueRange = if (isKg) 30f..240f else 66f..530f,
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFFF4444),
                activeTrackColor = Color(0xFFFF4444)
            ),
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(38.dp))

        // Height Section
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Height",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            UnitSwitch(
                leftLabel = "cm",
                rightLabel = "ft",
                isRightSelected = !isCm,
                onSwitch = { isCm = !it }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

         // Height Display Text
        if (isCm) {
            Text(
                text = "${height.roundToInt()} cm",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF4444),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        } else {
            val totalInches = height / 2.54f
            val ft = (totalInches / 12).toInt()
            val inch = (totalInches % 12).roundToInt()
            Text(
                text = "$ft ft $inch in",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF4444),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        // Height Slider
        Slider(
            value = height,
            onValueChange = { height = it },
            valueRange = if (isCm) 91f..244f else 91f..244f, // 👈 same range, 3.0–8.0 ft in cm
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFFF4444),
                activeTrackColor = Color(0xFFFF4444)
            ),
            modifier = Modifier.padding(horizontal = 20.dp)
        )


        Spacer(modifier = Modifier.weight(1f))

        //next button
        Button(onClick =  onNextClick,
            modifier = Modifier.fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 90.dp).height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (height > 0 && weight > 0) Color(0xFFFF4444) else Color(0xFFD0D0D0),
                disabledContainerColor = Color(0xFFD0D0D0)
            )
        ) {
            Text(
                text = "Generate Plan",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ✅ Unit switch component
@Composable
fun UnitSwitch(
    leftLabel: String,
    rightLabel: String,
    isRightSelected: Boolean,
    onSwitch: (Boolean) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        UnitButton(label = leftLabel, isSelected = !isRightSelected) { onSwitch(false) }
        Spacer(modifier = Modifier.width(8.dp))
        UnitButton(label = rightLabel, isSelected = isRightSelected) { onSwitch(true) }
    }
}

@Composable
fun UnitButton(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) Color(0xFFFF4444) else Color(0xFFF5F5F5))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) Color.White else Color.Black,
            fontWeight = FontWeight.SemiBold
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview5() {
    WeightAndHeight(
        currentProgress = 1.0f,
        viewModel = TODO(),
        onNextClick = TODO(),
    )
}