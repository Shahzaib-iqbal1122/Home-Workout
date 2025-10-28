package com.example.homeworkout.uiComposable.AllExercise.DayButtonSelection

import androidx.compose.runtime.Composable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.homeworkout.uiComposable.dayButton.DayButton

@Composable
fun DayButtonsSection(totalDays: Int = 28,
                      selectedDay: MutableState<Int>,
                      onDaySelected: (Int) -> Unit,
                      areAllExercisesCompleted: (Int) -> Boolean
                      ) {

    val scrollState = rememberScrollState()

    Row(modifier = Modifier.horizontalScroll(scrollState)) {
        for (i in 1..totalDays) {
            DayButton(
                dayNumber = i,
                backgroundColor = if(areAllExercisesCompleted(i)) Color.Red else Color(0xFFE0E0E0),
                onClick = {
                    selectedDay.value = i
                    onDaySelected(i)
                }
            )
            Spacer(modifier = Modifier.width(12.dp))
        }
    }
}
