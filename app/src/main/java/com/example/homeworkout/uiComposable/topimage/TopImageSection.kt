package com.example.homeworkout.uiComposable.topimage

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.homeworkout.R

@Composable
fun  TopImageSection(imageResId: Int){
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp

    Image(
        painter = painterResource(id = imageResId),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.8f) // ya 1.6f, jisse height adjust ho
    )
}

@Preview(showBackground = true)
@Composable
fun TopImageSectionPreview() {
    TopImageSection(R.drawable.women_workout_screen_in)
}
