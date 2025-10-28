package com.example.homeworkout.startingScreen.Start

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.homeworkout.R

@Composable
fun StartScreen(currentProgress: Float = 0.2f,
                onNextClick: (String) -> Unit = {}){
    //gender
    var selectGender by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.White)
    ) {

        Column(modifier = Modifier.fillMaxSize()) {
            // Progress Bar Component
            ProgressBarComponent(progress = currentProgress)

            //Main Content
            Column(modifier = Modifier
                .fillMaxWidth().weight(1f)
                .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {

                Spacer(modifier = Modifier.height(32.dp))

                //Title
                Text(text = "What's your gender" ,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black)

                Spacer(modifier = Modifier.height(8.dp))

                //SubTitle
                Text(text = "Let us know you better" ,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black)

                Spacer(modifier = Modifier.height(58.dp))

                // Get screen width for responsive calculation
                val configuration = LocalConfiguration.current
                val screenWidth = configuration.screenWidthDp.dp

                // Calculate card width: (screenWidth - (horizontal padding + gap)) / 2
                val cardWidth = (screenWidth - 48.dp - 16.dp) / 2

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top)
                {
                    //Male Card
                    GenderCard(
                        gender = "Male",
                        isSelected = selectGender == "Male",
                        onClick = { selectGender = "Male" },
                        imageRes = R.drawable.men,
                        cardWidth = cardWidth,
                        modifier = Modifier.weight(1f)
                    )

                    //Female card
                    GenderCard(
                        gender = "Female",
                        isSelected = selectGender == "Female",
                        onClick = { selectGender = "Female" },
                        imageRes = R.drawable.women,
                        cardWidth = cardWidth,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Button(onClick = { selectGender?.let { onNextClick(it) }},
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, bottom = 90.dp).height(56.dp),
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectGender != null) Color(0xFFFF4444) else Color(0xFFD0D0D0),
                    disabledContainerColor = Color(0xFFD0D0D0)
                ), enabled = selectGender != null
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

//Gender Card - Responsive Version
@Composable
fun GenderCard(
    gender: String,
    isSelected : Boolean,
    onClick: () -> Unit,
    imageRes: Int? = null,
    cardWidth: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {

    //remove touch Blink
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .clickable(
                indication = null,
                interactionSource = interactionSource
            ) { onClick() }
    )
    {
        // Image Container - Now responsive
        Box(
            modifier = Modifier
                .fillMaxWidth() // Use full width available
                .height(300.dp)
                .border(
                    width = if (isSelected) 4.dp else 2.dp,
                    color = if (isSelected) Color(0xFFFF4444) else Color(0xFFE0E0E0),
                    shape = RoundedCornerShape(16.dp)
                )
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {

            //show image
            if (imageRes != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = gender,
                    contentScale = ContentScale.FillHeight,
                    modifier = Modifier.fillMaxHeight().padding(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = gender,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isSelected) Color(0xFFFF4444) else Color.Black
        )
    }
}

//progress bar Fun
@Composable
fun ProgressBarComponent(progress: Float) {

    Box(
        modifier = Modifier
            .padding(start = 70.dp, top = 50.dp, end = 70.dp)
            .height(6.dp)
            .background(Color(0xFFF1F1F1), shape = RoundedCornerShape(3.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress)
                .height(6.dp)
                .background(Color(0xFFFF4444), shape = RoundedCornerShape(3.dp))
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StartScreenPreview() {
    StartScreen(
        currentProgress = 0.1f,
        onNextClick = { gender ->
            println("Selected Gender: $gender")
        },
    )
}