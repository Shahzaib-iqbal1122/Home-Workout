package com.example.homeworkout.startingScreen.SplashScreen

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.R
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.homeworkout.UserPreferencesManager.UserPreferencesManager
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController : NavController ){

    val context = LocalContext.current

    //animation progress
    var progress by remember { mutableStateOf(0f) }
    val prefsManager = remember { UserPreferencesManager(context) }

    //Aplha animation for logo
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val alphaAim by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // Navigate after delay
    LaunchedEffect(Unit) {
        // Progress bar animation
        for (i in 1..100) {
            progress = i / 100f
            delay(40)
        }
        delay(500)

        // ✅ Check if user has completed onboarding
        if (prefsManager.isOnboardingCompleted()) {
            // Returning user - check gender and navigate to home
            val gender = prefsManager.getUserGender()

            val homeRoute = when (gender?.lowercase()) {
                "male" -> "Men_home_page"      // ← Men ka home page
                "female" -> "Women_home_page"   // ← Women ka home page
                else -> "Start"                 // ← Agar gender save nahi hai
            }

            navController.navigate(homeRoute) {
                popUpTo("splash") { inclusive = true }
            }
        } else {
            // First time user - go to Start screen
            navController.navigate("Start") {
                popUpTo("splash") { inclusive = true }
            }
        }
    }

    //Image
    Box(modifier = Modifier.fillMaxSize()) {
        //Background Image
        Image(painter = painterResource(id = R.drawable.splashscreen_pic),
            contentDescription = "Splash Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
            )

        Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.5f)))

        //Centered Content
        Column(modifier = Modifier.fillMaxSize()
            .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom)
        {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.ic_launcher_background), // <- your logo here
                contentDescription = "App Logo",
                modifier = Modifier
                    .size(70.dp)
                    .alpha(alphaAim)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // App name text
            Text(text = "ENERGY & PERSISTENCE" ,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center)

            // Tagline text
            Text(
                text = "CONQUER ALL THINGS",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(50.dp))

            //progress bar
            Box(modifier = Modifier.width(140.dp)
                .height(6.dp)
                .background(Color.Gray.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(50)))
            {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width((140 * progress).dp)
                        .background(Color.White, shape = RoundedCornerShape(50))
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    val navController = rememberNavController()
    SplashScreen(navController)
}