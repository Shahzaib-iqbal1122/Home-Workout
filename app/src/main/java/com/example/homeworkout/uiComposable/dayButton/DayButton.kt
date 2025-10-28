package com.example.homeworkout.uiComposable.dayButton

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.startingScreen.Start.Woman.WomenWorkOutScreen.WomenWorkout

@Composable
fun DayButton(
    dayNumber: Int,
    backgroundColor: Color = Color.LightGray,
    textColor: Color = Color.Black,
    isSelected: Boolean = false,
    onClick: () -> Unit
)  {
    Box(
        modifier = Modifier
            .width(80.dp)   // width thodi zyada
            .height(40.dp)  // height thodi kam
            .shadow(14.dp, RoundedCornerShape(40.dp)) // right & bottom shadow
            .background(backgroundColor, RoundedCornerShape(40.dp))
            .then(
                // ✅ Add red border if selected
                if (isSelected) {
                    Modifier.border(
                        width = 3.dp,
                        color = Color.Red,
                        shape = RoundedCornerShape(40.dp)
                    )
                } else {
                    Modifier
                }
            )

            .clickable { onClick() },
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        Text(
            text = "Day $dayNumber",
            color = textColor,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DayButtonPreview() {
    val days = remember { (1..5).toList() }
    Row {
        for (day in days) {
            DayButton(
                dayNumber = day,
                isSelected = day == 2, // Day 2 selected
                onClick = {}
            )
            Spacer(modifier = Modifier.width(12.dp))
        }
    }
}
