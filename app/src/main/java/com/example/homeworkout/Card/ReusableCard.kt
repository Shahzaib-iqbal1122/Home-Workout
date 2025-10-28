package com.example.homeworkout.Card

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
fun ReusableCard(
    title: String,
    description: String,
    imageRes: Int,
    modifier: Modifier = Modifier,
    gradientColors: List<Color> = listOf(Color(0xFF0057FF), Color(0xFF3F628D)),
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .width(380.dp)
            .height(260.dp)
            .shadow(
                elevation = 12.dp,
                spotColor = Color.Black.copy(alpha = 0.4f),
                ambientColor = Color.Black.copy(alpha = 0.25f),
                shape = RoundedCornerShape(24.dp),
                clip = false
            )
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(colors = gradientColors)
            )
            .clickable { onClick() }
    ) {
        // Image positioned at right-center
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = "Workout image",
            modifier = Modifier
                .size(170.dp, 280.dp)
                .align(Alignment.CenterEnd)
                .clip(RoundedCornerShape(16.dp))
        )

        // Content column with text
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Top title text
            Text(
                text = title,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                lineHeight = 32.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            // Bottom description text
            Text(
                text = description,
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.95f),
                lineHeight = 20.sp,
                modifier = Modifier.fillMaxWidth(0.85f)
            )
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CardPreview() {
    ReusableCard(
        title = "FULL\nBODY 7X4\nCHALLENGE",
        description = "Start your body-toning journey\n to target all muscle groups and\n build your dream body in 4 weeks!",
        imageRes = R.drawable.women_final_screen
    )
}

//Card(
//title = "YOGA SESSION",
//description = "Relax and stretch",
//imageRes = R.drawable.yoga,
//gradientColors = listOf(Color(0xFF10B981), Color(0xFF34D399))
//)

//card inside image size 360x600






