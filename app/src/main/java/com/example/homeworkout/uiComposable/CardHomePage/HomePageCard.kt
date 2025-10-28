package com.example.homeworkout.uiComposable.CardHomePage

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.R

@Composable
fun HomePageCard(title: String,
                 description: String,
                 imageRes: Int,
                 gradientColors: List<Color>,
                 modifier: Modifier = Modifier,
                 onClick: () -> Unit = {}) {


    Card(
        modifier = modifier
            .padding(8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = Brush.horizontalGradient(colors = gradientColors))
                .clip(RoundedCornerShape(24.dp))
        ) {
            // 🟣 Image on right-center (not cropped)
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = "Workout image",
                modifier = Modifier
                    .size(170.dp, 270.dp)
                    .align(Alignment.CenterEnd)
                    .clip(RoundedCornerShape(16.dp))
                    .padding(start = 40.dp, top = 20.dp)
            )

            // 🟣 Title (top-left)
            Text(
                text = title,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 24.sp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(start = 16.dp, top = 16.dp, end = 80.dp) // leave space for image
            )

            // 🟣 Description (bottom-left)
            Text(
                text = description,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 14.sp,
                lineHeight = 18.sp,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = 16.dp, bottom = 16.dp, end = 80.dp)
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomePageCardPrview() {
    HomePageCard(
        title = "FULL\nBODY 7X4\nCHALLENGE",
        description = "Tone your body and target all muscle groups!",
        imageRes = R.drawable.women_final_screen,
        gradientColors = listOf(Color(0xFF6A33F3), Color(0xFF0057FF)),
        modifier = Modifier
            .width(320.dp)
            .height(240.dp)
    )
}