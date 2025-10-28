package com.example.homeworkout.startingScreen.Start.Woman.WomenGeneratingPlan

import android.annotation.SuppressLint
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.startingScreen.Start.Men.FullPlanViewModel.PlanViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController

@Composable
fun WomenGeneratePlan(
    viewModel: PlanViewModel?= null,
    navController: NavController
) {

    var progress by remember { mutableStateOf(0f) }
    var progressPercent by remember { mutableIntStateOf(0) }
    var currentLineIndex by remember { mutableIntStateOf(-1) }

    // Lines of summary text from ViewModel
    val lines = listOf(
        "Selected Target Workout: ${viewModel?.selectedAreas} ",
        "Selected Goal: ${viewModel?.selectedGoal}",
        "Selected Level: ${viewModel?.selectedLevel}",
        "Your Height: ${viewModel?.updateHeight}",
        "Your Weight: ${viewModel?.updateWeight}",
        "Final Plan is Ready! 💪"
    )

    // Animate progress indicator
    LaunchedEffect(Unit) {
        delay(600)
        for (i in 0..100) {
            progress = i / 100f
            progressPercent = i
            delay(60)
        }
    }

    // Animate lines one by one, but show last line only after progress 100%
    LaunchedEffect(progressPercent) {
        // When progress hits 100, show final line
        if (progressPercent == 100) {
            currentLineIndex = lines.lastIndex
        }
    }

// Show other lines before progress completes
    LaunchedEffect(Unit) {
        currentLineIndex = 0
        delay(500) // wait 1s before *any* text appears
        for (i in 0 until lines.lastIndex) {
            currentLineIndex = i
            delay(1300)
        }
        //Navigate to Final Screen
        delay(1600)
        navController.navigate("Women_Final_Screen") {
            popUpTo("WomenGeneratePlan") { inclusive = true }
        }
    }

    //Main Content
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // 🧭 TOP TEXT SECTION
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 70.dp) // top margin
                .align(Alignment.TopCenter)
        ) {
            Text(
                text = "Generating The Plan \nFor You",
                fontSize = 29.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Preparing your plan based on your goal...",
                fontSize = 18.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // ⚙️ MAIN PROGRESS + ANIMATION SECTION

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .align(Alignment.Center)
                .padding(bottom = 40.dp)
        ) {
            // Progress bar container
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    progress = { progress },
                    color = Color(0xFFFF4444),
                    strokeWidth = 28.dp,
                    modifier = Modifier.size(240.dp)
                )

                Text(
                    text = "$progressPercent%",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Animated Text Display
            Box(
                modifier = Modifier.height(80.dp),
                contentAlignment = Alignment.Center
            ) {
                if (currentLineIndex >= 0) {
                    SmoothAnimatedText(
                        text = lines[currentLineIndex],
                        isLast = currentLineIndex == lines.lastIndex
                    )
                }
            }
        }
    }
}

@Composable
fun SmoothAnimatedText(
    text: String,
    isLast: Boolean
) {
    val offsetY = remember { Animatable(0f) }
    val alpha = remember { Animatable(1f) }

    // Smooth scale animation for last line
    val scale by animateFloatAsState(
        targetValue = if (isLast) 1.2f else 1f,
        animationSpec = tween(
            durationMillis = 500,
            easing = FastOutSlowInEasing
        ),
        label = "scale"
    )

    // Trigger animation when text changes
    LaunchedEffect(text) {
        // Fade in smoothly from transparent & below
        offsetY.snapTo(60f)
        alpha.snapTo(0f)

        // Animate IN
        launch {
            offsetY.animateTo(
                targetValue = 0f,
                animationSpec = tween(
                    durationMillis = 800,
                    easing = FastOutSlowInEasing
                )
            )
        }
        launch {
            alpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = 800,
                    easing = FastOutSlowInEasing
                )
            )
        }

        // Stay visible a bit
        delay(700)

        // Animate OUT (if not last)
        if (!isLast) {
            launch {
                offsetY.animateTo(
                    targetValue = -40f,
                    animationSpec = tween(600, easing = FastOutSlowInEasing)
                )
            }
            launch {
                alpha.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(600, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    // ✅ Text + Red Tick Icon Row
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .graphicsLayer {
                translationY = offsetY.value
                scaleX = scale
                scaleY = scale
            }
            .alpha(alpha.value)
    ) {
        Icons.Default.CheckCircle
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFFFF4444),
            modifier = Modifier
                .size(22.dp)
                .padding(end = 6.dp)
        )

        Text(
            text = text,
            fontSize = if (isLast) 22.sp else 18.sp,
            fontWeight = if (isLast) FontWeight.Bold else FontWeight.Medium,
            color = if (isLast) Color(0xFFFF4444) else Color(0xFF333333),
        )
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@Preview(showBackground = true, showSystemUi = true)
fun PreviewGeneratePlanScreen() {
    val fakeViewModel = PlanViewModel().apply {
        setArea("Abs")
        setGoal("Lose Weight")
        setLevel("Gold")
        setHeight("175 cm")
        setWeight("68 kg")
    }

    WomenGeneratePlan(
        viewModel = fakeViewModel,
        navController = TODO()
    )
}