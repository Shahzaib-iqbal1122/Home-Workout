package com.example.homeworkout.uiComposable.TicCircle

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TicCircle(tickColor: Color = Color.Black, backgroundColor: Color = Color.Green, size: Int = 40) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size.dp)
            .border(width = 2.dp, color = Color.White, shape = CircleShape) // black border
            .background(color = backgroundColor, shape = CircleShape)
    ) {
        Text(
            text = "✓",
            color = tickColor,
            fontSize = 18.sp
        )
    }
}