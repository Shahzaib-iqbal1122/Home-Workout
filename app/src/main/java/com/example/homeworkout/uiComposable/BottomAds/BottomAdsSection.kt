package com.example.homeworkout.uiComposable.BottomAds

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.homeworkout.AllAds.BannerAds.BannerAdManager
import com.example.homeworkout.AllAds.BannerAds.LoadBannerAd

@Composable
fun BottomAdsSection(screenName: String){
    val adUnitId = BannerAdManager.getBannerAdUnit(screenName)
    LoadBannerAd(adUnitId = adUnitId, modifier = Modifier.fillMaxWidth())
}