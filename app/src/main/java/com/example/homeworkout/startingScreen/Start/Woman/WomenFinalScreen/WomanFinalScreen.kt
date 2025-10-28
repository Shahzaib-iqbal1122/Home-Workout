package com.example.homeworkout.startingScreen.Start.Woman.WomenFinalScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.Card.ReusableCard
import com.example.homeworkout.R

@Composable
fun WomanFinalScreen(
    onStartNowClick: () -> Unit = {},
    onGoHomeClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(100.dp))


            // 📝 Title
            Text(
                text = "Your plan is all set",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ✨ Subtitle
            Text(
                text = "We’ve picked the perfect plan for you",
                fontSize = 18.sp,
                color = Color.Black.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(92.dp))

            // 💳 Reusable Card
            ReusableCard(
                title = "FULL\nBODY 7X4\nCHALLENGE",
                description = "Start your fitness journey to\ntone every muscle and achieve\nyour dream body in 4 weeks!",
                imageRes = R.drawable.women_final_screen,
                gradientColors = listOf(Color(0xFF6A33F3), Color(0xFF0057FF)),
                onClick = { onStartNowClick() }
            )

            Spacer(modifier = Modifier.height(110.dp))

            // 🚀 Start Now Button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color(0xFF6A33F3), Color(0xFF0057FF))
                        )
                    )
                    .clickable { onStartNowClick() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "START NOW",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 🏠 Go to homepage
            Text(
                text = "Go to homepage",
                fontSize = 20.sp,
                color = Color.Black.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .clickable { onGoHomeClick() }
                    .padding(vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewWomanFinalScreen() {
    WomanFinalScreen()
}

// ============================================
// USAGE EXAMPLE WITH NAVIGATION
// ============================================

/*
// In your MainActivity or Navigation Graph:

@Composable
fun NavigationExample(navController: NavController) {
    WomanFinalScreen(
        onStartNowClick = {
            // Navigate to workout screen
            navController.navigate("workout_home")
        },
        onGoHomeClick = {
            // Navigate to home screen
            navController.navigate("home") {
                popUpTo("start") { inclusive = true }
            }
        }
    )
}
*/

// ============================================
// IMAGES REQUIRED
// ============================================

/*
Add these images in res/drawable/:
1. men_with_tablet.png (or .jpg) - Top image of man holding tablet
2. women_final_screen.png - Card image (360x600px recommended)

If images don't exist, you can:
- Use placeholder images
- Download similar fitness images
- Use vector drawables
*/