package com.example.homeworkout.uiComposable.LightningIcons

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.homeworkout.R

@Composable
fun LightningIcons(level: Int) {
    Row {
        repeat(level) {
            Icon(
                painter = painterResource(id = R.drawable.ic_lightning_red),
                contentDescription = "Red lightning",
                tint = Color.Red, // optional — already red in XML
                modifier = Modifier.size(20.dp)
            )
        }
    }
}